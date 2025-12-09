package com.galich.accounts.controller;


import com.galich.accounts.constants.AccountsConstants;
import com.galich.accounts.dto.AccountDetailsDto;
import com.galich.accounts.dto.CustomerDto;
import com.galich.accounts.dto.ResponseDto;
import com.galich.accounts.services.IAccountService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(path = "/api", produces = {MediaType.APPLICATION_JSON_VALUE})
@AllArgsConstructor
public class AccountsController {

    private IAccountService accountService;

    @PostMapping("/create")
    public ResponseEntity<ResponseDto> createAccount(@RequestBody CustomerDto customerDto) {
        accountService.createAccount(customerDto);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(new ResponseDto(AccountsConstants.STATUS_201, AccountsConstants.MESSAGE_201));
    }

    @GetMapping("/fetch")
    public ResponseEntity<AccountDetailsDto> fetchAccountDetails(@RequestParam String mobileNumber) {
        AccountDetailsDto accountDetailsDto = accountService.fetchAccountDetails(mobileNumber);
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(accountDetailsDto);
    }
}
