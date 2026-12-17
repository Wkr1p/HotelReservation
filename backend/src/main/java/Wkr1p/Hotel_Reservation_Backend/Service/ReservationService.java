package Wkr1p.Hotel_Reservation_Backend.Service;


import Wkr1p.Hotel_Reservation_Backend.Entity.Hotels;
import Wkr1p.Hotel_Reservation_Backend.Entity.Reservation;
import Wkr1p.Hotel_Reservation_Backend.Entity.User;
import Wkr1p.Hotel_Reservation_Backend.Entity.dto.ReservationRequest;
import Wkr1p.Hotel_Reservation_Backend.Interface.ReservationRepository;
import Wkr1p.Hotel_Reservation_Backend.security.JwtService;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@Service
public class ReservationService {

    private final AuthService authService;
    private final JwtService jwtService;
    private final ReservationRepository reservationRepository;
    private final HotelsService hotelsService;

    public ReservationService(AuthService authService,
                              JwtService jwtService,
                              ReservationRepository reservationRepository,
                              HotelsService hotelsService
                              ){
        this.authService = authService;
        this.jwtService = jwtService;
        this.reservationRepository = reservationRepository;
        this.hotelsService = hotelsService;
    }

    public String reservation(ReservationRequest reservationRequest){
        int hotelId = reservationRequest.getHotelId();
        String accessToken = reservationRequest.getAccessToken();
        Map<String, String> userInfo = jwtService.getAllInfo(accessToken);
        String login = userInfo.get("login");
        User user = authService.checkLogin(login);
        Hotels hotels = hotelsService.searchHotelId(hotelId);
        if (hotels == null){
            return "Нету такого отеля";
        }
        if (user == null){
            return "Нету пользователя";
        }
        if(reservationRepository.existsByBookedHotelId(hotels.getId())){
            return "Отель уже забронирован";
        }

        Reservation reservation = new Reservation(user.getId(), hotels.getId());
        reservationRepository.save(reservation);
        return "200";
    }
}
