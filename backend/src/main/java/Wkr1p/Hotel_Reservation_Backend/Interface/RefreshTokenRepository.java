package Wkr1p.Hotel_Reservation_Backend.Interface;

import Wkr1p.Hotel_Reservation_Backend.Entity.RefreshToken;
import org.springframework.data.repository.CrudRepository;

import java.util.Optional;

public interface RefreshTokenRepository extends CrudRepository<RefreshToken, String> {

    Optional<RefreshToken> findByUserId(Integer userId);
    Optional<RefreshToken> findByToken(String token);

    Boolean existsByToken(String token);

    void deleteByToken(String token);

}
