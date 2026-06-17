package com.github.elja9y.banking.dto;

//@Data
//@AllArgsConstructor
//public class AccountDto {
//    private Long id;
//    private String accountHolderName;
//    private double balance;
//}

public record CreateAccountRequest(String accountHolderName, double balance) {}