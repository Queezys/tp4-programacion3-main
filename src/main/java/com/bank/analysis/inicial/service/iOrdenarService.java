package com.bank.analysis.inicial.service;

import java.util.List;

import com.bank.analysis.inicial.model.Transaction;

public interface iOrdenarService {

    List<Transaction> ordenarManual(List<Transaction> transacciones, boolean ascendente);

    List<Transaction> ordenarBuiltIn(List<Transaction> transacciones, boolean ascendente);
}
