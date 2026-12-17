package Wkr1p.Hotel_Reservation_Backend.Entity.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class RegistrationRequest {
    @NotBlank(message = "Логин не может быть пустым")
    @Size(min = 3, max = 16, message = "Логин может быть от 3 до 16")
    @Pattern(regexp = "^[0-9a-zA-Z_.-]+$",
             message = "В логине должны содержаться только буквы, цифры и спец.символы: _ . -")
    private String login;

    @NotBlank(message = "email не может быть пустым")
    @Pattern(regexp = "^[0-9a-zA-Z_@.-]+$",
            message = "В email должны содержаться только буквы, цифры и спец.символы: _ . - @")
    private String email;

    @NotBlank(message = "Пароль не может быть пустым")
    @Size(min = 8, max = 16, message = "Пароль должен быть от 8 до 16")
    private String password;
}