package org.example.exception;

public class NoFundsEnough extends RuntimeException {
    public NoFundsEnough(String message) {
        super(message);
    }
}
