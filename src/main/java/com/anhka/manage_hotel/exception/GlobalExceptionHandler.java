package com.anhka.manage_hotel.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;
import java.util.LinkedHashMap;
import java.util.Map;

@RestControllerAdvice // Đánh dấu đây là bộ lọc lỗi cho toàn bộ Controller
public class GlobalExceptionHandler {

    // Bắt đúng cái loại lỗi RuntimeException mà ông ném ra ở Service
    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<Object> handleRuntimeException(RuntimeException ex) {
        
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("timestamp", LocalDateTime.now());
        body.put("status", HttpStatus.BAD_REQUEST.value()); // Trả về 400 thay vì 500
        body.put("error", "Bad Request");
        
        // Lấy chính xác cái câu "Phòng này đã có khách đặt..." của ông
        body.put("message", ex.getMessage()); 

        
        return new ResponseEntity<>(body, HttpStatus.BAD_REQUEST);
    }
}