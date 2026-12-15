package Wkr1p.Hotel_Reservation_Backend.RestController;


import Wkr1p.Hotel_Reservation_Backend.Entity.Hotels;
import Wkr1p.Hotel_Reservation_Backend.Entity.User;
import Wkr1p.Hotel_Reservation_Backend.Entity.dto.ReservationRequest;
import Wkr1p.Hotel_Reservation_Backend.Interface.HotelsRepository;
import Wkr1p.Hotel_Reservation_Backend.Interface.UsersRepository;
import Wkr1p.Hotel_Reservation_Backend.Service.AuthService;
import Wkr1p.Hotel_Reservation_Backend.Service.HotelsService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/hotels")
@CrossOrigin(origins = "*")
public class HotelsController {
    private final HotelsService hotelReservationService;

    private HotelsController(HotelsService hotelReservationService
    ){
        this.hotelReservationService = hotelReservationService;
    }

    @GetMapping
    public List<Hotels> getAllInfoHotel(){
        return hotelReservationService.getAllHotel();
    }
    @GetMapping("{id}")
    public Hotels getHotelInfo(@PathVariable int id)
    {
        return hotelReservationService.searchHotelId(id);
    }

    @PostMapping("{id}/reservation")
    public String reservationHotel(@PathVariable int id,
                                   @RequestBody ReservationRequest reservationRequest){
        return hotelReservationService.reservationHotel(reservationRequest, id);
    }
}
