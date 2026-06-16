package com.github.elja9y.banking.repository;

import com.github.elja9y.banking.entity.Account;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AccountRepository extends JpaRepository<Account, Long> {

}
