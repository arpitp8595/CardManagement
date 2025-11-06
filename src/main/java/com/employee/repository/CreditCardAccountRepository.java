package com.employee.repository;

import com.employee.entity.CreditCardAccount;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface CreditCardAccountRepository extends JpaRepository<CreditCardAccount, Long> {
    Optional<CreditCardAccount> findByCardNumber(String cardNumber);
}
