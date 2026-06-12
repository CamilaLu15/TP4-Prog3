package com.bank.analysis.inicial;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Random;

/**
 * <b>⚠ GOD CLASS - CÓDIGO SUCIO INTENCIONAL:</b>
 * Esta clase concentra demasiadas responsabilidades: generación de datos,
 * almacenamiento, búsqueda, ordenamiento, filtrado e impresión.
 * <p>
 * Violaciones de SOLID y buenas prácticas presentes:
 * <ul>
 * <li><b>Single Responsibility:</b> La clase hace búsqueda, ordenamiento y
 * filtrado</li>
 * <li><b>Open/Closed:</b> Los métodos {@code buscarPorTipo} y
 * {@code filtrarAvanzado} usan cadenas de if-else que requieren modificar la
 * clase para agregar nuevos tipos</li>
 * <li><b>Alto acoplamiento:</b> Todo el código depende de la implementación
 * concreta</li>
 * <li><b>Baja cohesión:</b> Métodos que no están relacionados conviven en la
 * misma clase</li>
 * </ul>
 */
public class TransactionProcessor {

    /** Lista interna de transacciones (almacenamiento + lógica todo junto) */
    private List<Transaction> transacciones;

    /** Generador de números aleatorios */
    private Random random;

    /** Tipos de transacción hardcodeados como Strings (debería ser un enum) */
    private static final String[] TIPOS = { "DEPOSITO", "RETIRO", "TRANSFERENCIA", "PAGO" };

    /** Descripciones de ejemplo */
    private static final String[] DESCS = {
            "Pago de servicios", "Transferencia recibida", "Depósito en cajero",
            "Retiro en sucursal", "Compra con tarjeta", "Pago de nómina",
            "Transferencia enviada", "Depósito en ventanilla", "Retiro en cajero",
            "Pago de factura", "Compra en línea", "Pago recurrente",
            "Depósito de cheque", "Transferencia entre cuentas", "Pago de préstamo",
            "Retiro sin tarjeta", "Depósito móvil", "Pago de impuestos",
            "Transferencia internacional", "Abono de intereses"
    };

    /**
     * Constructor: genera 20 transacciones hardcodeadas para que los tests
     * tengan datos predecibles. También genera aleatorias.
     */
    public TransactionProcessor() {
        this.transacciones = new ArrayList<>();
        this.random = new Random(42); // Semilla fija para reproducibilidad

        // Datos predecibles para tests
        transacciones.add(new Transaction(1001, 1500.00, "DEPOSITO", "2024-01-15", "Depósito en cajero"));
        transacciones.add(new Transaction(1002, 500.00, "RETIRO", "2024-01-16", "Retiro en sucursal"));
        transacciones.add(new Transaction(1003, 2500.00, "TRANSFERENCIA", "2024-01-17", "Transferencia recibida"));
        transacciones.add(new Transaction(1004, 350.00, "PAGO", "2024-01-18", "Pago de servicios"));
        transacciones.add(new Transaction(1005, 10000.00, "DEPOSITO", "2024-01-19", "Depósito en ventanilla"));
        transacciones.add(new Transaction(1006, 200.00, "RETIRO", "2024-01-20", "Retiro en cajero"));
        transacciones.add(new Transaction(1007, 5000.00, "TRANSFERENCIA", "2024-01-21", "Transferencia enviada"));
        transacciones.add(new Transaction(1008, 750.00, "PAGO", "2024-01-22", "Pago de factura"));
        transacciones.add(new Transaction(1009, 3200.00, "DEPOSITO", "2024-01-23", "Depósito móvil"));
        transacciones.add(new Transaction(1010, 1800.00, "RETIRO", "2024-01-24", "Retiro sin tarjeta"));
        transacciones.add(new Transaction(1011, 4200.00, "TRANSFERENCIA", "2024-02-01", "Transferencia internacional"));
        transacciones.add(new Transaction(1012, 900.00, "PAGO", "2024-02-02", "Pago de impuestos"));
        transacciones.add(new Transaction(1013, 6700.00, "DEPOSITO", "2024-02-03", "Depósito de cheque"));
        transacciones.add(new Transaction(1014, 150.00, "RETIRO", "2024-02-04", "Retiro en cajero"));
        transacciones.add(new Transaction(1015, 8900.00, "TRANSFERENCIA", "2024-02-05", "Transferencia entre cuentas"));
        transacciones.add(new Transaction(1016, 430.00, "PAGO", "2024-02-06", "Pago recurrente"));
        transacciones.add(new Transaction(1017, 11000.00, "DEPOSITO", "2024-02-07", "Abono de intereses"));
        transacciones.add(new Transaction(1018, 600.00, "RETIRO", "2024-02-08", "Retiro en sucursal"));
        transacciones.add(new Transaction(1019, 7700.00, "TRANSFERENCIA", "2024-02-09", "Transferencia recibida"));
        transacciones.add(new Transaction(1020, 280.00, "PAGO", "2024-02-10", "Compra en línea"));
    }

    /**
     * Genera transacciones aleatorias y las agrega a la lista.
     *
     * @param cantidad número de transacciones a generar
     */
    public void generarTransacciones(int cantidad) {
        for (int i = 0; i < cantidad; i++) {
            long id = 2000 + i; // IDs a partir de 2000 para no colisionar con los hardcodeados
            double monto = Math.round((100.0 + random.nextDouble() * 50000.0) * 100.0) / 100.0;
            String tipo = TIPOS[random.nextInt(TIPOS.length)];
            int anio = 2024;
            int mes = 1 + random.nextInt(12);
            int dia = 1 + random.nextInt(28);
            String fecha = String.format("%d-%02d-%02d", anio, mes, dia);
            String descripcion = DESCS[random.nextInt(DESCS.length)];
            transacciones.add(new Transaction(id, monto, tipo, fecha, descripcion));
        }
    }

    /**
     * Obtiene la lista completa de transacciones.
     *
     * @return lista de transacciones
     */
    public List<Transaction> getTransacciones() {
        return transacciones;
    }

    // ==================== MÉTODOS QUE LOS ESTUDIANTES DEBEN IMPLEMENTAR
    // ====================

    /**
     * Busca una transacción por ID usando búsqueda lineal (recorrido secuencial).
     * <b>Complejidad esperada:</b> O(n)
     *
     * @param id el identificador a buscar
     * @return la transacción encontrada, o {@code null} si no existe
     */
    // Recorrer transacciones elemento por elemento comparando el id.
    // Retornar null si no se encuentra.
    public Transaction buscarPorId(long id) {
        for (Transaction t : transacciones) {
            if (t.id == id) {
                return t;
            }
        }
        return null;
    }

    /**
     * Busca por ID usando búsqueda binaria.
     * Complejidad esperada: O(log n). 
     * IMPORTANTE: La lista debe estar ordenada por ID antes de llamar a este método.
     */
    public Transaction buscarPorIdBinario(List<Transaction> listaOrdenada, long id) {
        int inicio = 0;
        int fin = listaOrdenada.size() - 1;
        while (inicio <= fin) {
            int medio = inicio + (fin - inicio) / 2;
            Transaction tMedio = listaOrdenada.get(medio);

            if (tMedio.id == id) {
                return tMedio;
            }
            if (tMedio.id < id) {
                inicio = medio + 1;
            } else {
                fin = medio - 1;
            }
        }
        return null;
    }

    /**
     * Busca transacciones cuyo monto esté dentro del rango especificado [min, max].
     *
     * @param montoMin monto mínimo (inclusive)
     * @param montoMax monto máximo (inclusive)
     * @return lista de transacciones cuyo monto está en el rango
     */
    public List<Transaction> buscarPorMonto(double montoMin, double montoMax) {
        List<Transaction> resultado = new ArrayList<>();
        for (Transaction t : transacciones) {
            if (t.mnt >= montoMin && t.mnt <= montoMax) {
                resultado.add(t);
            }
        }
        return resultado;
    }

    /**
     * Busca transacciones por tipo usando una cadena de if-else.
     * <p>
     * <b>⚠ VIOLACIÓN DEL PRINCIPIO ABIERTO/CERRADO (OCP):</b>
     * Para agregar un nuevo tipo de transacción, hay que modificar este método.
     * Esto demuestra exactamente lo que NO se debe hacer.
     *
     * @param tipo el tipo de transacción como String
     * @return lista de transacciones del tipo especificado
     */
    public List<Transaction> buscarPorTipo(String tipo) {
        List<Transaction> resultado = new ArrayList<>();
        for (Transaction t : transacciones) {
            if (t.tipo == null && tipo == null) {
                resultado.add(t);
            } else if (t.tipo != null && t.tipo.equals(tipo)) {
                resultado.add(t);
            }
        }
        return resultado;
    }

    /**
     * Ordena la lista de transacciones por monto usando el algoritmo Bubble Sort.
     * <b>Complejidad esperada:</b> O(n²)
     *
     * @param ascendente {@code true} para orden ascendente, {@code false} para
     *                   descendente
     */

    public List<Transaction> ordenarManual(boolean ascendente) {
        // Trabajamos sobre una copia para no alterar el estado original

        List<Transaction> copia = new ArrayList<>(transacciones);
        int n = copia.size();
        boolean intercambiado;
        for (int i = 0; i < n - 1; i++) {
            intercambiado = false;
            for (int j = 0; j < n - i - 1; j++) {
                double montoActual = copia.get(j).mnt;
                double montoSiguiente = copia.get(j + 1).mnt;

                // Condición de intercambio dependiendo si es ascendente o descendente
                boolean debeIntercambiar = ascendente ? (montoActual > montoSiguiente) : (montoActual < montoSiguiente);

                if (debeIntercambiar) {
                    Transaction temp = copia.get(j);
                    copia.set(j, copia.get(j + 1));
                    copia.set(j + 1, temp);
                    intercambiado = true;
                }
            }
            // Optimización: si no hubo intercambios, la lista ya está ordenada
            if (!intercambiado) break;
        }
        return copia;
    }

    /**
     * Ordena la lista de transacciones por monto usando el método
     */

    public List<Transaction> ordenarBuiltIn(boolean ascendente) {
        List<Transaction> copia = new ArrayList<>(transacciones);
        
        Comparator<Transaction> comparador = Comparator.comparingDouble(t -> t.mnt);
        if (!ascendente) {
            comparador = comparador.reversed();
        }
        
        copia.sort(comparador);
        return copia;
    }

    /**
     * Filtro avanzado que combina múltiples criterios.
     * <p>
     * <b>⚠ VIOLACIÓN DEL PRINCIPIO ABIERTO/CERRADO (OCP):</b>
     * Este método usa una horrible cadena de if-else que combina los criterios
     * manualmente. Agregar un nuevo criterio requiere modificar este código.
     * <p>
     * <b>NOTA PARA ESTUDIANTES:</b> Este es el tipo de código que deben aprender a
     * refactorizar usando el patrón Strategy o composición de predicados.
     *
     * @param tipo       tipo de transacción (puede ser null para ignorar)
     * @param montoMin   monto mínimo (puede ser null para ignorar)
     * @param montoMax   monto máximo (puede ser null para ignorar)
     * @param fechaDesde fecha mínima como String (puede ser null para ignorar)
     * @param fechaHasta fecha máxima como String (puede ser null para ignorar)
     * @return lista de transacciones que cumplen todos los criterios no nulos
     */
    public List<Transaction> filtrarAvanzado(String tipo, Double montoMin, Double montoMax,
            String fechaDesde, String fechaHasta) {
        List<Transaction> resultado = new ArrayList<>();

        for (Transaction t : transacciones) {
            boolean cumple = true;

            // Violación OCP: if-else encadenados para cada combinación de criterios
            if (tipo != null && !tipo.isEmpty()) {
                if (!tipo.equals(t.tipo)) {
                    cumple = false;
                }
            }

            if (cumple && montoMin != null) {
                if (t.mnt < montoMin) {
                    cumple = false;
                }
            }

            if (cumple && montoMax != null) {
                if (t.mnt > montoMax) {
                    cumple = false;
                }
            }

            if (cumple && fechaDesde != null && !fechaDesde.isEmpty()) {
                // Comparación de strings — frágil y propensa a errores
                if (t.fec.compareTo(fechaDesde) < 0) {
                    cumple = false;
                }
            }

            if (cumple && fechaHasta != null && !fechaHasta.isEmpty()) {
                if (t.fec.compareTo(fechaHasta) > 0) {
                    cumple = false;
                }
            }

            if (cumple) {
                resultado.add(t);
            }
        }

        return resultado;
    }

    /**
     * Imprime la lista de transacciones en consola.
     * Mezcla lógica de presentación con lógica de negocio (otra violación).
     *
     * @param lista      lista de transacciones a imprimir
     * @param maxMostrar máximo de elementos a mostrar (-1 para todos)
     */
    public void imprimir(List<Transaction> lista, int maxMostrar) {
        int count = 0;
        for (Transaction t : lista) {
            if (maxMostrar > 0 && count >= maxMostrar) {
                System.out.println("... y " + (lista.size() - maxMostrar) + " más");
                break;
            }
            System.out.println(t);
            count++;
        }
    }

    /**
     * Cuenta transacciones por tipo.
     * Otro ejemplo de violación OCP: if-else para cada tipo.
     */
    public void contarPorTipo() {
        int depositos = 0, retiros = 0, transferencias = 0, pagos = 0;

        for (Transaction t : transacciones) {
            if ("DEPOSITO".equals(t.tipo)) {
                depositos++;
            } else if ("RETIRO".equals(t.tipo)) {
                retiros++;
            } else if ("TRANSFERENCIA".equals(t.tipo)) {
                transferencias++;
            } else if ("PAGO".equals(t.tipo)) {
                pagos++;
            }
        }

        System.out.println("=== Conteo por tipo ===");
        System.out.println("DEPOSITOS: " + depositos);
        System.out.println("RETIROS: " + retiros);
        System.out.println("TRANSFERENCIAS: " + transferencias);
        System.out.println("PAGOS: " + pagos);
    }

    /**
     * Calcula el balance total (suma de montos, DEPOSITO positivo, RETIRO/PAGO
     * negativo).
     *
     * @return balance total calculado
     */
    public double calcularBalance() {
        double total = 0;
        for (Transaction t : transacciones) {
            if ("DEPOSITO".equals(t.tipo) || "TRANSFERENCIA".equals(t.tipo)) {
                total += t.mnt;
            } else {
                total -= t.mnt;
            }
        }
        return total;
    }
}
