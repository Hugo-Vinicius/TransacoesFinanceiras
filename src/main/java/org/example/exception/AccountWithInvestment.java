package org.example.exception;

public class AccountWithInvestment extends RuntimeException {
    public AccountWithInvestment(String message) {
        super(message);
    }
}
