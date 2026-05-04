package com.bank.BankMangemet.Service;

import com.bank.BankMangemet.Exceptions.AccountNotFoundException;
import com.bank.BankMangemet.Exceptions.InsufficientBalanceException;
import com.bank.BankMangemet.Model.Account;
import com.bank.BankMangemet.Repository.AccountRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AccountServiceImpl implements AccountService {

    private final AccountRepository accountRepository;

    public AccountServiceImpl(AccountRepository accountRepository) {
        this.accountRepository = accountRepository;
    }

    @Override
    public Account createAccount(Account account) {
        return accountRepository.save(account);
    }

    @Override
    public Account getAccountByNumber(String accountNumber) {
        return accountRepository.findByAccountNumber(accountNumber)
                .orElseThrow(() -> new AccountNotFoundException("Account not found"));
    }

    @Override
    public List<Account> getAllAccounts() {
        return accountRepository.findAll();
    }

    @Override
    public Account deposit(String accountNumber, Double amount) {
        Account account = getAccountByNumber(accountNumber);
        account.setBalance(account.getBalance() + amount);
        return accountRepository.save(account);
    }

    @Override
    public Account withdraw(String accountNumber, Double amount) {
        Account account = getAccountByNumber(accountNumber);

        if (account.getBalance() < amount) {
            throw new InsufficientBalanceException("Insufficient balance");
        }

        account.setBalance(account.getBalance() - amount);
        return accountRepository.save(account);
    }

    @Override
    public String transfer(String fromAccount, String toAccount, Double amount) {
        Account sender = getAccountByNumber(fromAccount);
        Account receiver = getAccountByNumber(toAccount);

        if (sender.getBalance() < amount) {
            throw new InsufficientBalanceException("Insufficient balance for transfer");
        }

        sender.setBalance(sender.getBalance() - amount);
        receiver.setBalance(receiver.getBalance() + amount);

        accountRepository.save(sender);
        accountRepository.save(receiver);

        return "Transfer successful";
    }

    @Override
    public void deleteAccount(String accountNumber) {
        Account account = getAccountByNumber(accountNumber);
        accountRepository.delete(account);
    }
}