package Wkr1p.Hotel_Reservation_Backend.Interface;

import Wkr1p.Hotel_Reservation_Backend.Entity.RefreshToken;
import org.springframework.data.repository.CrudRepository;

import java.util.Optional;

public interface RefreshTokenRepository extends CrudRepository<RefreshToken, Integer> {

    Optional<RefreshToken> findByUserId(Integer userId);

}
