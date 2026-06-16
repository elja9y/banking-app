package com.github.elja9y.banking.dto;

import jakarta.persistence.Entity;
import lombok.*;

//@Data
//@AllArgsConstructor
//public class AccountDto {
//    private Long id;
//    private String accountHolderName;
//    private double balance;
//}

public record AccountDto(Long id, String accountHolderName, double balance) {}