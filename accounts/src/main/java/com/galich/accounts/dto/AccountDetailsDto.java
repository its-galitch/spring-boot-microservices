package com.galich.accounts.dto;


import lombok.Data;

@Data
public class AccountDetailsDto extends AccountDto {
    CustomerDto customer;
}
