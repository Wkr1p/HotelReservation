package Wkr1p.Hotel_Reservation_Backend.Service;


import Wkr1p.Hotel_Reservation_Backend.Entity.User;
import Wkr1p.Hotel_Reservation_Backend.Entity.UserStatus;
import Wkr1p.Hotel_Reservation_Backend.Entity.dto.AuthRequest;
import Wkr1p.Hotel_Reservation_Backend.Interface.UsersRepository;
import Wkr1p.Hotel_Reservation_Backend.config.SecurityConfig;
import jakarta.validation.Valid;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.Optional;

@Service
public class AuthService {
    private final UsersRepository usersRepository;
    private final SecurityConfig securityConfig;

    public AuthService(
            UsersRepository usersRepository,
            SecurityConfig securityConfig
    ){
        this.usersRepository = usersRepository;
        this.securityConfig = securityConfig;
    }

    public String registerUser(AuthRequest registerRequest) {
        try {
            usersRepository.save(new User(
                    registerRequest.getLogin(),
                    registerRequest.getEmail(),
                    securityConfig.passwordEncoder().encode(registerRequest.getPassword()),
                    UserStatus.USER));
            return "200";
        }catch (DataIntegrityViolationException e){
            String couse = e.getMostSpecificCause().getMessage();
            if (couse != null && couse.contains("login")){
                return "Этот логин уже существует";
            }
            if (couse != null && couse.contains("email")){
                return "Эта почта уже привязана";
            }
            return "400";
        }
    }
    private User checkLogin(String login){
        User user;
        Optional<User> userOptional = usersRepository.findUserByLogin(login);
        if (userOptional.isPresent()){
            user = userOptional.get();
            return user;
        }else {
            return null;
        }
    }
    public String checkIdentityUser(AuthRequest authRequest){
        String loginOpt = authRequest.getLogin();
        String password = authRequest.getPassword();
        User user = checkLogin(loginOpt);

        if (user == null){
            return "Нету такого пользователя";
        }

        String passwordOpt = user.getPassword();
        if (securityConfig.passwordEncoder().matches(password, passwordOpt)){
            return "200";
        }else{
            return "Пароль не подходят";
        }
    }
}
