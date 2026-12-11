package Wkr1p.Hotel_Reservation_Backend.RestController;


import Wkr1p.Hotel_Reservation_Backend.Object.Hotel;
import Wkr1p.Hotel_Reservation_Backend.Servies.HotelReservationService;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("api/hotel")
@CrossOrigin(origins = "*")
public class HotelReservationRestController {
    HotelReservationService hotelReservationService;

    public HotelReservationRestController(HotelReservationService hotelReservationService){
        this.hotelReservationService = hotelReservationService;
    }

    @GetMapping ("/gethotel")
    public List<Hotel> getAllInfoHotel(){
        return hotelReservationService.getAllHotel();
    }
    @GetMapping("{id}")
    public Hotel test(@PathVariable int id)
    {
        return hotelReservationService.searchHotelId(id);
    }
}
