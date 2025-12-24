package com.galich.accounts.dto;


import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.Data;

@Data
public class AccountDto {

    @NotNull(message = "Account number cannot be null")
    @Digits(integer = 10, fraction = 0, message = "Account number can be only 10 digits")
    private Long accountNumber;

    @NotEmpty(message = "Account type can not be a null or empty")
    private String accountType;

    @NotEmpty(message = "Branch address can not  be a null or empty")
    private String branchAddress;
}
