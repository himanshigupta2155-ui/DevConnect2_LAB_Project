package com.devconnect.DevConnect.exception;

public class BuisnessRuleViolationException extends RuntimeException {
    private final String violationCode;

    public BuisnessRuleViolationException(String violationCode ,String message) {

        super(message);
        this.violationCode=violationCode;
    }
}
