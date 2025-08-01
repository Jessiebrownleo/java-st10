package com.example.st10.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class SuccessResponse {
    private int status;
    private String message;
    private Object data;
    
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime timestamp;
    
    public SuccessResponse() {
        this.timestamp = LocalDateTime.now();
    }
    
    public SuccessResponse(int status, String message) {
        this();
        this.status = status;
        this.message = message;
    }
    
    public SuccessResponse(int status, String message, Object data) {
        this(status, message);
        this.data = data;
    }
}