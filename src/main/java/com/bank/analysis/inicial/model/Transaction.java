package com.bank.analysis.inicial.model;

import java.util.Objects;


public class Transaction {

    /** Identificador único de la transacción */
    private final long id;

    /** Monto de la transacción (nomenclatura poco clara: mnt en vez de monto) */
    private final double mnt;

    /**
     * Tipo de transacción como String.
     * Valores posibles: "DEPOSITO", "RETIRO", "TRANSFERENCIA", "PAGO"
     */
    private final TransactionType tipo;

    /**
     * Fecha de la transacción en formato "yyyy-MM-dd" (String en vez de LocalDate)
     */
    private final String fec;

    /** Descripción de la transacción (nomenclatura poco clara) */
    private final String desc;

    /**
     * Constructor con todos los campos.
     *
     * @param id   identificador de la transacción
     * @param mnt  monto de la transacción
     * @param tipo tipo de transacción como String
     * @param fec  fecha como String en formato "yyyy-MM-dd"
     * @param desc descripción
     */
    public Transaction(long id, double mnt, TransactionType tipo, String fec, String desc) {
        this.id = id;
        this.mnt = mnt;
        this.tipo = tipo;
        this.fec = fec;
        this.desc = desc;
    }

    public Long getId(){
        return this.id;
    }

    public Double getMonto(){
        return this.mnt;
    }

    public TransactionType getTipo(){
        return this.tipo;
    }

    public String getFecha(){
        return this.fec;
    }

    public String getDescripcion() {
        return this.desc;
    }

    @Override
    public String toString() {
        return "Transaction{id=" + id + ", mnt=" + mnt + ", tipo='" + tipo + "', fec='" + fec + "', desc='" + desc
                + "'}";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;
        if (o == null || getClass() != o.getClass())
            return false;
        Transaction that = (Transaction) o;
        return id == that.id;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}
