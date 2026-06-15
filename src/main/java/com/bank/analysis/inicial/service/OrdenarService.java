package com.bank.analysis.inicial.service;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

import com.bank.analysis.inicial.model.Transaction;

public class OrdenarService implements iOrdenarService {

    @Override
    public List<Transaction> ordenarManual(List<Transaction> transacciones, boolean ascendente) {
        List<Transaction> copia = new ArrayList<>(transacciones);
        int comparaciones = 0;
        int intercambios = 0;

        for (int i = 0; i < copia.size() - 1; i++) {
            for (int j = 0; j < copia.size() - i - 1; j++) {
                comparaciones++;

                boolean intercambiar = false;

                if (ascendente && copia.get(j).getMonto() > copia.get(j + 1).getMonto()) {
                    intercambiar = true;
                }

                if (!ascendente && copia.get(j).getMonto() < copia.get(j + 1).getMonto()) {
                    intercambiar = true;
                }

                if (intercambiar) {
                    Transaction temp = copia.get(j);
                    copia.set(j, copia.get(j + 1));
                    copia.set(j + 1, temp);
                    intercambios++;
                }
            }
        }

        System.out.println("Comparaciones: " + comparaciones);
        System.out.println("Intercambios: " + intercambios);

        return copia;
    }

    @Override
    public List<Transaction> ordenarBuiltIn(List<Transaction> transacciones, boolean ascendente) {
        List<Transaction> copia = new ArrayList<>(transacciones);
        Comparator<Transaction> comparador = Comparator.comparingDouble(Transaction::getMonto);

        if (!ascendente) {
            comparador = comparador.reversed();
        }

        copia.sort(comparador);
        return copia;
    }
}
