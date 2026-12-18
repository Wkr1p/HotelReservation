package Wkr1p.Hotel_Reservation_Backend.Entity;


import lombok.Getter;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.redis.core.RedisHash;
import org.springframework.data.redis.core.TimeToLive;
import org.springframework.data.redis.core.index.Indexed;

import java.util.concurrent.TimeUnit;

@RedisHash("refresh_token")
@Getter
@NoArgsConstructor
public class RefreshToken {

    @Id
    private String token;

    @Indexed
    private Integer userId;

    @TimeToLive(unit = TimeUnit.DAYS)
    private Long expiration;

    public RefreshToken(Integer userId, String token, Long expiration){
        this.userId = userId;
        this.token = token;
        this.expiration = expiration;
    }

}
