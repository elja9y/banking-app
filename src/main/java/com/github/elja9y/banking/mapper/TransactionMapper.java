package com.github.elja9y.banking.mapper;

import com.github.elja9y.banking.dto.TransactionLogResponse;
import com.github.elja9y.banking.entity.Transaction;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

public class TransactionMapper {

    public static List<TransactionLogResponse> toAccountTransactionsResponse(List<Transaction> transactions) {
        return transactions.stream()
                .map(t -> new TransactionLogResponse(
                        t.getAmount(),
                        t.getTransactionType(),
                        t.getTimestamp()
                ))
                .toList();
    }
}