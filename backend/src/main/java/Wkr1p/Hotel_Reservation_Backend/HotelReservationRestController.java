package Wkr1p.Hotel_Reservation_Backend;


import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("api/")
@CrossOrigin(origins = "*")
public class HotelReservationRestController {

    @PostMapping("/sendtext")
    public String test(@RequestBody String text) {
        if(text.trim().isEmpty()){
            return "Не отправляй пустой текст";
        }

        return "Вот пришел текст: " + text + " сообщение от бэкенда";
    }
}
