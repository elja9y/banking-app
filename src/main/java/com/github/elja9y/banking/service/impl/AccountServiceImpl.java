package com.github.elja9y.banking.service.impl;

import com.github.elja9y.banking.dto.CreateAccountRequest;
import com.github.elja9y.banking.dto.AccountResponse;
import com.github.elja9y.banking.dto.TransactionLogResponse;
import com.github.elja9y.banking.dto.TransferFundRequest;
import com.github.elja9y.banking.entity.Account;
import com.github.elja9y.banking.entity.Transaction;
import com.github.elja9y.banking.exception.AccountException;
import com.github.elja9y.banking.mapper.AccountMapper;
import com.github.elja9y.banking.mapper.TransactionMapper;
import com.github.elja9y.banking.repository.AccountRepository;
import com.github.elja9y.banking.repository.TransactionRepository;
import com.github.elja9y.banking.service.AccountService;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class AccountServiceImpl implements AccountService {
    private AccountRepository accountRepository;
    private TransactionRepository transactionRepository;

    private static final String TRANSACTION_TYPE_DEPOSITE = "DEPOSITE";
    private static final String TRANSACTION_TYPE_WITHDRAW = "WITHDRAW";
    private static final String TRANSACTION_TYPE_TRANSFER = "TRANSFER";



    public AccountServiceImpl(AccountRepository accountRepository,
                              TransactionRepository transactionRepository){
        this.accountRepository = accountRepository;
        this.transactionRepository = transactionRepository;
    }

    @Override
    public AccountResponse createAccount(CreateAccountRequest request) {
        Account account = AccountMapper.mapToAccount(request);
        Account savedAccount = accountRepository.save(account);

        return AccountMapper.mapToAccountResponse(savedAccount);
    }

    @Override
    public AccountResponse getAccountById(Long id) {
        Account account = getAccountEntityById(id);
        return AccountMapper.mapToAccountResponse(account);
    }

    @Override
    public AccountResponse deposit(Long id, double amount){
        Account account = getAccountEntityById(id);
        account.setBalance(account.getBalance() + amount);

        Account savedAccount = accountRepository.save(account);

        Transaction transaction = new Transaction();
        transaction.setAccountId(id);
        transaction.setAmount(amount);
        transaction.setTransactionType(TRANSACTION_TYPE_DEPOSITE);
        transaction.setTimestamp(LocalDateTime.now());

        transactionRepository.save(transaction);

        return AccountMapper.mapToAccountResponse(savedAccount);
    }

    @Override
    public AccountResponse withdraw(Long id, double amount) {
        Account account = getAccountEntityById(id);

        if(account.getBalance() < amount)
            throw new AccountException("Insufficient balance", "INSUFFICIENT_BALANCE", HttpStatus.BAD_REQUEST);

        account.setBalance(account.getBalance() - amount);

        Account savedAccount = accountRepository.save(account);

        Transaction transaction = new Transaction();
        transaction.setAccountId(id);
        transaction.setAmount(amount);
        transaction.setTransactionType(TRANSACTION_TYPE_WITHDRAW);
        transaction.setTimestamp(LocalDateTime.now());

        transactionRepository.save(transaction);

        return AccountMapper.mapToAccountResponse(savedAccount);
    }

    @Override
    public List<AccountResponse> getAllAccounts(){
        List<Account> accounts = accountRepository.findAll();

//        List<AccountDto> accountResponses = accounts
//                .stream()
//                .map(a -> new AccountResponse(
//                        a.getId(),
//                        a.getAccountHolderName(),
//                        a.getBalance()
//                ))
//                .toList();           //or .collect(Collectors.toList()) for older Java versions

        List<AccountResponse> accountResponses = accounts
                .stream()
                .map(a -> AccountMapper.mapToAccountResponse(a))
                .toList();           //or .collect(Collectors.toList()) for older Java versions

        return accountResponses;
    }

    @Override
    public void deleteAccount(Long id){
        Account account = getAccountEntityById(id);

        accountRepository.delete(account);
    }

    @Override
    public void transferFunds(TransferFundRequest transferFundRequest) {
        Account fromAccount =getAccountEntityById(transferFundRequest.fromAccountId());
        Account toAccount =getAccountEntityById(transferFundRequest.toAccountId());

        if(transferFundRequest.amount() > fromAccount.getBalance())
            throw new AccountException("Insufficient balance", "INSUFFICIENT_BALANCE", HttpStatus.BAD_REQUEST);

        fromAccount.setBalance(fromAccount.getBalance() - transferFundRequest.amount());
        toAccount.setBalance(toAccount.getBalance() + transferFundRequest.amount());

        accountRepository.save(fromAccount);
        accountRepository.save(toAccount);

        Transaction depositTransaction = new Transaction();
        depositTransaction.setAccountId(transferFundRequest.fromAccountId());
        depositTransaction.setAmount(transferFundRequest.amount());
        depositTransaction.setTransactionType(TRANSACTION_TYPE_TRANSFER);
        depositTransaction.setTimestamp(LocalDateTime.now());

//        Transaction withdrawTransaction = new Transaction();
//        withdrawTransaction.setAccountId(transferFundRequest.toAccountId());
//        withdrawTransaction.setAmount(transferFundRequest.amount());
//        withdrawTransaction.setTransactionType(TRANSACTION_TYPE_TRANSFER);
//        withdrawTransaction.setTimestamp(LocalDateTime.now());

        transactionRepository.save(depositTransaction);
//        transactionRepository.save(withdrawTransaction);
    }

    @Override
    public List<TransactionLogResponse> getAccountTransactions(Long id) {
        List<Transaction> transactionEntities = transactionRepository.findByAccountIdOrderByTimestampDesc(id);

        return TransactionMapper.toAccountTransactionsResponse(transactionEntities);
    }


    // helper used in multiple places
    private Account getAccountEntityById(Long id) {
        return accountRepository
                .findById(id)
                .orElseThrow(() -> new AccountException("Account does not exist", "ACCOUNT_NOT_FOUND", HttpStatus.NOT_FOUND));
    }
}
