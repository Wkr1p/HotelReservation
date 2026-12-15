package Wkr1p.Hotel_Reservation_Backend.Entity;


import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;

import java.util.HashSet;
import java.util.Set;

@Getter
@Entity
@Table(name = "hotel")
public class Hotels {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @NotNull
    @Column(name = "id", nullable = false)
    private int id;

    @NotNull
    @Column(name = "price", nullable = false)
    private int price;

    @NotNull
    @Column(name = "name", nullable = false)
    private String name;

    @NotNull
    @Column(name = "descriptions", nullable = false)
    private String descriptions;

    @NotNull
    @Column(name = "rating", nullable = false)
    private int rating;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "reservation_status", nullable = false)
    private HotelReservationStatus reservationStatus;

    @ManyToMany
    @JoinTable(
            name = "hotel_category",
            joinColumns = @JoinColumn(name = "id_hotel"),
            inverseJoinColumns = @JoinColumn(name = "id_category")
    )
    private Set<Categories> categories = new HashSet<>();

    public Hotels(){
    }

}
