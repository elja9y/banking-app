package com.github.elja9y.banking.service;

import com.github.elja9y.banking.dto.CreateAccountRequest;
import com.github.elja9y.banking.dto.AccountResponse;
import com.github.elja9y.banking.dto.TransferFundRequest;

import java.util.List;

public interface AccountService {
    AccountResponse createAccount(CreateAccountRequest account);
    AccountResponse getAccountById(Long id);
    AccountResponse deposit(Long id, double amount);
    AccountResponse withdraw(Long id, double amount);
    List<AccountResponse> getAllAccounts();
    void deleteAccount(Long id);
    void transferFunds(TransferFundRequest transferFundRequest);
}
