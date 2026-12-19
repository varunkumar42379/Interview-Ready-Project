package com.practice.POSTMAN_CRUD_MYSQL.service;

import com.practice.POSTMAN_CRUD_MYSQL.model.*;
import com.practice.POSTMAN_CRUD_MYSQL.model.DTO.*;
import com.practice.POSTMAN_CRUD_MYSQL.repository.*;
import com.practice.POSTMAN_CRUD_MYSQL.exception.*;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

@Service
public class TransactionService {

    private final AccountRepository accountRepository;
    private final TransactionRepository transactionRepository;

    public TransactionService(
            AccountRepository accountRepository,
            TransactionRepository transactionRepository) {

        this.accountRepository = accountRepository;
        this.transactionRepository = transactionRepository;
    }

    // Deposit Money
    @Transactional
    public BankTransaction deposit(DepositRequest request) {

        validateAmount(request.amount());

        Account account = findAccount(request.accountNumber());

        account.setBalance(
                account.getBalance().add(request.amount())
        );

        accountRepository.save(account);

        BankTransaction transaction = new BankTransaction();

        transaction.setReferenceNumber(generateReference());
        transaction.setType(TransactionType.DEPOSIT);
        transaction.setAmount(request.amount());
        transaction.setToAccount(account.getAccountNumber());

        return transactionRepository.save(transaction);
    }

    // Withdraw Money
    @Transactional
    public BankTransaction withdraw(DepositRequest request) {

        validateAmount(request.amount());

        Account account = findAccount(request.accountNumber());

        if (account.getBalance().compareTo(request.amount()) < 0) {
            throw new InsufficientBalanceException(
                    "Insufficient balance in your account"
            );
        }

        account.setBalance(
                account.getBalance().subtract(request.amount())
        );

        accountRepository.save(account);

        BankTransaction transaction = new BankTransaction();

        transaction.setReferenceNumber(generateReference());
        transaction.setType(TransactionType.WITHDRAWAL);
        transaction.setAmount(request.amount());
        transaction.setFromAccount(account.getAccountNumber());

        return transactionRepository.save(transaction);
    }

    // Transfer Money
    @Transactional
    public BankTransaction transfer(TransferRequest request) {

        validateAmount(request.amount());

        if (request.fromAccount().equals(request.toAccount())) {
            throw new IllegalArgumentException(
                    "Cannot transfer to the same account");
        }

        Account sender = findAccount(request.fromAccount());
        Account receiver = findAccount(request.toAccount());

        if (sender.getBalance().compareTo(request.amount()) < 0) {
            throw new InsufficientBalanceException(
                    "Insufficient balance for transfer");
        }

        sender.setBalance(
                sender.getBalance().subtract(request.amount())
        );

        receiver.setBalance(
                receiver.getBalance().add(request.amount())
        );

        accountRepository.save(sender);
        accountRepository.save(receiver);

        BankTransaction transaction = new BankTransaction();

        transaction.setReferenceNumber(generateReference());
        transaction.setType(TransactionType.TRANSFER);
        transaction.setAmount(request.amount());
        transaction.setFromAccount(sender.getAccountNumber());
        transaction.setToAccount(receiver.getAccountNumber());

        return transactionRepository.save(transaction);
    }

    // Transaction History
    public List<BankTransaction> getTransactionHistory(
            String accountNumber) {

        findAccount(accountNumber);

        return transactionRepository
                .findByFromAccountOrToAccountOrderByTransactionDateDesc(
                        accountNumber, accountNumber
                );
    }

    // Helper method to find account
    private Account findAccount(String accountNumber) {

        return accountRepository.findByAccountNumber(accountNumber)
                .orElseThrow(() ->
                        new AccountNotFoundException(
                                "Account not found: " + accountNumber
                        ));
    }

    // Validate amount
    private void validateAmount(BigDecimal amount) {

        if (amount == null ||
                amount.compareTo(BigDecimal.ZERO) <= 0) {

            throw new IllegalArgumentException(
                    "Amount must be greater than zero");
        }
    }

    // Generate transaction reference
    private String generateReference() {
        return "TXN" + UUID.randomUUID()
                .toString().substring(0, 10).toUpperCase();
    }
}
