package Wkr1p.Hotel_Reservation_Backend.security;


import Wkr1p.Hotel_Reservation_Backend.Entity.RefreshToken;
import Wkr1p.Hotel_Reservation_Backend.Entity.User;
import Wkr1p.Hotel_Reservation_Backend.Entity.dto.AuthResponse;
import Wkr1p.Hotel_Reservation_Backend.Interface.RefreshTokenRepository;
import Wkr1p.Hotel_Reservation_Backend.Interface.UsersRepository;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import lombok.Getter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseCookie;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.time.Instant;
import java.util.Date;
import java.util.Map;

@Service
@Getter
public class JwtService {
    private final SecretKey secretToken;
    private final UsersRepository usersRepository;
    private final RefreshTokenRepository refreshTokenRepository;


    public JwtService(
            @Value("${jwt.secret.key}") String SecretToken,
            UsersRepository usersRepository, RefreshTokenRepository refreshTokenRepository){
        this.secretToken = Keys.hmacShaKeyFor(SecretToken.getBytes(StandardCharsets.UTF_8));
        this.usersRepository = usersRepository;
        this.refreshTokenRepository = refreshTokenRepository;
    }


    public String generateAccessToken(User user) {
        return buildToken(user.getLogin(), Map.of("role", user.getStatus()), Duration.ofMinutes(15));
    }

    public ResponseEntity<AuthResponse> generateNewToken(String refreshToken){
        if (refreshToken == null ||
                refreshToken.isBlank() ||
                !refreshTokenRepository.existsById(refreshToken)){

            return ResponseEntity.status(401).body(new AuthResponse("Отсутсвует токен", null));
        }

        String login = getUserFromJwtToken(refreshToken).getSubject();

        if (!usersRepository.existsByLogin(login)){
            return ResponseEntity.status(401).body(new AuthResponse("Отстуствует такой пользователь в бд", null));
        }

        User user = usersRepository.findUserByLogin(login).get();

        String newRefreshToken = generateRefreshToken(user);
        RefreshToken refreshTokenEntity = new RefreshToken(user.getId(), newRefreshToken, 31L);

        refreshTokenRepository.deleteByToken(refreshToken);
        refreshTokenRepository.save(refreshTokenEntity);

        ResponseCookie cookie = ResponseCookie.from("refreshToken", newRefreshToken)
                .sameSite("Strict")
                .httpOnly(true)
                .maxAge(Duration.ofDays(31))
                .secure(true)
                .build();

        return ResponseEntity.ok().header(HttpHeaders.SET_COOKIE, cookie.toString())
                .body(new AuthResponse("accessToken", generateAccessToken(user)));
    }

    public String generateRefreshToken(User user) {
        return buildToken(user.getLogin(), Map.of(), Duration.ofDays(31));
    }

    private String buildToken(String subject, Map<String, Object> claims, Duration lifetime) {
        return Jwts.builder()
                .header().add("typ", "JWT")
                .add("alg", "HS256")
                .and()
                .subject(subject)
                .claims(claims)
                .issuedAt(new Date())
                .expiration(Date.from(Instant.now().plus(lifetime)))
                .signWith(secretToken)
                .compact();
    }

    public String extractRole(String accessToken){
        return getUserFromJwtToken(accessToken).get("role", String.class);
    }

    public boolean isTokenValid(String jwtToken, String loginUser){
        String login = getUserFromJwtToken(jwtToken).getSubject();
        return (login.equals(loginUser)) && !isTokenExpiration(jwtToken);
    }
    private boolean isTokenExpiration(String jwtToken){
        Date expiration = getUserFromJwtToken(jwtToken).getExpiration();
        return expiration.before(new Date());
    }

    public Claims getUserFromJwtToken(String token){
        return Jwts.parser()
                .verifyWith(secretToken)
                .build()
                .parseSignedClaims(token)
                .getPayload();
    }
}
