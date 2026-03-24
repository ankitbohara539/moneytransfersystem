package com.transaction.moneytransfersystem.exception;

public class PaymentInvalidException extends RuntimeException {
    public PaymentInvalidException(String message) {
        super(message);
    }
}
