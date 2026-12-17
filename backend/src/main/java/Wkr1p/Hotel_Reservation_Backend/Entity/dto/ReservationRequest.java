package Wkr1p.Hotel_Reservation_Backend.Entity.dto;


import lombok.Getter;

@Getter
public class ReservationRequest {
    private String accessToken;
    private int hotelId;
}
