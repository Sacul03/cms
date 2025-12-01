package crm.svc.cms.common.response;

import jakarta.servlet.http.HttpServletRequest;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@Builder
@NoArgsConstructor
public class BaseResponse<T> {
    private int status;
    private String message;
    private T data;
    private LocalDateTime timestamp;

    public BaseResponse(String message, T data, LocalDateTime timestamp){
        this.message = message;
        this.data = data;
        this.timestamp = timestamp;
    }

    public static <T> BaseResponse<T> ok(String message, T data, int status){
        return new BaseResponse<T>(status, message, data, LocalDateTime.now());
    }

    public static <T> BaseResponse<T> error(String message, int status){
        return new BaseResponse<T>(status, message, null, LocalDateTime.now());
    }

}
