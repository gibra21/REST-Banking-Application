package net.javaG.banking_app.dto;

// DTO - Data Transfer Object -> means, object used for sending data around

// why use DTO? because we dont want users touching the real database object directly
// Entity = real databse object
// DTO = safe version sent to all users

import lombok.Data;
import lombok.AllArgsConstructor;

@Data
@AllArgsConstructor
public class AccountDto {
    private Long id;
    private String accountHolderName;
    private double balance;


}