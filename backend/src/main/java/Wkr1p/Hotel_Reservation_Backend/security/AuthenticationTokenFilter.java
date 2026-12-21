package Wkr1p.Hotel_Reservation_Backend.security;

import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.Jwt;
import io.jsonwebtoken.JwtException;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;
import org.springframework.web.servlet.HandlerExceptionResolver;

import java.io.IOException;
import java.util.List;

@Component
public class AuthenticationTokenFilter extends OncePerRequestFilter {

    private final JwtService jwtService;

    private final HandlerExceptionResolver resolver;

    public AuthenticationTokenFilter(JwtService jwtService,
                @Qualifier("handlerExceptionResolver") HandlerExceptionResolver resolver
    ){
        this.jwtService = jwtService;
        this.resolver = resolver;
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain) throws ServletException, IOException {
        String authHeader = request.getHeader("Authorization");

        if (authHeader != null && authHeader.startsWith("Bearer ")){
            String token = authHeader.substring(7);

            try {
                String loginUser = jwtService.getUserFromJwtToken(token).getSubject();
                String role = jwtService.extractRole(token);

                if (!jwtService.isTokenValid(token, loginUser)) {
                    throw new JwtException("Токен недействительный");
                }

                List<SimpleGrantedAuthority> roleUser = (role != null)
                        ? List.of(new SimpleGrantedAuthority(role))
                        : List.of();

                    UsernamePasswordAuthenticationToken authToken = new UsernamePasswordAuthenticationToken(
                            loginUser,
                            null,
                            roleUser
                    );
                    authToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
                    SecurityContext context = SecurityContextHolder.createEmptyContext();

                    context.setAuthentication(authToken);
                    SecurityContextHolder.setContext(context);

            } catch (JwtException | IllegalArgumentException e){
                SecurityContextHolder.clearContext();
                resolver.resolveException(request, response, null, new JwtException("Токен недейстивтелен"));
                return;
            }
        }
        filterChain.doFilter(request, response);
    }
}
