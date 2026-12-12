package Wkr1p.Hotel_Reservation_Backend.Entity.dto;

import lombok.Data;

@Data
public class RegisterRequest {
    private String login;
    private String email;
    private String password;
}
