package Wkr1p.Hotel_Reservation_Backend.Exeption.handler;


import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalRestExceptionHandler {

    @ExceptionHandler
    public Map<String, String> validationAuthException(MethodArgumentNotValidException er){
        Map<String, String> errors = new HashMap<>();
                er
                .getBindingResult()
                .getAllErrors()
                .forEach(error -> {
                    String fieldName = ((FieldError) error).getField();
                    String errorMessage = error.getDefaultMessage();
                    errors.put("errorMessage-" + fieldName, errorMessage);
                });
        return errors;
    }

}
