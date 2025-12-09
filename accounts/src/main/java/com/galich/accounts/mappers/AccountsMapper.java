package com.galich.accounts.mappers;

import com.galich.accounts.dto.AccountDetailsDto;
import com.galich.accounts.dto.AccountDto;
import com.galich.accounts.dto.CustomerDto;
import com.galich.accounts.entity.Account;
import com.galich.accounts.entity.Customer;
import org.springframework.stereotype.Service;


@Service
public class AccountsMapper {
    public static AccountDto mapToAccountDto(Account account, AccountDto accountDto) {
        accountDto.setAccountNumber(account.getAccountNumber());
        accountDto.setAccountType(account.getAccountType());
        accountDto.setBranchAddress(account.getBranchAddress());
        return accountDto;
    }

    public static Account mapToAccount(AccountDto accountDto, Account account) {
        account.setAccountNumber(accountDto.getAccountNumber());
        account.setAccountType(accountDto.getAccountType());
        account.setBranchAddress(accountDto.getBranchAddress());
        return account;
    }

    public static AccountDetailsDto mapToAccountDetailsDto(Account account, Customer customer, AccountDetailsDto accountDetailsDto) {
        accountDetailsDto.setCustomer(CustomerMapper.mapToCustomerDto(customer, new CustomerDto()));
        accountDetailsDto.setAccountNumber(account.getAccountNumber());
        accountDetailsDto.setAccountType(account.getAccountType());
        accountDetailsDto.setBranchAddress(account.getBranchAddress());
        return  accountDetailsDto;
    }
}
