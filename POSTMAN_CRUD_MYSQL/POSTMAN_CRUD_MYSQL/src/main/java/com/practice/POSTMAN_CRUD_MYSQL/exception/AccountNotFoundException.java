package com.practice.POSTMAN_CRUD_MYSQL.exception;

public class AccountNotFoundException extends RuntimeException {

    public AccountNotFoundException(String message) {
        super(message);
    }
}
