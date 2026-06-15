package com.bank.analysis.inicial;

import java.util.Comparator;
import java.util.List;

import com.bank.analysis.inicial.model.Transaction;
import com.bank.analysis.inicial.model.TransactionType;

/**
 * Clase principal del paquete "inicial".
 * <p>
 * <b>⚠ CÓDIGO PROCEDURAL - VIOLACIONES INTENCIONALES:</b>
 * <ul>
 * <li>Usa {@code new} directamente para crear dependencias (sin DI)</li>
 * <li>Toda la lógica está en el {@code main} (sin separación de
 * responsabilidades)</li>
 * <li>Usa {@code System.out.println} directamente (sin logging)</li>
 * <li>Sin manejo de excepciones</li>
 * </ul>
 * <p>
 * Este código representa el "antes" de la refactorización: sin Spring,
 * sin inyección de dependencias, sin separación de capas.
 */
public class Main {

    public static void main(String[] args) {
        System.out.println("==========================================");
        System.out.println("  SISTEMA DE ANÁLISIS DE TRANSACCIONES");
        System.out.println("  VERSIÓN INICIAL (CÓDIGO SUCIO)");
        System.out.println("==========================================\n");

        // Crear el procesador y generar datos
        TransactionProcessor procesador = new TransactionProcessor();
        procesador.generarTransacciones(100);

        System.out.println("Total de transacciones en memoria: " + procesador.getTransacciones().size());
        System.out.println();

        // --- Búsqueda por ID ---
        System.out.println("=== BÚSQUEDA POR ID ===");
        Transaction encontrada = procesador.buscarPorId(1005);
        System.out.println("Resultado buscarPorId(1005): " + encontrada);

        Transaction noEncontrada = procesador.buscarPorId(9999);
        System.out.println("Resultado buscarPorId(9999): " + noEncontrada + " (esperado: null)");
        System.out.println();

        // --- Búsqueda por monto ---
        System.out.println("=== BÚSQUEDA POR MONTO ===");
        List<Transaction> porMonto = procesador.buscarPorMonto(1000.0, 5000.0);
        System.out.println("Transacciones entre $1,000 y $5,000: "
                + (porMonto != null ? porMonto.size() : 0));
        System.out.println();

        // --- Búsqueda por tipo ---
        System.out.println("=== BÚSQUEDA POR TIPO ===");
        List<Transaction> depositos = procesador.buscarPorTipo(TransactionType.DEPOSITO);
        System.out.println("Total de DEPÓSITOS: " + depositos.size());
        List<Transaction> retiros = procesador.buscarPorTipo(TransactionType.RETIRO);
        System.out.println("Total de RETIROS: " + retiros.size());
        System.out.println();

        // --- Ordenamiento ---
        System.out.println("=== ORDENAMIENTO BUILT-IN POR MONTO ===");
        List<Transaction> ordenadas = procesador.ordenarBuiltIn(false); // descendente
        if (ordenadas != null && !ordenadas.isEmpty()) {
            System.out.println("Mayor monto: " + ordenadas.get(0));
            System.out.println("Menor monto: " + ordenadas.get(ordenadas.size() - 1));
        } else {
            System.out.println("Método no implementado aún.");
        }
        System.out.println();

        // --- Filtro avanzado ---
        System.out.println("=== FILTRO AVANZADO ===");
        List<Transaction> filtradas = procesador.filtrarAvanzado(
                TransactionType.DEPOSITO, 1000.0, 20000.0, "2024-01-01", "2024-03-31");
        System.out.println("DEPÓSITOS entre $1,000 y $20,000 en Q1 2024: " + filtradas.size());
        System.out.println();

        // --- Balance ---
        System.out.println("=== BALANCE TOTAL ===");
        double balance = procesador.calcularBalance();
        System.out.printf("Balance total: $%,.2f%n", balance);
        System.out.println();

        // --- Conteo por tipo ---
        procesador.contarPorTipo();
        System.out.println();

        generarReporteRendimiento();
    }

    private static void generarReporteRendimiento() {
        int[] tamanios = { 100, 1000, 10000, 100000 };

        System.out.println("=== REPORTE COMPARATIVO DE RENDIMIENTO ===");
        System.out.println();
        System.out.println("+------------------+---------------------+---------------------+------------------+------------------+");
        System.out.println("| Tamaño entrada   | Búsqueda Lineal (ns)| Búsqueda Binaria(ns)| Bubble Sort (ns) | Built-in Sort(ns)|");
        System.out.println("+------------------+---------------------+---------------------+------------------+------------------+");

        for (int tamanio : tamanios) {
            long tiempoLineal = medirBusquedaLineal(tamanio);
            long tiempoBinaria = medirBusquedaBinaria(tamanio);
            String tiempoBubble = tamanio == 100000 ? "N/A" : formatearNs(medirBubbleSort(tamanio));
            long tiempoBuiltIn = medirBuiltInSort(tamanio);

            System.out.printf("| %-16s | %19s | %19s | %16s | %16s |%n",
                    formatearTamanio(tamanio),
                    formatearNs(tiempoLineal),
                    formatearNs(tiempoBinaria),
                    tiempoBubble,
                    formatearNs(tiempoBuiltIn));
        }

        System.out.println("+------------------+---------------------+---------------------+------------------+------------------+");
        System.out.println();
        System.out.println("Nota: Bubble Sort para 100.000 elementos se omite porque su complejidad O(n²) puede tardar demasiado.");
    }

    private static long medirBusquedaLineal(int tamanio) {
        TransactionProcessor procesador = crearProcesador(tamanio);
        long idBuscado = procesador.getTransacciones().get(procesador.getTransacciones().size() - 1).getId();

        procesador.buscarPorId(idBuscado);

        long inicio = System.nanoTime();
        procesador.buscarPorId(idBuscado);
        long fin = System.nanoTime();

        return fin - inicio;
    }

    private static long medirBusquedaBinaria(int tamanio) {
        TransactionProcessor procesador = crearProcesador(tamanio);
        procesador.getTransacciones().sort(Comparator.comparingLong(Transaction::getId));
        long idBuscado = procesador.getTransacciones().get(procesador.getTransacciones().size() - 1).getId();

        procesador.busquedaPorIdBinario(idBuscado);

        long inicio = System.nanoTime();
        procesador.busquedaPorIdBinario(idBuscado);
        long fin = System.nanoTime();

        return fin - inicio;
    }

    private static long medirBubbleSort(int tamanio) {
        TransactionProcessor warmup = crearProcesador(tamanio);
        warmup.ordenarManual(true, false);

        TransactionProcessor procesador = crearProcesador(tamanio);
        long inicio = System.nanoTime();
        procesador.ordenarManual(true, false);
        long fin = System.nanoTime();

        return fin - inicio;
    }

    private static long medirBuiltInSort(int tamanio) {
        TransactionProcessor warmup = crearProcesador(tamanio);
        warmup.ordenarBuiltIn(true);

        TransactionProcessor procesador = crearProcesador(tamanio);
        long inicio = System.nanoTime();
        procesador.ordenarBuiltIn(true);
        long fin = System.nanoTime();

        return fin - inicio;
    }

    private static TransactionProcessor crearProcesador(int tamanio) {
        TransactionProcessor procesador = new TransactionProcessor();
        int cantidadInicial = procesador.getTransacciones().size();
        int cantidadAGenerar = Math.max(0, tamanio - cantidadInicial);
        procesador.generarTransacciones(cantidadAGenerar);
        return procesador;
    }

    private static String formatearNs(long nanos) {
        return String.format("%,d", nanos);
    }

    private static String formatearTamanio(int tamanio) {
        return String.format("%,d", tamanio).replace(",", ".");
    }
}
