package Wkr1p.Hotel_Reservation_Backend.RestController;

import Wkr1p.Hotel_Reservation_Backend.Entity.Categories;
import Wkr1p.Hotel_Reservation_Backend.Entity.User;
import Wkr1p.Hotel_Reservation_Backend.Service.AuthService;
import Wkr1p.Hotel_Reservation_Backend.Service.CategoriesService;
import Wkr1p.Hotel_Reservation_Backend.security.JwtService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/categories")
@CrossOrigin(origins = "*")
public class CategoriesController {

    private final CategoriesService categoriesService;
    private final JwtService jwtToken;
    private final AuthService authService;

    public CategoriesController(
            CategoriesService categoriesService,
            JwtService jwtToken,
            AuthService authService
    ) {
        this.categoriesService = categoriesService;
        this.jwtToken = jwtToken;
        this.authService = authService;
    }

    @GetMapping
    public List<Categories> sendAllCategories() {
        return categoriesService.getAllCategories();
    }
}
