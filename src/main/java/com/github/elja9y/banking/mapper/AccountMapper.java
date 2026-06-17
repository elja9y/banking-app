package com.github.elja9y.banking.mapper;

import com.github.elja9y.banking.dto.AccountResponse;
import com.github.elja9y.banking.dto.CreateAccountRequest;
import com.github.elja9y.banking.entity.Account;

public class AccountMapper {
    public static Account mapToAccount(CreateAccountRequest request) {
        Account account = new Account(
                null,
                request.accountHolderName(),
                request.balance()
        );
        return account;
    }
    public static AccountResponse mapToAccountResponse(Account account){
        AccountResponse accountRequest = new AccountResponse(
                account.getId(),
                account.getAccountHolderName(),
                account.getBalance()
        );
        return accountRequest;
    }
}

