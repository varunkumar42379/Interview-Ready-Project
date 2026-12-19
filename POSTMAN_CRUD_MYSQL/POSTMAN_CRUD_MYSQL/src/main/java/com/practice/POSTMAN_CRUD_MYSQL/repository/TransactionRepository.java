package com.practice.POSTMAN_CRUD_MYSQL.repository;

import com.practice.POSTMAN_CRUD_MYSQL.model.BankTransaction;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface TransactionRepository
        extends JpaRepository<BankTransaction, Long> {

    List<BankTransaction> findByFromAccountOrToAccountOrderByTransactionDateDesc(
            String fromAccount, String toAccount
    );
}
