package Wkr1p.Hotel_Reservation_Backend.Service;


import Wkr1p.Hotel_Reservation_Backend.Entity.User;
import Wkr1p.Hotel_Reservation_Backend.Entity.UserStatus;
import Wkr1p.Hotel_Reservation_Backend.Entity.dto.LoginRequest;
import Wkr1p.Hotel_Reservation_Backend.Entity.dto.RegistrationRequest;
import Wkr1p.Hotel_Reservation_Backend.Interface.UsersRepository;
import Wkr1p.Hotel_Reservation_Backend.config.SecurityConfig;
import Wkr1p.Hotel_Reservation_Backend.security.JwtService;
import jakarta.validation.Valid;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.Optional;

@Service
public class AuthService {
    private final UsersRepository usersRepository;
    private final SecurityConfig securityConfig;
    private final JwtService jwtService;

    public AuthService(
            UsersRepository usersRepository,
            SecurityConfig securityConfig,
            JwtService jwtService
    ){
        this.usersRepository = usersRepository;
        this.securityConfig = securityConfig;
        this.jwtService = jwtService;
    }

    public String registerUser(RegistrationRequest registerRequest) {
        try {
            jwtService.generatedJwtToken(registerRequest.getLogin());
            usersRepository.save(new User(
                    registerRequest.getLogin(),
                    registerRequest.getEmail(),
                    securityConfig.passwordEncoder().encode(registerRequest.getPassword()),
                    UserStatus.USER));
            return "200";
        }catch (DataIntegrityViolationException e){
            String cause = e.getMostSpecificCause().getMessage();
            if (cause != null && cause.contains("login")){
                return "Этот логин уже существует";
            }
            if (cause != null && cause.contains("email")){
                return "Эта почта уже привязана";
            }
            return "400";
        }
    }
    public User checkLogin(String login){
        User user;
        Optional<User> userOptional = usersRepository.findUserByLogin(login);
        if (userOptional.isPresent()){
            user = userOptional.get();
            return user;
        }else {
            return null;
        }
    }
    public ResponseEntity<String> checkIdentityUser(LoginRequest loginRequest){
        String login = loginRequest.getLogin();
        String password = loginRequest.getPassword();
        User user = checkLogin(login);

        if (user == null){
            return ResponseEntity.status(HttpStatusCode.valueOf(401))
                    .body("ПОЛЬЗОВАТЕЛЬ НЕ НАЙДЕН!!!!!!");
        }

        String passwordOpt = user.getPassword();
        if (securityConfig.passwordEncoder().matches(password, passwordOpt)){
            String token = jwtService.generatedJwtToken(login);
            ResponseCookie cookie = ResponseCookie.from("refreshToken", token)
                    .httpOnly(true)
                    .secure(true)
                    .sameSite("Strict")
                    .build();

            return ResponseEntity.ok()
                    .header(HttpHeaders.SET_COOKIE, cookie.toString())
                    .body("Ну вроде все ок");
        }else{
            return ResponseEntity.status(HttpStatusCode.valueOf(401))
                    .body("ПАРОЛЬ НЕ ПАДХОДИТ");
        }
    }
}
