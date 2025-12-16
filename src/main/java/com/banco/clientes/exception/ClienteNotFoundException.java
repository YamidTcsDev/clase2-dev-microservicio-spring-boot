package com.banco.clientes.exception;

public class ClienteNotFoundException extends RuntimeException {
    
    public ClienteNotFoundException(String message) {
        super(message);
    }
    
    public ClienteNotFoundException(Long id) {
        super("Cliente no encontrado con ID: " + id);
    }
}
