package Wkr1p.Hotel_Reservation_Backend.RestController;

import Wkr1p.Hotel_Reservation_Backend.Entity.Categories;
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

    public CategoriesController(
            CategoriesService categoriesService,
            JwtService jwtToken
    ) {
        this.categoriesService = categoriesService;
        this.jwtToken = jwtToken;
    }

    @GetMapping
    public List<Categories> sendAllCategories() {
        return categoriesService.getAllCategories();
    }

    @GetMapping("/test/{login}")
    public String test(@PathVariable String login){
        return jwtToken.generatedJwtToken(login);
    }

    @GetMapping("tests/{accessToken}")
    public Map<String, String> testes(@PathVariable String accessToken){
        return jwtToken.getAllInfo(accessToken);
    }
}
