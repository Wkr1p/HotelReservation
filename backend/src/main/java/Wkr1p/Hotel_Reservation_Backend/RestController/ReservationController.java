package Wkr1p.Hotel_Reservation_Backend.RestController;


import Wkr1p.Hotel_Reservation_Backend.Entity.dto.ReservationRequest;
import Wkr1p.Hotel_Reservation_Backend.Service.ReservationService;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api/reservation")
public class ReservationController {

    private final ReservationService reservationService;

    public ReservationController(ReservationService reservationService){
        this.reservationService = reservationService;
    }

    @GetMapping
    public String reservationHotel(@RequestBody ReservationRequest reservationRequest,
                                    @AuthenticationPrincipal String login
    ){
        return reservationService.reservation(reservationRequest, login);
    }
}
