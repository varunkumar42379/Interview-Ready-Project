package com.practice.POSTMAN_CRUD_MYSQL.controller;

import com.practice.POSTMAN_CRUD_MYSQL.model.BankTransaction;
import com.practice.POSTMAN_CRUD_MYSQL.model.DTO.*;
import com.practice.POSTMAN_CRUD_MYSQL.service.TransactionService;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/transactions")
public class TransactionController {

    private final TransactionService transactionService;

    public TransactionController(
            TransactionService transactionService) {
        this.transactionService = transactionService;
    }

    // Deposit
    @PostMapping("/deposit")
    public ResponseEntity<BankTransaction> deposit(
            @RequestBody DepositRequest request) {

        return ResponseEntity.ok(
                transactionService.deposit(request)
        );
    }

    // Withdraw
    @PostMapping("/withdraw")
    public ResponseEntity<BankTransaction> withdraw(
            @RequestBody DepositRequest request) {

        return ResponseEntity.ok(
                transactionService.withdraw(request)
        );
    }

    // Transfer
    @PostMapping("/transfer")
    public ResponseEntity<BankTransaction> transfer(
            @RequestBody TransferRequest request) {

        return ResponseEntity.ok(
                transactionService.transfer(request)
        );
    }

    // Transaction History
    @GetMapping("/history/{accountNumber}")
    public ResponseEntity<List<BankTransaction>> getHistory(
            @PathVariable String accountNumber) {

        return ResponseEntity.ok(
                transactionService.getTransactionHistory(accountNumber)
        );
    }
}
