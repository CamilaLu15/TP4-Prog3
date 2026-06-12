package com.bank.analysis.inicial;

import java.util.List;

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
        List<Transaction> depositos = procesador.buscarPorTipo("DEPOSITO");
        System.out.println("Total de DEPÓSITOS: " + depositos.size());
        List<Transaction> retiros = procesador.buscarPorTipo("RETIRO");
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
                "DEPOSITO", 1000.0, 20000.0, "2024-01-01", "2024-03-31");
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

        // ==========================================
        // EJECUCIÓN DEL REPORTE DE RENDIMIENTO (PARTE 1)
        // ==========================================
        System.out.println("==========================================");
        System.out.println("  INFORME DE RENDIMIENTO EMPÍRICO (PARTE 1)");
        System.out.println("==========================================\n");
        ejecutarInformeRendimiento();
    }

    /**
     * Ejecuta las mediciones de rendimiento exigidas en el TP4 para los 
     * algoritmos de búsqueda y ordenamiento utilizando System.nanoTime().
     */
    private static void ejecutarInformeRendimiento() {
        int[] tamanos = {100, 1000, 10000, 100000};

        System.out.println("+------------------+---------------------+---------------------+------------------+------------------+");
        System.out.println("| Tamaño entrada   | Búsqueda Lineal (ns)| Búsqueda Binaria(ns)| Bubble Sort (ns) | Built-in Sort(ns)|");
        System.out.println("+------------------+---------------------+---------------------+------------------+------------------+");

        for (int tamano : tamanos) {
            TransactionProcessor proc = new TransactionProcessor();
            // Limpiamos los 20 datos hardcodeados del constructor y generamos exactamente la cantidad pedida
            proc.getTransacciones().clear();
            proc.generarTransacciones(tamano);

            // Obtenemos un ID intermedio para simular un caso promedio de búsqueda
            long idABuscar = proc.getTransacciones().get(tamano / 2).id;

            // 0. WARM-UP (Calentamiento de la JVM) - No se miden estos tiempos
            proc.buscarPorId(idABuscar);
            List<Transaction> datosOrdenadosWarmup = proc.ordenarBuiltIn(true);
            proc.buscarPorIdBinario(datosOrdenadosWarmup, idABuscar);
            if (tamano <= 10000) { 
                // Evitamos el warm-up de BubbleSort en 100k porque tardaría demasiado solo en calentar
                proc.ordenarManual(true);
            }

            // 1. MEDICIÓN: Búsqueda Lineal (O(n))
            long inicio = System.nanoTime();
            proc.buscarPorId(idABuscar);
            long tiempoLineal = System.nanoTime() - inicio;

            // 2. MEDICIÓN: Búsqueda Binaria (O(log n))
            // NOTA: Requiere lista ordenada previamente (el ordenamiento no entra en la medición)
            List<Transaction> datosOrdenados = proc.ordenarBuiltIn(true);
            
            inicio = System.nanoTime();
            proc.buscarPorIdBinario(datosOrdenados, idABuscar);
            long tiempoBinaria = System.nanoTime() - inicio;

            // 3. MEDICIÓN: Bubble Sort (O(n^2))
            inicio = System.nanoTime();
            proc.ordenarManual(true);
            long tiempoBubble = System.nanoTime() - inicio;

            // 4. MEDICIÓN: Built-in Sort / TimSort (O(n log n))
            inicio = System.nanoTime();
            proc.ordenarBuiltIn(true);
            long tiempoBuiltIn = System.nanoTime() - inicio;

            // Imprimir fila con formato tabular ajustado
            System.out.printf("| %-16d | %,19d | %,19d | %,16d | %,16d |%n",
                    tamano, tiempoLineal, tiempoBinaria, tiempoBubble, tiempoBuiltIn);
        }
        
        System.out.println("+------------------+---------------------+---------------------+------------------+------------------+");
        System.out.println("\nNota: Para N=100.000, el Bubble Sort (O(n²)) puede demorar varios segundos debido a la complejidad cuadrática.");
    }
}