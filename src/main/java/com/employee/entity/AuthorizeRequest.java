package com.employee.entity;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AuthorizeRequest {

    private String cardNumber;
    private String amount;

    public String getCardNumber() {
        return cardNumber;
    }

    public void setCardNumber(String cardNumber) {
        this.cardNumber = cardNumber;
    }

    public String getAmount() {
        return amount;
    }

    public void setAmount(String amount) {
        this.amount = amount;
    }
}
