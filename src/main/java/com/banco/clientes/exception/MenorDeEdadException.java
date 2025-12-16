package com.banco.clientes.exception;

public class MenorDeEdadException extends RuntimeException {
    
    public MenorDeEdadException(String message) {
        super(message);
    }
    
    public MenorDeEdadException() {
        super("El cliente debe ser mayor de 18 años");
    }
}
