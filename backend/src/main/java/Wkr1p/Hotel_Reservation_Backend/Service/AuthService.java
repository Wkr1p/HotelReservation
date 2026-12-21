package Wkr1p.Hotel_Reservation_Backend.Service;


import Wkr1p.Hotel_Reservation_Backend.Entity.RefreshToken;
import Wkr1p.Hotel_Reservation_Backend.Entity.User;
import Wkr1p.Hotel_Reservation_Backend.Entity.UserStatus;
import Wkr1p.Hotel_Reservation_Backend.Entity.dto.*;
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

    public ResponseEntity<AuthResponse> registerUser(RegistrationRequest registerRequest) {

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

        User user = new User(login, email, encodePassword, UserStatus.ROLE_USER);
        User savedUser = usersRepository.save(user);
        String accessToken = jwtService.generateAccessToken(savedUser);
        String refreshToken = jwtService.generateRefreshToken(savedUser);

        RefreshToken refreshTokenEntity = new RefreshToken(savedUser.getId(), refreshToken, 31L);
        refreshTokenRepository.save(refreshTokenEntity);
        // eyJ0eXAiOiJKV1QiLCJhbGciOiJIUzI1NiJ9.eyJzdWIiOiJ3a3IxcDQ0MSIsImlhdCI6MTc5NzgwMTA4NywiZXhwIjoxODAwNDc5NDg3fQ.kU0vVf3B_Oqfg-erSy3krXTIMYbufIeMdUNbZ5NzGqg
        ResponseCookie cookie = ResponseCookie.from("refreshToken", refreshToken)
                .secure(true)
                .maxAge(Duration.ofDays(31))
                .httpOnly(true)
                .sameSite("Strict")
                .build();

        return  ResponseEntity.ok()
                .header(HttpHeaders.SET_COOKIE, cookie.toString())
                .body(new AuthResponse("Успешная регистрация", accessToken));
    }

    public ResponseEntity<AuthResponse> newAccessToken(String refreshToken){
        return jwtService.generateNewToken(refreshToken);
    }

    public ResponseEntity<UserInfoIsAuthResponse> getInfoUserAuth(String refreshToken){


        if(!refreshTokenRepository.existsById(refreshToken) || refreshToken.isBlank()){
            return ResponseEntity.status(HttpStatusCode.valueOf(401))
                    .body(new UserInfoIsAuthResponse(false));
        }

        RefreshToken refreshTokenEntity = refreshTokenRepository.findByToken(refreshToken).get();
        int userId = refreshTokenEntity.getUserId();
        User user = usersRepository.findUserById(userId).get();

        if (!jwtService.isTokenValid(refreshToken, user.getLogin())){
            return ResponseEntity.status(HttpStatusCode.valueOf(401))
                    .body(new UserInfoIsAuthResponse(false));
        }
        String newRefreshToken = jwtService.generateRefreshToken(user);
        RefreshToken newRefreshTokenEntity = new RefreshToken(user.getId(), newRefreshToken, 31L);
        refreshTokenRepository.save(newRefreshTokenEntity);


        ResponseCookie cookie = ResponseCookie.from("refreshToken", newRefreshToken)
                .maxAge(Duration.ofDays(31))
                .httpOnly(true)
                .secure(true)
                .sameSite("Strict")
                .build();

        return ResponseEntity.ok()
                .header(HttpHeaders.SET_COOKIE, cookie.toString())
                .body(new UserInfoIsAuthResponse(true));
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
