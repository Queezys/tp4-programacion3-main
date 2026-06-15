package com.bank.analysis.inicial.service;

import java.util.List;
import java.util.Objects;
import java.util.function.Predicate;
import java.util.stream.Collectors;

import com.bank.analysis.inicial.model.Transaction;
import com.bank.analysis.inicial.model.TransactionType;

public class FiltrarService implements iFiltrarService {

    @Override
    public List<Transaction> filtrarPorTipo(List<Transaction> transacciones, TransactionType tipo) {
        Objects.requireNonNull(transacciones, "La lista no puede ser null");
        Objects.requireNonNull(tipo, "El tipo no puede ser null");

        return transacciones.stream()
                .filter(t -> tipo == t.getTipo())
                .collect(Collectors.toList());
    }

    @Override
    public List<Transaction> filtrarPorRangoMonto(List<Transaction> transacciones, double min, double max) {
        Objects.requireNonNull(transacciones, "La lista no puede ser null");
        if (min > max) {
            throw new IllegalArgumentException("El monto minimo no puede ser mayor que el maximo");
        }

        return transacciones.stream()
                .filter(t -> t.getMonto() >= min && t.getMonto() <= max)
                .collect(Collectors.toList());
    }

    @Override
    public List<Transaction> filtrarPorFecha(List<Transaction> transacciones, String desde, String hasta) {
        Objects.requireNonNull(transacciones, "La lista no puede ser null");
        Objects.requireNonNull(desde, "La fecha desde no puede ser null");
        Objects.requireNonNull(hasta, "La fecha hasta no puede ser null");
        if (desde.compareTo(hasta) > 0) {
            throw new IllegalArgumentException("La fecha desde no puede ser posterior a hasta");
        }

        return transacciones.stream()
                .filter(t -> t.getFecha().compareTo(desde) >= 0 && t.getFecha().compareTo(hasta) <= 0)
                .collect(Collectors.toList());
    }

    @Override
    public List<Transaction> filtrarCombinado(List<Transaction> transacciones,
            TransactionType tipo,
            Double montoMin,
            Double montoMax,
            String fechaDesde,
            String fechaHasta) {
        Objects.requireNonNull(transacciones, "La lista no puede ser null");

        Predicate<Transaction> predicado = t -> true;

        if (tipo != null) {
            predicado = predicado.and(t -> tipo == t.getTipo());
        }
        if (montoMin != null) {
            predicado = predicado.and(t -> t.getMonto() >= montoMin);
        }
        if (montoMax != null) {
            predicado = predicado.and(t -> t.getMonto() <= montoMax);
        }
        if (fechaDesde != null && !fechaDesde.isEmpty()) {
            predicado = predicado.and(t -> t.getFecha().compareTo(fechaDesde) >= 0);
        }
        if (fechaHasta != null && !fechaHasta.isEmpty()) {
            predicado = predicado.and(t -> t.getFecha().compareTo(fechaHasta) <= 0);
        }

        return transacciones.stream()
                .filter(predicado)
                .collect(Collectors.toList());
    }
}
