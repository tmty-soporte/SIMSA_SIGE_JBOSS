package com.tecmty;

public class SCAException extends Exception {
    public SCAException() {
    }

    public SCAException(String message) {
        super(message);
    }

    public SCAException(String message, Throwable cause) {
        super(message, cause);
    }

    public SCAException(Throwable cause) {
        super(cause);
    }

}
