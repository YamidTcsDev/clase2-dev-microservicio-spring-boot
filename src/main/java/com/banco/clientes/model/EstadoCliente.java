package com.banco.clientes.model;

public enum EstadoCliente {
    ACTIVO("Cliente activo en el sistema"),
    INACTIVO("Cliente inactivo"),
    BLOQUEADO("Cliente bloqueado por seguridad");

    private final String descripcion;

    EstadoCliente(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getDescripcion() {
        return descripcion;
    }
}
