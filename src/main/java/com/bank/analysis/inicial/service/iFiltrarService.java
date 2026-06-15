package com.bank.analysis.inicial.service;

import java.util.List;

import com.bank.analysis.inicial.model.Transaction;
import com.bank.analysis.inicial.model.TransactionType;

public interface iFiltrarService {

    List<Transaction> filtrarPorTipo(List<Transaction> transacciones, TransactionType tipo);

    List<Transaction> filtrarPorRangoMonto(List<Transaction> transacciones, double min, double max);

    List<Transaction> filtrarPorFecha(List<Transaction> transacciones, String desde, String hasta);

    List<Transaction> filtrarCombinado(List<Transaction> transacciones,
            TransactionType tipo,
            Double montoMin,
            Double montoMax,
            String fechaDesde,
            String fechaHasta);
}
