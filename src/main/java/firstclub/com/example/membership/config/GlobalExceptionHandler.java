package firstclub.com.example.membership.config;

import firstclub.com.example.membership.exception.MembershipException;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.LinkedHashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(MembershipException.class)
    public ResponseEntity<Map<String, Object>> handleMembershipException(MembershipException ex) {
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("code", ex.getError().getCode());
        body.put("message", ex.getMessage());
        return ResponseEntity.status(ex.getError().getHttpStatus()).body(body);
    }
}
