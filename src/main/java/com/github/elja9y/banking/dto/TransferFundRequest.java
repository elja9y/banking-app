package com.github.elja9y.banking.dto;

public record TransferFundRequest(Long fromAccountId, Long toAccountId, double amount) {}
