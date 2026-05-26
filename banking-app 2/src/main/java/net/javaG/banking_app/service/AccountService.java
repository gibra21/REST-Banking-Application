package net.javaG.banking_app.service;

// service relies on the controller


// need to import the entity to the service


// these methods must exist, like createAccount, deposit and withdraw

// doesnt do the work but basically says someone has to
import net.javaG.banking_app.dto.AccountDto;

import java.util.List;

public interface AccountService {

    AccountDto createAccount(AccountDto accountDto);


    // defining getting account by id method
    AccountDto getAccountById(Long id);

    AccountDto deposit(Long id, double amount);

    AccountDto withdraw(Long id, double amount);

    List<AccountDto> getAllAcounts();

    void deleteAccount(Long id);
}
