package Wkr1p.Hotel_Reservation_Backend.Servies;

import Wkr1p.Hotel_Reservation_Backend.Interface.HotelReservationRepository;
import Wkr1p.Hotel_Reservation_Backend.Object.Hotel;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class HotelReservationService {

    private final HotelReservationRepository hotelReservationRepository;

    private HotelReservationService(HotelReservationRepository hotelReservationRepository){
        this.hotelReservationRepository = hotelReservationRepository;
    }

    public List<Hotel> getAllHotel(){
        System.out.println("Сработал, вот список: " + hotelReservationRepository.findAll());
        return hotelReservationRepository.findAll();
    }
    public Hotel searchHotelId(int id){
        if (hotelReservationRepository.getReferenceById(id) == null || hotelReservationRepository.getReferenceById(id).equals(""))
        {
            return null;
        }
        return hotelReservationRepository.getReferenceById(id);
    }
}
