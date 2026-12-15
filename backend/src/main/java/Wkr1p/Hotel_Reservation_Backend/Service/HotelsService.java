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
    private final AuthService authService;
    private final UsersRepository usersRepository;

    public HotelsService(
            HotelsRepository hotelsRepository,
            AuthService authService,
            UsersRepository usersRepository
    ){
        this.hotelsRepository = hotelsRepository;
        this.authService = authService;
        this.usersRepository = usersRepository;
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

    public String reservationHotel(ReservationRequest reservationRequest, int id){
        String login = reservationRequest.getAccessToken();
        User user = authService.checkLogin(login);
        Hotels hotel = hotelsRepository.findHotelsById(id).orElse(null);
        if(user == null)
        {
            return null;
        }
        System.out.println(user.getBookedHotels());
        user.SetBookedHotels(hotel);
        usersRepository.save(user);
        System.out.println(user.getBookedHotels());
        return "200";
    }
}
