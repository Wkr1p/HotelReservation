package Wkr1p.Hotel_Reservation_Backend.RestController;


import Wkr1p.Hotel_Reservation_Backend.Entity.User;
import Wkr1p.Hotel_Reservation_Backend.Interface.UsersRepository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("api/users")
public class UsersController {

    private final UsersRepository usersRepository;

    public UsersController(UsersRepository usersRepository){
        this.usersRepository = usersRepository;
    }

    @GetMapping
    public List<User> getAllInfoUser(){
        return usersRepository.findAll();
    }
}
