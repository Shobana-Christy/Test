package com.example.myproject.controller;

import com.example.myproject.exception.TransferException;
import com.example.myproject.model.Account;
import com.example.myproject.model.TransferDetails;
import com.example.myproject.service.AccountService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AccountController {

    @Autowired
    private AccountService accountService;

    @PostMapping
    public Account createAccount(@RequestBody Account account) {
        return accountService.openCheckingAccount(account);
    }

    @PostMapping("/transfer")
    public String transfer(@RequestBody TransferDetails transferDetails) {
        // 1. validate the inputs
        // 2. call service to transfer
        // 3. send response
        // 4. handle errors
        try {
            validate(transferDetails);
            accountService.transfer(transferDetails);
        } catch (TransferException exception) {
            return exception.getMessage();
        } catch (Exception exception) {
            return "Something gone wrong";
        }
        return String.format("Successfully transferred amount %d, from %d, to %d.",
                transferDetails.getFrom(),
                transferDetails.getTo(),
                transferDetails.getAmount());
    }

    private void validate(TransferDetails transferDetails) throws TransferException {
        if(transferDetails.getTo() == null ||
                transferDetails.getFrom() == null ||
                transferDetails.getAmount() == null) {
            throw new TransferException("From, to accounts and amount to transfer is missing.");
        }
    }
    
}
