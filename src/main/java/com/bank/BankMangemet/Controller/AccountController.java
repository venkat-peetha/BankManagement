package com.bank.BankMangemet.Controller;

import com.bank.BankMangemet.Model.Account;
import com.bank.BankMangemet.Service.AccountService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/accounts")
public class AccountController {

    private final AccountService accountService;

    public AccountController(AccountService accountService) {
        this.accountService = accountService;
    }

    @PostMapping
    public Account createAccount(@RequestBody Account account) {
        return accountService.createAccount(account);
    }

    @GetMapping("/{accountNumber}")
    public Account getAccount(@PathVariable String accountNumber) {
        return accountService.getAccountByNumber(accountNumber);
    }

    @GetMapping
    public List<Account> getAllAccounts() {
        return accountService.getAllAccounts();
    }

    @PutMapping("/deposit/{accountNumber}")
    public Account deposit(@PathVariable String accountNumber, @RequestParam Double amount) {
        return accountService.deposit(accountNumber, amount);
    }

    @PutMapping("/withdraw/{accountNumber}")
    public Account withdraw(@PathVariable String accountNumber, @RequestParam Double amount) {
        return accountService.withdraw(accountNumber, amount);
    }

    @PutMapping("/transfer")
    public String transfer(@RequestParam String fromAccount,
                           @RequestParam String toAccount,
                           @RequestParam Double amount) {
        return accountService.transfer(fromAccount, toAccount, amount);
    }

    @DeleteMapping("/{accountNumber}")
    public String deleteAccount(@PathVariable String accountNumber) {
        accountService.deleteAccount(accountNumber);
        return "Account deleted successfully";
    }
}
