package com.galich.accounts.services;

import com.galich.accounts.dto.AccountDetailsDto;
import com.galich.accounts.dto.CustomerDto;

public interface IAccountService {

    void createAccount(CustomerDto customerDto);

    AccountDetailsDto fetchAccountDetails(String mobileNumber);

    void updateAccount(AccountDetailsDto accountDetailsDto);

    boolean deleteAccount(String mobileNumber);
}
