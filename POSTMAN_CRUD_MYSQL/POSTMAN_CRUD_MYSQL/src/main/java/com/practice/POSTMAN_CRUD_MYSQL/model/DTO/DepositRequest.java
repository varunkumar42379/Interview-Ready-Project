package com.practice.POSTMAN_CRUD_MYSQL.model.DTO;

import java.math.BigDecimal;

public record DepositRequest(
        String accountNumber,
        BigDecimal amount
) {
}
