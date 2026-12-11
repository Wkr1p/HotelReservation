package Wkr1p.Hotel_Reservation_Backend.Interface;

import Wkr1p.Hotel_Reservation_Backend.Object.Hotel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface HotelReservationRepository extends JpaRepository<Hotel, Integer> {
}
