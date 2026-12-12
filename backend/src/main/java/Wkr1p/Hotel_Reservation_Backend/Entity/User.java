package Wkr1p.Hotel_Reservation_Backend.Entity;


import jakarta.persistence.*;
import lombok.Getter;

@Getter
@Entity
@Table(name = "users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private int id;
    @Column(name = "login")
    private String login;
    @Column(name = "password")
    private String password;
    @Column(name = "email")
    private String email;

    @Enumerated(EnumType.STRING)
    @Column(name = "status")
    private UserStatus status;

    public User(){
    }
    public User(String login, String email, String password, UserStatus userStatus){
        this.login = login;
        this.email = email;
        this.password = password;
        this.status = userStatus;
    }

}
