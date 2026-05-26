package net.javaG.banking_app.service.impl;

// implementation class

import net.javaG.banking_app.dto.AccountDto;
import net.javaG.banking_app.entity.Account;
import net.javaG.banking_app.mapper.AccountMapper;
import net.javaG.banking_app.repository.AccountRepo;
import net.javaG.banking_app.service.AccountService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;



@Service
public class AccountServiceImpl implements AccountService {

    private AccountRepo accountRepo;


    public AccountServiceImpl(AccountRepo accountRepo) {
        this.accountRepo = accountRepo;
    }

    // conversion logic
    @Override
    // will save account to databse
    public AccountDto createAccount(AccountDto accountDto) {
        Account account = AccountMapper.mapToAccount(accountDto);
        Account savedAccount = accountRepo.save(account);
        return AccountMapper.mapToAccountDto(savedAccount);
    }

    @Override
    public AccountDto getAccountById(Long id) {
        // throwing an exception
        Account account = accountRepo
                .findById(id)
                .orElseThrow(() -> new RuntimeException("Account does not exists"));
        return AccountMapper.mapToAccountDto(account);
    }
    // deposit method
    @Override
    public AccountDto deposit(Long id, double amount) {
        // accountRepo.findById(id) -> go look in database for this account, else throw exception
        Account account = accountRepo
                .findById(id)
                .orElseThrow(() -> new RuntimeException("Account does not exists"));
        // getting the current balance and adding the amount to the total balance
        double total = account.getBalance() + amount;
        account.setBalance(total);
        // saving object to our database
        Account savedAccount = accountRepo.save(account);
        return AccountMapper.mapToAccountDto(savedAccount);
    }

    @Override
    public AccountDto withdraw(Long id, double amount) {
        Account account = accountRepo
                .findById(id)
                .orElseThrow(() -> new RuntimeException("Account does not exists"));
        if(account.getBalance() < amount) {
            throw new RuntimeException("Insufficient amount");
        }

        double total = account.getBalance() - amount;
        account.setBalance(total);
        Account savedAccount = accountRepo.save(account);

        return AccountMapper.mapToAccountDto(savedAccount);
    }

    @Override
    public List<AccountDto> getAllAcounts() {
        List<Account> accounts = accountRepo.findAll();
       return accounts.stream().map(account -> AccountMapper.mapToAccountDto(account)).collect(Collectors.toList());
    }

    @Override
    public void deleteAccount(Long id) {
        Account account = accountRepo
                .findById(id)
                .orElseThrow(() -> new RuntimeException("Account does not exists"));
        accountRepo.deleteById(id);
    }
}
