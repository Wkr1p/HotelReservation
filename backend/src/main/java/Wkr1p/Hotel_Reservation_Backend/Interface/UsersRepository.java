package Wkr1p.Hotel_Reservation_Backend.Interface;

import Wkr1p.Hotel_Reservation_Backend.Entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UsersRepository extends JpaRepository<User, Integer> {
    Optional<User> findUserByLogin(String login);
    Optional<User> findUserById(int id);

    Boolean existsByLogin(String login);

    Boolean existsByEmail(String email);
}
