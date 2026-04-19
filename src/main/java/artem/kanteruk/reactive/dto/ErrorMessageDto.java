package artem.kanteruk.reactive.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ErrorMessageDto {
    private Integer errorCode;
    private String errorMessage;
}
