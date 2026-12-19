package com.practice.POSTMAN_CRUD_MYSQL.repository;

import com.practice.POSTMAN_CRUD_MYSQL.model.Account;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface AccountRepository
        extends JpaRepository<Account, Long> {

    Optional<Account> findByAccountNumber(String accountNumber);

    boolean existsByAccountNumber(String accountNumber);
}
