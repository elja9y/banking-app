package com.github.elja9y.banking.controller;

import com.github.elja9y.banking.dto.*;
import com.github.elja9y.banking.entity.Transaction;
import com.github.elja9y.banking.service.AccountService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/accounts")
public class AccountController {
    private AccountService accountService;

    public AccountController(AccountService accountService){
        this.accountService = accountService;
    }

    @PostMapping
    public ResponseEntity<AccountResponse> addAccount(@RequestBody CreateAccountRequest request){
        return new ResponseEntity<AccountResponse>(accountService.createAccount(request), HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<AccountResponse> getAccountById(@PathVariable Long id){
        return ResponseEntity.ok(accountService.getAccountById(id));
    }

    @PutMapping("/{id}/deposit")
    public ResponseEntity<AccountResponse> deposit(@PathVariable Long id,
                                                        @RequestBody AmountRequest request) {

        AccountResponse accountRequest = accountService.deposit(id, request.amount());
        return ResponseEntity.ok(accountRequest);
    }

    @PutMapping("/{id}/withdraw")
    public ResponseEntity<AccountResponse> withdraw(@PathVariable Long id,
                                                         @RequestBody AmountRequest request){

        AccountResponse accountRequest = accountService.withdraw(id, request.amount());
        return ResponseEntity.ok(accountRequest);
    }

    @GetMapping
    public ResponseEntity<List<AccountResponse>> getAllAccounts(){
        return ResponseEntity.ok(accountService.getAllAccounts());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteAccount(@PathVariable Long id){
        accountService.deleteAccount(id);
        return ResponseEntity.ok("Account deleted successfully");
    }

    @PutMapping("/transfer")
    public ResponseEntity<String> transferFunds(@RequestBody TransferFundRequest transferFundRequest){
        accountService.transferFunds(transferFundRequest);

        return ResponseEntity.ok("Transfer succeeded");
    }

    @GetMapping("/{id}/transactions")
    public ResponseEntity<List<TransactionLogResponse>> getAccountTransactions(@PathVariable Long id) {
        List<TransactionLogResponse> transactions = accountService.getAccountTransactions(id);

        return ResponseEntity.ok(transactions);
    }

}
