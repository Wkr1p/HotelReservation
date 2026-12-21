package Wkr1p.Hotel_Reservation_Backend.Service;


import Wkr1p.Hotel_Reservation_Backend.Entity.Hotels;
import Wkr1p.Hotel_Reservation_Backend.Entity.Reservation;
import Wkr1p.Hotel_Reservation_Backend.Entity.User;
import Wkr1p.Hotel_Reservation_Backend.Entity.dto.ReservationRequest;
import Wkr1p.Hotel_Reservation_Backend.Interface.HotelsRepository;
import Wkr1p.Hotel_Reservation_Backend.Interface.ReservationRepository;
import Wkr1p.Hotel_Reservation_Backend.Interface.UsersRepository;
import jakarta.persistence.EntityExistsException;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Transactional
public class ReservationService {

    private final ReservationRepository reservationRepository;
    private final UsersRepository usersRepository;
    private final HotelsRepository hotelsRepository;

    public String reservation(ReservationRequest reservationRequest, String login){
        int hotelId = reservationRequest.getHotelId();

        if (reservationRepository.existsByBookedHotelId(hotelId)){
            throw new EntityExistsException("Отель уже забронироват");
        }

        Hotels hotel = hotelsRepository.findHotelsById(hotelId).orElseThrow(() ->
                new EntityNotFoundException("Не найден отель в бд"));

        User user = usersRepository.findUserByLogin(login).orElseThrow(() ->
                new EntityNotFoundException("Не найден пользователь в бд"));

        Reservation reservation = new Reservation(user.getId(), hotel.getId());
        reservationRepository.save(reservation);
        return "200";
    }
}
