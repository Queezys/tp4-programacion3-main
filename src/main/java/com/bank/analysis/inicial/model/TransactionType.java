package com.bank.analysis.inicial.model;

public enum TransactionType {
    DEPOSITO("Deposito"),
    RETIRO("Retiro"),
    TRANSFERENCIA("Transferencia"),
    PAGO("Pago");

    private final String descripcion;

    TransactionType(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getDescripcion() {
        return descripcion;
    }
}
