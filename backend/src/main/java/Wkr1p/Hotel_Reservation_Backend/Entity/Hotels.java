package Wkr1p.Hotel_Reservation_Backend.Entity;


import jakarta.persistence.*;
import lombok.Getter;

@Getter
@Entity
@Table(name = "hotel")
public class Hotels {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(name = "price")
    private int price;

    @Column(name = "name")
    private String name;

    @Column(name = "descriptions")
    private String descriptions;

    @Column(name = "rating")
    private int rating;


    public Hotels(){
    }

}
