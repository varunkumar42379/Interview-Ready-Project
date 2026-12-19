package com.practice.POSTMAN_CRUD_MYSQL.exception;

public class InsufficientBalanceException extends RuntimeException {

    public InsufficientBalanceException(String message) {
        super(message);
    }
}
