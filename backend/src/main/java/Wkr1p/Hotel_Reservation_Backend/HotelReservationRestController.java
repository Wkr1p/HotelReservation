package Wkr1p.Hotel_Reservation_Backend;


import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("api/")
@CrossOrigin(origins = "*")
public class HotelReservationRestController {

    @PostMapping("/sendtext")
    public String test(@RequestBody(required = false) String text) {
        if(text.trim().isEmpty()){
            return "Не отправляй пустой текст";
        }

        if (text.toLowerCase().equals(""))
        {
            return "Пидора ответ";
        }
        return "Вот пришел текст: " + text + " ЕСЛИ ЧТО ЭТО ОТ БЕКЕНДА, напиши слово нет";
    }
}
