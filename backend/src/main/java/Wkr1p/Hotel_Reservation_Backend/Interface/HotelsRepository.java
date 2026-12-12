package Wkr1p.Hotel_Reservation_Backend.Interface;

import Wkr1p.Hotel_Reservation_Backend.Entity.Hotels;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface HotelsRepository extends JpaRepository<Hotels, Integer> {
}
