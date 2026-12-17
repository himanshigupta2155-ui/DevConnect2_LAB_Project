package com.devconnect.DevConnect.exception;

public class DuplicateResourceException extends RuntimeException {

    private final String resourceName;
    private final String fieldName;
    private final String fieldValue;


    public DuplicateResourceException(String resourceName,String fieldName,String fieldValue) {
//        super(String.format "%s not found %s );
        this.resourceName=resourceName;
        this.fieldName=fieldName;
        this.fieldValue=fieldValue;
    }
}
