package com.devconnect.DevConnect.dto;

import com.fasterxml.jackson.annotation.JsonInclude;

import java.time.LocalDateTime;
import java.util.Map;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class ErrorResponseDTO {

    private int status;

    private String error;

    private String message;

    private String path;

    private Map<String,String>errors;

    private LocalDateTime timestamp;

    public ErrorResponseDTO(){};

    public ErrorResponseDTO(String status,String message,String path,String errors){
        this.status = status;
        this.errors = errors;
        this.message=message;
        this.path = path;
        this.timestamp = LocalDateTime.now();


    }

    public int getStatus() {
        return status;
    }

    public String getError() {
        return error;
    }

    public String getMessage() {
        return message;
    }

    public String getPath() {
        return path;
    }

    public Map<String, String> getErrors() {
        return errors;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }


}
