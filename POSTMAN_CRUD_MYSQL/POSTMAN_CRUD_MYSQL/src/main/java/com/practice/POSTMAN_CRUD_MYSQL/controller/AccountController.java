package com.practice.POSTMAN_CRUD_MYSQL.controller;

import com.practice.POSTMAN_CRUD_MYSQL.model.Account;
import com.practice.POSTMAN_CRUD_MYSQL.model.DTO.AccountRequest;
import com.practice.POSTMAN_CRUD_MYSQL.service.AccountService;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/accounts")
public class AccountController {

    private final AccountService accountService;

    public AccountController(AccountService accountService) {
        this.accountService = accountService;
    }

    // Create Account
    @PostMapping
    public ResponseEntity<Account> createAccount(
            @RequestBody AccountRequest request) {

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(accountService.createAccount(request));
    }

    // Get All Accounts
    @GetMapping
    public ResponseEntity<List<Account>> getAllAccounts() {

        return ResponseEntity.ok(
                accountService.getAllAccounts()
        );
    }

    // Get Account By Account Number
    @GetMapping("/{accountNumber}")
    public ResponseEntity<Account> getAccount(
            @PathVariable String accountNumber) {

        return ResponseEntity.ok(
                accountService.getAccount(accountNumber)
        );
    }
}
