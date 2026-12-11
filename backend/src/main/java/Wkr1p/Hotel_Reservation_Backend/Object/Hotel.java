package Wkr1p.Hotel_Reservation_Backend.Object;


import jakarta.persistence.*;

@Entity
@Table(name = "hotel")
public class Hotel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(name = "price")
    private int price;

    @Column(name = "name")
    private String name;

    @Column(name = "descriptions")
    private String descriptions;


    public Hotel(){
    }

    public int getPrice(){
        return price;
    }
    public String getName(){
        return name;
    }
    public String getDescriptions(){
        return descriptions;
    }
    public int getId(){
        return id;
    }

}
