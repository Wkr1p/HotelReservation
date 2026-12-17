package Wkr1p.Hotel_Reservation_Backend.Service;

import Wkr1p.Hotel_Reservation_Backend.Entity.User;
import Wkr1p.Hotel_Reservation_Backend.Entity.dto.ReservationRequest;
import Wkr1p.Hotel_Reservation_Backend.Interface.HotelsRepository;
import Wkr1p.Hotel_Reservation_Backend.Entity.Hotels;
import Wkr1p.Hotel_Reservation_Backend.Interface.UsersRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class HotelsService {

    private final HotelsRepository hotelsRepository;

    public HotelsService(
            HotelsRepository hotelsRepository
    ){
        this.hotelsRepository = hotelsRepository;
    }

    public List<Hotels> getAllHotel(){
        return hotelsRepository.findAll();
    }

    public Hotels searchHotelId(int id){
        if (hotelsRepository.getReferenceById(id) == null || hotelsRepository.getReferenceById(id).equals(""))
        {
            return null;
        }
        return hotelsRepository.getReferenceById(id);
    }
}
