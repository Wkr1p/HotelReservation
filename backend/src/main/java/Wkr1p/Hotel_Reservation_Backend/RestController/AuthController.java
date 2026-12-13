package Wkr1p.Hotel_Reservation_Backend.RestController;


import Wkr1p.Hotel_Reservation_Backend.Entity.User;
import Wkr1p.Hotel_Reservation_Backend.Entity.UserStatus;
import Wkr1p.Hotel_Reservation_Backend.Entity.dto.AuthRequest;
import Wkr1p.Hotel_Reservation_Backend.Interface.UsersRepository;
import Wkr1p.Hotel_Reservation_Backend.Service.AuthService;
import Wkr1p.Hotel_Reservation_Backend.config.SecurityConfig;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin("*")
public class AuthController {
    private final AuthService authService;

    public AuthController(
            AuthService authService
    ){
        this.authService = authService;
    }
    @PostMapping("/login")
    public String login(@Valid @RequestBody AuthRequest loginRequest){
        return authService.checkIdentityUser(loginRequest);
    }

    @PostMapping("/regisration")
    public String registration(@Valid @RequestBody AuthRequest registerRequest){
        return authService.registerUser(registerRequest);
    }
}
