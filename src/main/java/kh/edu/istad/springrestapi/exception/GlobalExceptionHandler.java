package kh.edu.istad.springrestapi.exception;

import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestControllerAdvice
@Slf4j
public class GlobalExceptionHandler {

    @ExceptionHandler({MethodArgumentNotValidException.class})
    public ProblemDetail handleValidationException(
            MethodArgumentNotValidException e
    ){
        List<Map<String, Object>> errors = new ArrayList<>();
        e.getFieldErrors().forEach((error)->{
            Map<String, Object> map = new HashMap<>();
            map.put("field", error.getField());
            map.put("message", error.getDefaultMessage());

            errors.add(map);
        });

        ProblemDetail problemDetail = ProblemDetail.forStatusAndDetail(
                e.getStatusCode(),
                "Request content is invalid"
        );
        problemDetail.setProperty("errors", errors);
        return problemDetail;
    }

    @ExceptionHandler(ResponseStatusException.class)
    public ResponseEntity<?> handleResponseStatusException(
            ResponseStatusException ex)
    {

        RestErrorResponse<?> response = RestErrorResponse.builder()
                .message("Business logic error, please check")
                .status(ex.getStatusCode().value())
                .timestamp(LocalDateTime.now())
                .details(ex.getReason())
                .build();

        return ResponseEntity.status(ex.getStatusCode()).body(response);
    }
}
//public class GlobalExceptionHandler {
//
//    @ExceptionHandler(MethodArgumentNotValidException.class)
//    public ProblemDetail handleValidationException(MethodArgumentNotValidException e) {
//        List> errorAttributes = new ArrayList<>();
//        e.getFieldErrors().forEach(fieldError -> {
//            Map<String, Object> map = new HashMap<>();
//            map.put("field", fieldError.getField());
//            map.put("reason", fieldError.getDefaultMessage());
//            errors.add(map);
//        });
//
//        ProblemDetail pd = ProblemDetail.forStatusAndDetail(
//                e.getStatusCode(),
//                "Request content is invalid!"
//        );
//        pd.setProperty("errors", errors);
//
//        return pd;
//    }
//
//    @ExceptionHandler(ResponseStatusException.class)
//    public ResponseEntity<RestErrorResponse<String>> handleResponseStatusException(ResponseStatusException e) {
//        log.error("ResponseStatusException: {}", e.getMessage());
//
//        RestErrorResponse<String> response = RestErrorResponse.<String>builder()
//                .message("Business logic error, please check")
//                .status(e.getStatusCode().value())
//                .timestamp(LocalDateTime.now())
//                .details(e.getReason())
//                .build();
//
//        return ResponseEntity.status(e.getStatusCode()).body(response);
//    }
//
//    @ExceptionHandler(IllegalArgumentException.class)
//    public ResponseEntity<RestErrorResponse<String>> handleIllegalArgumentException(IllegalArgumentException e) {
//        log.error("IllegalArgumentException: {}", e.getMessage());
//
//        RestErrorResponse<String> response = RestErrorResponse.<String>builder()
//                .message("Invalid request argument")
//                .status(HttpStatus.BAD_REQUEST.value())
//                .timestamp(LocalDateTime.now())
//                .details(e.getMessage())
//                .build();
//
//        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
//    }
//}