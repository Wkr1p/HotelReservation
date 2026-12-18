package Wkr1p.Hotel_Reservation_Backend.Service;


import Wkr1p.Hotel_Reservation_Backend.Entity.Hotels;
import Wkr1p.Hotel_Reservation_Backend.Entity.Reservation;
import Wkr1p.Hotel_Reservation_Backend.Entity.User;
import Wkr1p.Hotel_Reservation_Backend.Entity.dto.ReservationRequest;
import Wkr1p.Hotel_Reservation_Backend.Interface.HotelsRepository;
import Wkr1p.Hotel_Reservation_Backend.Interface.ReservationRepository;
import Wkr1p.Hotel_Reservation_Backend.Interface.UsersRepository;
import Wkr1p.Hotel_Reservation_Backend.security.JwtService;
import io.jsonwebtoken.Claims;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class ReservationService {

    private final AuthService authService;
    private final JwtService jwtService;
    private final ReservationRepository reservationRepository;
    private final HotelsService hotelsService;
    private final UsersRepository usersRepository;
    private final HotelsRepository hotelsRepository;

    public String reservation(ReservationRequest reservationRequest){
        String accessToken = reservationRequest.getAccessToken();
        int hotelId = reservationRequest.getHotelId();

        Claims claim = jwtService.getUserFromJwtToken(accessToken);
        String login = claim.getSubject();
        User user = usersRepository.findUserByLogin(login)
                .orElseThrow(() -> new EntityNotFoundException("Не найден пользователь"));
        Hotels hotel = hotelsRepository.findHotelsById(hotelId)
                .orElseThrow(() -> new EntityNotFoundException(("Не найден отель")));
        if (reservationRepository.existsByBookedHotelId(hotel.getId())){
            throw new IllegalStateException("Отель уже занят");
        }

        Reservation reservation = new Reservation(user.getId(), hotel.getId());
        reservationRepository.save(reservation);
        return "200";
    }
}
