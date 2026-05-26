package net.javaG.banking_app.mapper;

// Translator file

// Controller works with DTO
// Database works with Entity

import net.javaG.banking_app.entity.Account;
import net.javaG.banking_app.dto.AccountDto;

public class AccountMapper {

    public static Account mapToAccount(AccountDto accountDto) {
        Account account = new Account(
                accountDto.getId(),
                accountDto.getAccountHolderName(),
                accountDto.getBalance()

        );

        return account;

    }

    public static AccountDto mapToAccountDto(Account account){
        AccountDto accountDto = new AccountDto(
                account.getId(),
                account.getAccountHolderName(),
                account.getBalance()
        );
        return accountDto;
    }

}
