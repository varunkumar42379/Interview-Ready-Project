package com.practice.POSTMAN_CRUD_MYSQL.model.DTO;

import java.math.BigDecimal;

public record TransferRequest(
        String fromAccount,
        String toAccount,
        BigDecimal amount
) {
}
