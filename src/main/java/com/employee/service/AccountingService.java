package com.employee.service;

import com.employee.entity.AuthorizeRequest;
import com.employee.entity.AuthorizeResponse;
import com.employee.entity.CreditCardAccount;
import com.employee.entity.TransactionLog;
import com.employee.repository.CreditCardAccountRepository;
import com.employee.repository.TransactionLogRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.Instant;

@Service
public class AccountingService {

    private final CreditCardAccountRepository accountRepository;
    private final TransactionLogRepository transactionRepository;

    public AccountingService(CreditCardAccountRepository accountRepository,
                             TransactionLogRepository transactionRepository) {
        this.accountRepository = accountRepository;
        this.transactionRepository = transactionRepository;
    }

    @Transactional
    public ResponseEntity<?> authorizePayment(AuthorizeRequest authorizeRequest) {
        String cardNumber = authorizeRequest.getCardNumber();
        BigDecimal amount = new BigDecimal(authorizeRequest.getAmount());

        CreditCardAccount account = accountRepository.findByCardNumber(cardNumber)
                .orElseThrow(() -> new RuntimeException("Card not found!"));

        if (!"ACTIVE".equals(account.getStatus())) {
            logTransaction(cardNumber, amount, "AUTH", "FAILED", "Card is not active");
            throw new RuntimeException("Card is blocked or inactive!");
        }

        if (account.getAvailableBalance().compareTo(amount) < 0) {
            logTransaction(cardNumber, amount, "AUTH", "FAILED", "Insufficient funds");
            throw new RuntimeException("Insufficient balance!");
        }

        // Deduct balance
        account.setAvailableBalance(account.getAvailableBalance().subtract(amount));
        accountRepository.save(account);

        // Log success
        logTransaction(cardNumber, amount, "AUTH", "SUCCESS", null);

        System.out.println("✅ Authorization successful for card: " + cardNumber);
        AuthorizeResponse authorizeResponse =  new AuthorizeResponse(
                "Transaction Successful.!✅",
                "success",
                Instant.EPOCH);

        return ResponseEntity.ok(authorizeResponse);
    }

    private void logTransaction(String cardNumber, BigDecimal amount, String transactionType, String status, String reason) {
        TransactionLog log = new TransactionLog();
        log.setCardNumber(cardNumber);
        log.setAmount(amount);
        log.setTransactionType(transactionType);
        log.setStatus(status);
        log.setFailureReason(reason);
        transactionRepository.save(log);
    }
}
