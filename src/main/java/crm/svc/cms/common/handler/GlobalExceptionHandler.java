package crm.svc.cms.common.handler;

import crm.svc.cms.common.exception.ConflictException;
import crm.svc.cms.common.exception.NotFoundException;
import crm.svc.cms.common.response.BaseResponse;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(NotFoundException.class)
    public ResponseEntity<BaseResponse<Object>> handleNotFound(NotFoundException ex) {
        BaseResponse<Object> response =
                BaseResponse.error(ex.getMessage(), HttpStatus.NOT_FOUND.value());

        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
    }

    @ExceptionHandler(ConflictException.class)
    public ResponseEntity<BaseResponse<Object>> handleConflict(ConflictException ex) {
        BaseResponse<Object> response =
                BaseResponse.error(ex.getMessage(), HttpStatus.CONFLICT.value());

        return ResponseEntity.status(HttpStatus.CONFLICT).body(response);
    }

//    @ExceptionHandler(Exception.class)
//    public ResponseEntity<BaseResponse<Object>> handleGeneric(Exception ex) {
//        BaseResponse<Object> response =
//                BaseResponse.error("Internal server error", HttpStatus.INTERNAL_SERVER_ERROR.value());
//
//        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
//    }
//
    @ExceptionHandler(Exception.class)
    public ResponseEntity<?> handleException(HttpServletRequest request, Exception ex) {

        String path = request.getRequestURI();

        // ⛔ BLOCKING SWAGGER — harus dilepas
        if (path.startsWith("/v3") || path.startsWith("/swagger")) {
            return ResponseEntity.status(500).body(ex.getMessage());
        }

        BaseResponse<?> response = BaseResponse.error(
                "Internal server error",
                500
        );

        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
    }
}
