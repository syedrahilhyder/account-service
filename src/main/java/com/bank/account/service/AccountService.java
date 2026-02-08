package com.bank.account.service;

import com.bank.account.dto.AccountDTO;
import com.bank.account.model.Account;
import com.bank.account.repository.AccountRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class AccountService {
    
    @Autowired
    private AccountRepository accountRepository;
    
    public List<AccountDTO> getAccountsByUserId(String userId) {
        List<Account> accounts = accountRepository.findByUserIdAndActive(userId, true);
        
        return accounts.stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }
    
    private AccountDTO convertToDTO(Account account) {
        return new AccountDTO(
                account.getId(),
                account.getAccountNumber(),
                account.getAccountType(),
                account.getBalance(),
                account.getCurrency(),
                account.isActive(),
                account.getCreatedAt()
        );
    }
}
