package com.TopGun.account_service.Controller;

import com.TopGun.account_service.Entity.Account;
import com.TopGun.account_service.Repository.AccountRepository;
import com.TopGun.account_service.Service.AccountService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/accounts")
public class AccountController {

    private final AccountService accountService;
    private final AccountRepository accountRepository;

    public AccountController(AccountService accountService, AccountRepository accountRepository) {
        this.accountService = accountService;
        this.accountRepository = accountRepository;
    }
    
    // AccountController.java
   /* @PutMapping("/{accountId}/update-balance")
    public ResponseEntity<Account> updateBalance(
            @PathVariable Long accountId,
            @RequestParam Double amount) {

        Account updated = accountService.updateBalance(accountId, amount);
        if (updated == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(updated);
    }

    */

    // ➕ Create account
    @PostMapping
    public Account createAccount(@RequestBody Account account) {
        return accountRepository.save(account);
    }

    // 🔍 Get account by ID
    @GetMapping("/{id}")
    public Account getAccountById(@PathVariable Long id) {
        return accountRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Account not found: " + id));
    }

    // 📋 List all accounts
    @GetMapping
    public List<Account> getAllAccounts() {
        return accountRepository.findAll();
    }

    // 💰 Update balance
    @PutMapping("/{id}/update-balance")
    public Account updateBalance(@PathVariable Long id, @RequestParam Double amount) {
        Account acc = accountRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Account not found: " + id));

        acc.setBalance(acc.getBalance() + amount);

        if (acc.getBalance() < 0) {
            throw new RuntimeException("❌ Insufficient balance for account: " + id);
        }

        return accountRepository.save(acc);
    }

}
