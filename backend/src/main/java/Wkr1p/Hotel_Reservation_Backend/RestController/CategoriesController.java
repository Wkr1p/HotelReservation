package Wkr1p.Hotel_Reservation_Backend.RestController;

import Wkr1p.Hotel_Reservation_Backend.Entity.Categories;
import Wkr1p.Hotel_Reservation_Backend.Servies.CategoriesService;
import Wkr1p.Hotel_Reservation_Backend.Servies.HotelsService;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/categories")
@CrossOrigin(origins = "*")
public class CategoriesController {

    private final CategoriesService categoriesService;

    public CategoriesController(CategoriesService categoriesService)
    {
        this.categoriesService = categoriesService;
    }

    @GetMapping
    public List<Categories> sendAllCategories() {
        return categoriesService.getAllCategories();
    }
}
