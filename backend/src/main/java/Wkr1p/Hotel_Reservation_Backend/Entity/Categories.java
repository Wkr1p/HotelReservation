package Wkr1p.Hotel_Reservation_Backend.Entity;


import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;

import java.util.HashSet;
import java.util.Set;

@Getter
@Entity
@Table(name = "category")
public class Categories {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @NotNull
    @Column(name = "id_category", nullable = false)
    private int idCategory;

    @NotNull
    @Column(name = "category", nullable = false)
    private String category;

    public Categories() {
    }

}
