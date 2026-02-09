package com.example.myproject.service;

import com.example.myproject.dao.AccountRepository;
import com.example.myproject.entity.AccountEntity;
import com.example.myproject.exception.TransferException;
import com.example.myproject.model.Account;
import com.example.myproject.model.TransferDetails;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
public class AccountService {

    @Autowired
    private AccountRepository accountRepository;

    public Account openCheckingAccount(Account account) {
        AccountEntity accountEntity = new AccountEntity();
        accountEntity.setHolderName(account.getHolderName());
        accountEntity.setBalance(account.getAmount());
        accountEntity.setComments(account.getComments());
        AccountEntity saved = accountRepository.save(accountEntity);
        Account acc = new Account();
        acc.setId(saved.getId());
        acc.setHolderName(saved.getHolderName());
        acc.setAmount(saved.getBalance());
        return acc;
    }

    @Transactional
    public void transfer(TransferDetails transferDetails) throws TransferException {
        // 1. from account is valid
        // 2. to account is valid
        // 3. from account is having enough money to transfer the amount requested
        // 4. update from account amount
        // 5. update to account amount

        Optional<AccountEntity> fromAccount = accountRepository.findById(transferDetails.getFrom());
        if(fromAccount.isEmpty()) {
            throw new TransferException("From account is not valid");
        }
        Optional<AccountEntity> toAccount = accountRepository.findById(transferDetails.getTo());
        if(toAccount.isEmpty()) {
            throw new TransferException("To account is not valid");
        }
        if(fromAccount.get().getBalance() < transferDetails.getAmount()) {
            throw new TransferException(String.format("From account %d is not having enough money.",
                    transferDetails.getFrom()));
        }
        long fromAccountFinalBalance = fromAccount.get().getBalance() - transferDetails.getAmount();
        fromAccount.get().setBalance(fromAccountFinalBalance);

        long toAccountFinalBalance = toAccount.get().getBalance() + transferDetails.getAmount();
        toAccount.get().setBalance(toAccountFinalBalance);

        accountRepository.save(fromAccount.get());
        accountRepository.save(toAccount.get());
    }

}
