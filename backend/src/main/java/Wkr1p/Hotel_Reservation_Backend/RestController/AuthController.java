package Wkr1p.Hotel_Reservation_Backend.RestController;


import Wkr1p.Hotel_Reservation_Backend.Entity.User;
import Wkr1p.Hotel_Reservation_Backend.Entity.UserStatus;
import Wkr1p.Hotel_Reservation_Backend.Entity.dto.RegisterRequest;
import Wkr1p.Hotel_Reservation_Backend.Interface.UsersRepository;
import Wkr1p.Hotel_Reservation_Backend.config.SecurityConfig;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin("*")
public class AuthController {
    private final SecurityConfig securityConfig;
    private final UsersRepository usersRepository;

    public AuthController(
            SecurityConfig securityConfig,
            UsersRepository usersRepository
                                            ){
        this.securityConfig = securityConfig;
        this.usersRepository = usersRepository;
    }

    @PostMapping("/regisration")
    public String registration(@RequestBody RegisterRequest registerRequest){
        String login = registerRequest.getLogin();
        String email = registerRequest.getEmail();
        String password = securityConfig.passwordEncoder().encode(registerRequest.getPassword());
        usersRepository.save(new User(login, email, password, UserStatus.USER));
        return "200";
    }
}
