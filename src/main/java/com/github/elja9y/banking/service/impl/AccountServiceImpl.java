package com.github.elja9y.banking.service.impl;

import com.github.elja9y.banking.dto.AccountDto;
import com.github.elja9y.banking.entity.Account;
import com.github.elja9y.banking.exception.AccountException;
import com.github.elja9y.banking.mapper.AccountMapper;
import com.github.elja9y.banking.repository.AccountRepository;
import com.github.elja9y.banking.service.AccountService;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class AccountServiceImpl implements AccountService {
    private AccountRepository accountRepository;

    public AccountServiceImpl(AccountRepository accountRepository){
        this.accountRepository = accountRepository;
    }

    @Override
    public AccountDto createAccount(AccountDto accountDto) {
        Account account = AccountMapper.mapToAccount(accountDto);
        Account savedAccount = accountRepository.save(account);

        return AccountMapper.mapToAccountDto(savedAccount);
    }

    @Override
    public AccountDto getAccountById(Long id) {
        Account account = getAccountEntityById(id);
        return AccountMapper.mapToAccountDto(account);
    }

    @Override
    public  AccountDto deposit(Long id, double amount){
        Account account = getAccountEntityById(id);
        account.setBalance(account.getBalance() + amount);

        Account savedAccount = accountRepository.save(account);

        return AccountMapper.mapToAccountDto(savedAccount);
    }

    @Override
    public AccountDto withdraw(Long id, double amount) {
        Account account = getAccountEntityById(id);

        if(account.getBalance() < amount)
            throw new RuntimeException("Insufficient balance");

        account.setBalance(account.getBalance() - amount);

        Account savedAccount = accountRepository.save(account);

        return AccountMapper.mapToAccountDto(savedAccount);
    }

    @Override
    public List<AccountDto> getAllAccounts(){
        List<Account> accounts = accountRepository.findAll();

//        List<AccountDto> accountDtos = accounts
//                .stream()
//                .map(a -> new AccountDto(
//                        a.getId(),
//                        a.getAccountHolderName(),
//                        a.getBalance()
//                ))
//                .toList();           //or .collect(Collectors.toList()) for older Java versions

        List<AccountDto> accountDtos = accounts
                .stream()
                .map(a -> AccountMapper.mapToAccountDto(a))
                .toList();           //or .collect(Collectors.toList()) for older Java versions

        return accountDtos;
    }

    @Override
    public void deleteAccount(Long id){
        Account account = getAccountEntityById(id);

        accountRepository.deleteById(id);
    }

    // helper used in multiple places
    private Account getAccountEntityById(Long id) {
        return accountRepository
                .findById(id)
                .orElseThrow(() -> new AccountException("Account does not exist"));
    }
}
