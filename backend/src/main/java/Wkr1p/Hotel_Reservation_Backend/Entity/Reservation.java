package Wkr1p.Hotel_Reservation_Backend.Entity;


import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.HashSet;
import java.util.Set;

@Entity
@Data
@NoArgsConstructor
@Table(name = "users_booked_hotels")
public class Reservation {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "booked_id")
    private int id;

    @Column(name = "user_id")
    private int userId;

    @Column(name = "booked_hotels_id")
    private int bookedHotelId;

    public Reservation(int userId, int bookedHotelId){
        this.userId = userId;
        this.bookedHotelId = bookedHotelId;
    }
}
