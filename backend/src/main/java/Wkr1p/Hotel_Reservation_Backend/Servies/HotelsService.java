package Wkr1p.Hotel_Reservation_Backend.Servies;

import Wkr1p.Hotel_Reservation_Backend.Interface.HotelsRepository;
import Wkr1p.Hotel_Reservation_Backend.Entity.Hotels;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class HotelsService {

    private final HotelsRepository hotelsRepository;

    private HotelsService(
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
