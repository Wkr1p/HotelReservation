package Wkr1p.Hotel_Reservation_Backend.security;


import Wkr1p.Hotel_Reservation_Backend.Entity.User;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import lombok.Data;
import lombok.Getter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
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


    public String generateAccessToken(User user) {
        return buildToken(user.getLogin(), Map.of("role", user.getStatus()), Duration.ofMinutes(15));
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

    public Claims getUserFromJwtToken(String accessToken){
        return Jwts.parser()
                .verifyWith(secretToken)
                .build()
                .parseSignedClaims(accessToken)
                .getPayload();
    }
}
