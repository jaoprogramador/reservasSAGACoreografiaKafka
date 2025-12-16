package com.jao.exception;

public class PagoServiceException extends RuntimeException{

    public PagoServiceException(String message) {
        super(message);
    }
}