package Wkr1p.Hotel_Reservation_Backend.Servies;


import Wkr1p.Hotel_Reservation_Backend.Entity.Categories;
import Wkr1p.Hotel_Reservation_Backend.Interface.CategoriesRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class CategoriesService {

    private final CategoriesRepository categoriesRepository;

    private CategoriesService(CategoriesRepository categoriesRepository)
    {
        this.categoriesRepository = categoriesRepository;
    }

    public List<Categories> getAllCategories(){
        return categoriesRepository.findAll();
    }
}
