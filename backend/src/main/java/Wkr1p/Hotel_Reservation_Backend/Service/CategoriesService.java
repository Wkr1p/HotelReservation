package Wkr1p.Hotel_Reservation_Backend.Service;


import Wkr1p.Hotel_Reservation_Backend.Entity.Categories;
import Wkr1p.Hotel_Reservation_Backend.Interface.CategoriesRepository;
import Wkr1p.Hotel_Reservation_Backend.security.JwtService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoriesService {

    private final CategoriesRepository categoriesRepository;

    public CategoriesService(CategoriesRepository categoriesRepository
    )
    {
        this.categoriesRepository = categoriesRepository;
    }

    public List<Categories> getAllCategories(){
        return categoriesRepository.findAll();
    }
}
