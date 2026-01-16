package com.example.demohttpbackend.dto.response;

import java.time.LocalDateTime;

public class ErrorResponse {
    private int code;
    private String message;
    private LocalDateTime time;

    public ErrorResponse(int code, String message, LocalDateTime time) {
        this.code = code;
        this.message = message;
        this.time = time;
    }

    public int getCode() {
        return code;
    }

    public void setCode(int code) {
        this.code = code;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public LocalDateTime getTime() {
        return time;
    }

    public void setTime(LocalDateTime time) {
        this.time = time;
    }
}
