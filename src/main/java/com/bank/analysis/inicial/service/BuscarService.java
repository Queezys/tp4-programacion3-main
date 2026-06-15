package com.bank.analysis.inicial.service;

import java.util.List;

import com.bank.analysis.inicial.model.Transaction;

public class BuscarService implements iBuscarService {

    @Override
    public Transaction buscarPorId(List<Transaction> transacciones, long id) {
        for (Transaction t : transacciones) {
            if (t.getId() == id) {
                return t;
            }
        }
        return null;
    }

    @Override
    public Transaction busquedaPorIdBinario(List<Transaction> transacciones, long id) {
        int inicio = 0;
        int fin = transacciones.size() - 1;

        while (inicio <= fin) {
            int medio = inicio + (fin - inicio) / 2;
            Transaction actual = transacciones.get(medio);

            if (actual.getId() == id) {
                return actual;
            }

            if (actual.getId() < id) {
                inicio = medio + 1;
            } else {
                fin = medio - 1;
            }
        }

        return null;
    }
}
