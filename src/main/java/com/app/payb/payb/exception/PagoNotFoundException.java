package com.app.payb.payb.exception;

public class PagoNotFoundException extends RuntimeException {
    public PagoNotFoundException(String message){
        super(message);
    }
}
