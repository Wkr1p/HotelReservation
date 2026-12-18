package Wkr1p.Hotel_Reservation_Backend.Interface;

import Wkr1p.Hotel_Reservation_Backend.Entity.Hotels;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface HotelsRepository extends JpaRepository<Hotels, Integer> {

    Optional<Hotels> findHotelsById(int id);

    Boolean existsById(int id);

    List<Hotels> id(int id);
}
