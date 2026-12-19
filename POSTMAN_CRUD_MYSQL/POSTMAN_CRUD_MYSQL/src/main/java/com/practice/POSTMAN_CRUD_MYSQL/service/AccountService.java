package com.practice.POSTMAN_CRUD_MYSQL.service;

import com.practice.POSTMAN_CRUD_MYSQL.model.Account;
import com.practice.POSTMAN_CRUD_MYSQL.model.DTO.AccountRequest;
import com.practice.POSTMAN_CRUD_MYSQL.repository.AccountRepository;
import com.practice.POSTMAN_CRUD_MYSQL.exception.AccountNotFoundException;

import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

@Service
public class AccountService {

    private final AccountRepository accountRepository;

    public AccountService(AccountRepository accountRepository) {
        this.accountRepository = accountRepository;
    }

    // Create Account
    public Account createAccount(AccountRequest request) {

        if (request.accountHolderName() == null ||
                request.accountHolderName().isBlank()) {
            throw new IllegalArgumentException(
                    "Account holder name is required");
        }

        Account account = new Account();

        account.setAccountNumber(
                "ACC" + UUID.randomUUID().toString()
                        .substring(0, 8).toUpperCase()
        );

        account.setAccountHolderName(request.accountHolderName());
        account.setBalance(BigDecimal.ZERO);

        return accountRepository.save(account);
    }

    // Get All Accounts
    public List<Account> getAllAccounts() {
        return accountRepository.findAll();
    }

    // Get Account By Account Number
    public Account getAccount(String accountNumber) {

        return accountRepository.findByAccountNumber(accountNumber)
                .orElseThrow(() ->
                        new AccountNotFoundException(
                                "Account not found: " + accountNumber
                        ));
    }
}
