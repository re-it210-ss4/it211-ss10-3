package com.it211_ss10_03.exception;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.DataAccessResourceFailureException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import jakarta.persistence.LockTimeoutException;

@RestControllerAdvice
public class GlobalExceptionHandler {

    private static final Logger log = LoggerFactory.getLogger(GlobalExceptionHandler.class);

    @ExceptionHandler({DataAccessResourceFailureException.class, LockTimeoutException.class})
    public ResponseEntity<?> handleDatabaseErrors(Exception ex) {
        log.error("LỖI HỆ THỐNG (Database Error): {}", ex.getMessage(), ex);
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body("Hệ thống đang bận hoặc mất kết nối DB. Vui lòng thử lại sau.");
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<?> handleBusinessErrors(IllegalArgumentException ex) {
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(ex.getMessage());
    }
}
