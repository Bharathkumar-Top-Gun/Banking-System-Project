package com.TopGun.account_service.Service;

import com.TopGun.account_service.Entity.Account;
import com.TopGun.account_service.Repository.AccountRepository;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AccountService {
    
    private final AccountRepository accountRepository;

    public AccountService(AccountRepository accountRepository) {
        this.accountRepository = accountRepository;
    }


    public Account createAccount(Account account) {
        return accountRepository.save(account);
    }

    @Cacheable(value = "accounts", key = "#userId", unless = "#result == null || #result.isEmpty()")
    public List<Account> getAccountsByUserId(Long userId) {
        return accountRepository.findByUserId(userId);
    }

    public Account getAccountById(Long id) {
        return accountRepository.findById(id).orElse(null);
    }

    public Account updateBalance(Long accountId, Double amount) {
        Account account = getAccountById(accountId);
        if (account == null) return null;

        account.setBalance(account.getBalance() + amount); // amount can be negative for deduction
        return accountRepository.save(account);
    }
}
