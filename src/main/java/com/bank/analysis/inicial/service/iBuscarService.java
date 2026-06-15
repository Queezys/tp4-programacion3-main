package com.bank.analysis.inicial.service;

import java.util.List;

import com.bank.analysis.inicial.model.Transaction;

public interface iBuscarService {

    Transaction buscarPorId(List<Transaction> transacciones, long id);

    Transaction busquedaPorIdBinario(List<Transaction> transacciones, long id);
}
