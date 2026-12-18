package Wkr1p.Hotel_Reservation_Backend.Service;


import Wkr1p.Hotel_Reservation_Backend.Entity.RefreshToken;
import Wkr1p.Hotel_Reservation_Backend.Entity.User;
import Wkr1p.Hotel_Reservation_Backend.Entity.UserStatus;
import Wkr1p.Hotel_Reservation_Backend.Entity.dto.AuthResponse;
import Wkr1p.Hotel_Reservation_Backend.Entity.dto.LoginRequest;
import Wkr1p.Hotel_Reservation_Backend.Entity.dto.RegistrationRequest;
import Wkr1p.Hotel_Reservation_Backend.Interface.RefreshTokenRepository;
import Wkr1p.Hotel_Reservation_Backend.Interface.UsersRepository;
import Wkr1p.Hotel_Reservation_Backend.config.SecurityConfig;
import Wkr1p.Hotel_Reservation_Backend.security.JwtService;
import jakarta.persistence.EntityExistsException;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.http.*;
import org.springframework.stereotype.Service;

import java.time.Duration;

@Service
@RequiredArgsConstructor
@Transactional
public class AuthService {
    private final UsersRepository usersRepository;
    private final SecurityConfig securityConfig;
    private final JwtService jwtService;
    private final RefreshTokenRepository refreshTokenRepository;

    public String registerUser(RegistrationRequest registerRequest) {

        String login = registerRequest.getLogin();
        String email = registerRequest.getEmail();
        String password = registerRequest.getPassword();

        if (usersRepository.existsByLogin(login)){
            throw new EntityExistsException("Пользователь уже существует с таким логином");
        }
        if (usersRepository.existsByEmail(email)){
            throw new EntityExistsException("Пользователь уже существует с таким email");
        }
        String encodePassword = securityConfig.passwordEncoder().encode(password);

        User user = new User(login, email, encodePassword, UserStatus.USER);
        User savedUser = usersRepository.save(user);
        String accessToken = jwtService.generateAccessToken(savedUser);
        String refreshToken = jwtService.generateRefreshToken(savedUser);

        RefreshToken refreshTokenEntity = new RefreshToken(savedUser.getId(), refreshToken, 31L);
        refreshTokenRepository.save(refreshTokenEntity);

        return accessToken;
    }
    public ResponseEntity<AuthResponse> loginUser(LoginRequest loginRequest){

        String login = loginRequest.getLogin();
        String passwordRequest = loginRequest.getPassword();

        User user = usersRepository.findUserByLogin(login)
                .orElseThrow(() -> new EntityNotFoundException("Пользователь не найден"));

        String passwordUser = user.getPassword();


        if (securityConfig.passwordEncoder()
                .matches(passwordRequest, passwordUser)){
                String accessToken = jwtService.generateAccessToken(user);
                String refreshToken = jwtService.generateRefreshToken(user);
                RefreshToken refreshTokenEntity = new RefreshToken(user.getId(), refreshToken, 31L);
                refreshTokenRepository.save(refreshTokenEntity);

                ResponseCookie cookie = ResponseCookie.from("refreshToken", refreshToken)
                        .secure(true)
                        .httpOnly(true)
                        .sameSite("Strict")
                        .maxAge(Duration.ofDays(31))
                        .build();

            AuthResponse authResponse = new AuthResponse("Успешно пользователь залогинился", accessToken);

                return ResponseEntity.ok()
                        .header(HttpHeaders.SET_COOKIE, cookie.toString())
                        .body(authResponse);
        }else{
            AuthResponse authResponse = new AuthResponse("Пароль не подходит", null);

            return ResponseEntity.status(HttpStatusCode.valueOf(401))
                    .body(authResponse);
        }
    }
}
