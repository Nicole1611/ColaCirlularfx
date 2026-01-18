package com.mycompany.colacircularfx.model;

public class Nodo {

    public Cliente cliente;
    public Nodo clienteSiguiente;

    public Nodo(Cliente cliente) {
        this.cliente = cliente;
        this.clienteSiguiente = null;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public Nodo getClienteSiguiente() {
        return clienteSiguiente;
    }

    public void setClienteSiguiente(Nodo clienteSiguiente) {
        this.clienteSiguiente = clienteSiguiente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }
}