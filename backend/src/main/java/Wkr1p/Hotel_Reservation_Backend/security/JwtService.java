package Wkr1p.Hotel_Reservation_Backend.security;


import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import lombok.Data;
import lombok.Getter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZonedDateTime;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

@Service
@Getter
public class JwtService {
    private final SecretKey secretToken;


    public JwtService(
            @Value("${jwt.secret.key}") String SecretToken
    ){
        this.secretToken = Keys.hmacShaKeyFor(SecretToken.getBytes(StandardCharsets.UTF_8));
    }


    public String generatedJwtToken(String login){
        return Jwts.builder()
                .header().add("typ", "JWT")
                .add("alg", "HS256")
                .and()
                .subject(login)
                .claim("role", "ADMIN")
                .issuedAt(new Date())
                .expiration(Date.from(
                        Instant.now()
                                .plusSeconds(900)
                        ))
                .signWith(secretToken)
                .compact();
    }
    private Claims getUserFromJwtToken(String accessToken){
        return Jwts.parser()
                .verifyWith(secretToken)
                .build()
                .parseSignedClaims(accessToken)
                .getPayload();
    }

    public Map<String, String> getAllInfo(String accessToken){
        Map<String, String> cache = new HashMap<>();
        Claims claims = getUserFromJwtToken(accessToken);
        cache.put("login", claims.getSubject());
        cache.put("role", claims.get("role", String.class));
        return cache;
    }


}
