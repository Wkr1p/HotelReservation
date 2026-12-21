package Wkr1p.Hotel_Reservation_Backend.RestController;


import Wkr1p.Hotel_Reservation_Backend.Entity.dto.AuthResponse;
import Wkr1p.Hotel_Reservation_Backend.Entity.dto.LoginRequest;
import Wkr1p.Hotel_Reservation_Backend.Entity.dto.RegistrationRequest;
import Wkr1p.Hotel_Reservation_Backend.Entity.dto.UserInfoIsAuthResponse;
import Wkr1p.Hotel_Reservation_Backend.Service.AuthService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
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
    public ResponseEntity<AuthResponse> login(@Valid @RequestBody LoginRequest loginRequest){
        return authService.loginUser(loginRequest);
    }

    @PostMapping("/regisration")
    public ResponseEntity<AuthResponse> registration(@Valid @RequestBody RegistrationRequest registerRequest){
        return authService.registerUser(registerRequest);
    }

    @GetMapping("/getInfoAuth")
    public ResponseEntity<UserInfoIsAuthResponse> getInfoAuth(
            @CookieValue(name = "refreshToken") String refreshToken){
        return authService.getInfoUserAuth(refreshToken);
    }

    @GetMapping("/refresh")
    public ResponseEntity<AuthResponse> refresh(
            @CookieValue(name = "refreshToken", required = false) String refreshToken
    ){
        return authService.newAccessToken(refreshToken);
    }
}
