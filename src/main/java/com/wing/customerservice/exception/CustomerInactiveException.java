package com.wing.customerservice.exception;

public class CustomerInactiveException extends RuntimeException{
    CustomerInactiveException(String message) {
        super(message);
    }
}
