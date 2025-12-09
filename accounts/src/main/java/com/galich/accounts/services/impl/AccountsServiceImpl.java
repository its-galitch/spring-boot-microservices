package com.galich.accounts.services.impl;

import com.galich.accounts.constants.AccountsConstants;
import com.galich.accounts.dto.AccountDetailsDto;
import com.galich.accounts.dto.CustomerDto;
import com.galich.accounts.entity.Account;
import com.galich.accounts.entity.Customer;
import com.galich.accounts.exceptions.CustomerAlreadyExistsException;
import com.galich.accounts.exceptions.ResourceNotFoundException;
import com.galich.accounts.mappers.AccountsMapper;
import com.galich.accounts.mappers.CustomerMapper;
import com.galich.accounts.repository.AccountsRepository;
import com.galich.accounts.repository.CustomerRepository;
import com.galich.accounts.services.IAccountService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Optional;
import java.util.Random;


@Service
@AllArgsConstructor
public class AccountsServiceImpl  implements IAccountService {

    private AccountsRepository accountsRepository;
    private CustomerRepository customerRepository;

    @Override
    public void createAccount(CustomerDto customerDto) {
        Customer customer = CustomerMapper.mapToCustomer(customerDto, new Customer());
        Optional<Customer> optionalCustomer = customerRepository.findByMobileNumber(customerDto.getMobileNumber());
        if(optionalCustomer.isPresent()){
            throw new CustomerAlreadyExistsException("Customer with mobile number " + customerDto.getMobileNumber() + " already exists");
        }
        customer.setCreatedAt(LocalDateTime.now());
        customer.setCreatedBy("Anonymouse");
        Customer savedCustomer =  customerRepository.save(customer);
        accountsRepository.save(createNewAccount(savedCustomer));
    }

    /**
     * @param customer - Customer Object
     * @return the new account details
     */
    private Account createNewAccount(Customer customer) {
        Account newAccount = new Account();
        newAccount.setCustomerId(customer.getCustomerId());
        long randomAccNumber = 1000000000L + new Random().nextInt(900000000);

        newAccount.setAccountNumber(randomAccNumber);
        newAccount.setAccountType(AccountsConstants.SAVINGS);
        newAccount.setBranchAddress(AccountsConstants.ADDRESS);
        newAccount.setCreatedAt(LocalDateTime.now());
        newAccount.setCreatedBy("Anonymouse");
        return newAccount;
    }

    @Override
    public AccountDetailsDto fetchAccountDetails(String mobileNumber) {
        Customer customer = customerRepository.findByMobileNumber(mobileNumber).orElseThrow(
                () -> new ResourceNotFoundException("Customer", "mobileNumber", mobileNumber)
        );

        Account account = accountsRepository.findByCustomerId(customer.getCustomerId()).orElseThrow(
                () -> new ResourceNotFoundException("Account", "customerId",  customer.getCustomerId().toString())
        );
        AccountDetailsDto accountDetailsDto = AccountsMapper.mapToAccountDetailsDto(account, customer, new AccountDetailsDto());
        return accountDetailsDto;
    }
}
