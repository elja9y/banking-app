package com.github.elja9y.banking.dto;

import java.time.LocalDateTime;

public record TransactionLogResponse(
        double amount,
        String transactionType,
        LocalDateTime timestamp) {}
