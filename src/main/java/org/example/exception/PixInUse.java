package org.example.exception;

public class PixInUse extends RuntimeException {
    public PixInUse(String message) {
        super(message);
    }
}
