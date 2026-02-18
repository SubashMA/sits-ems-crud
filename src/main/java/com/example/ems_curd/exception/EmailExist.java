package com.example.ems_curd.exception;

public class EmailExist extends RuntimeException {
    public EmailExist(String message) {
        super(message);
    }
}
