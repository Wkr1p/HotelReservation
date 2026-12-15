package Wkr1p.Hotel_Reservation_Backend.Entity;


import jakarta.annotation.Nullable;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashSet;
import java.util.Set;

@Getter
@Entity
@Table(name = "users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @NotNull
    @Column(name = "id", nullable = false)
    private int id;

    @NotNull
    @Column(name = "login", nullable = false)
    private String login;

    @NotNull
    @Column(name = "password", nullable = false)
    private String password;

    @NotNull
    @Column(name = "email", nullable = false)
    private String email;

    @Enumerated(EnumType.STRING)
    @NotNull
    @Column(name = "status", nullable = false)
    private UserStatus status;

    @ManyToMany
    @NotNull
    @JoinTable(name = "users_booked_hotels",
            joinColumns = @JoinColumn(name = "user_id"),
            inverseJoinColumns = @JoinColumn(name = "booked_hotels_id"))
    private final Set<Hotels> bookedHotels = new HashSet<>();

    public void SetBookedHotels(Hotels hotels){
        this.bookedHotels.add(hotels);
    }
    public User(){
    }
    public User(String login, String email, String password, UserStatus userStatus){
        this.login = login;
        this.email = email;
        this.password = password;
        this.status = userStatus;
    }
}
