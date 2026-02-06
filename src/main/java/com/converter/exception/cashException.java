package com.converter.exception;

public class cashException extends RuntimeException {
    private String message;
    //Metodo Constructor
    public cashException(String msg){
        this.message = msg;
    }
    //Personalizar Mensaje de Error
    @Override
    public String getMessage() {
        return this.message;
    }
}
