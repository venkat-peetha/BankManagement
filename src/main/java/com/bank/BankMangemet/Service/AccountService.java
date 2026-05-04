package com.bank.BankMangemet.Service;

import com.bank.BankMangemet.Model.Account;

import java.util.List;

public interface AccountService {
    Account createAccount(Account account);
    Account getAccountByNumber(String accountNumber);
    List<Account> getAllAccounts();
    Account deposit(String accountNumber, Double amount);
    Account withdraw(String accountNumber, Double amount);
    String transfer(String fromAccount, String toAccount, Double amount);
    void deleteAccount(String accountNumber);
}
