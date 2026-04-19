package artem.kanteruk.reactive.handler;

import artem.kanteruk.reactive.dto.ErrorMessageDto;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class ErrorHandler {

    @ExceptionHandler
    private ResponseEntity<ErrorMessageDto> handleException(Exception e) {
        return ResponseEntity.ofNullable(
                ErrorMessageDto.builder().errorCode(1).errorMessage(e.getMessage()).build()
        );
    }
}
