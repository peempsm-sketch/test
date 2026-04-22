package com.example.employee.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice // ทำหน้าที่คอยดักฟัง Error ทั่วทั้งโปรเจกต์
public class GlobalExceptionHandler {

    // 1. ดักจับ Error จาก @Valid (400 Bad Request)
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, Object>> handleValidationExceptions(MethodArgumentNotValidException ex) {
        Map<String, Object> body = new HashMap<>(); //

        // วนลูปดึง Error แต่ละฟิลด์มาเก็บไว้ใน Map
        ex.getBindingResult().getAllErrors().forEach((error) -> {
            String fieldName = ((FieldError) error).getField();
            String errorMessage = error.getDefaultMessage();
            // นำใส่เข้า body โดยตรงเพื่อให้ "positionId": "..." อยู่ระดับนอกสุด
            body.put(fieldName, errorMessage);
        });

        // ถ้ายังต้องการระบุ Status Code ใน JSON ด้วย
        // body.put("status", 400);

        return new ResponseEntity<>(body, HttpStatus.BAD_REQUEST);
    }

    // 2. ดักจับ Error ทั่วไปจาก Service (เช่น Position not found)
    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<Map<String, Object>> handleRuntimeExceptions(RuntimeException ex) {
        Map<String, Object> body = new HashMap<>();
        body.put("status", 400);
        body.put("message", ex.getMessage()); // จะแสดงแค่ข้อความที่เรา throw ไว้ ไม่โชว์โค้ดเยอะๆ

        return new ResponseEntity<>(body, HttpStatus.BAD_REQUEST);
    }
}