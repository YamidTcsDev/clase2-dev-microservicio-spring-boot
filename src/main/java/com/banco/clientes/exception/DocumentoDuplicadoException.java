package com.banco.clientes.exception;

public class DocumentoDuplicadoException extends RuntimeException {
    
    public DocumentoDuplicadoException(String message) {
        super(message);
    }
    
    public DocumentoDuplicadoException(String tipoDocumento, String numeroDocumento) {
        super("Ya existe un cliente con " + tipoDocumento + " número: " + numeroDocumento);
    }
}
