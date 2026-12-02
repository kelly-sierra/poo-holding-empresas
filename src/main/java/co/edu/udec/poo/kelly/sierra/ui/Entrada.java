package co.edu.udec.poo.kelly.sierra.ui;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Scanner;
import java.util.function.Function;

/**
 * Ayudante para leer datos del teclado con validación básica.
 * Si el usuario escribe algo inválido, se le vuelve a pedir el dato.
 */
public class Entrada {
    private final Scanner scanner = new Scanner(System.in);

    public String leerTexto(String mensaje) {
        while (true) {
            System.out.print(mensaje + ": ");
            String texto = scanner.nextLine().trim();
            if (!texto.isEmpty()) {
                return texto;
            }
            System.out.println("  Este dato no puede estar vacio.");
        }
    }

    /** Devuelve "" si el usuario solo presiona Enter. */
    public String leerTextoOpcional(String mensaje) {
        System.out.print(mensaje + ": ");
        return scanner.nextLine().trim();
    }

    public int leerEntero(String mensaje) {
        while (true) {
            try {
                return Integer.parseInt(leerTexto(mensaje));
            } catch (NumberFormatException e) {
                System.out.println("  Escribe un numero entero valido.");
            }
        }
    }

    public long leerLargo(String mensaje) {
        while (true) {
            try {
                return Long.parseLong(leerTexto(mensaje));
            } catch (NumberFormatException e) {
                System.out.println("  Escribe un numero entero valido (sin puntos ni comas).");
            }
        }
    }

    public double leerDecimal(String mensaje) {
        while (true) {
            try {
                return Double.parseDouble(leerTexto(mensaje).replace(",", "."));
            } catch (NumberFormatException e) {
                System.out.println("  Escribe un numero valido (ejemplo: 1500000.50).");
            }
        }
    }

    public LocalDate leerFecha(String mensaje) {
        while (true) {
            try {
                return LocalDate.parse(leerTexto(mensaje + " (AAAA-MM-DD)"));
            } catch (DateTimeParseException e) {
                System.out.println("  Fecha invalida. Usa el formato AAAA-MM-DD, por ejemplo 2024-05-30.");
            }
        }
    }

    /** Pide un número entre minimo y maximo (incluidos). */
    public int leerOpcion(int minimo, int maximo) {
        while (true) {
            int opcion = leerEntero("Elige una opcion");
            if (opcion >= minimo && opcion <= maximo) {
                return opcion;
            }
            System.out.println("  Opcion fuera de rango.");
        }
    }

    /**
     * Muestra una lista numerada y deja elegir un elemento por su número.
     * Devuelve null si la lista está vacía.
     */
    public <T> T elegir(String titulo, List<T> lista, Function<T, String> etiqueta) {
        if (lista.isEmpty()) {
            System.out.println("  No hay elementos registrados para elegir: " + titulo);
            return null;
        }
        System.out.println(titulo + ":");
        for (int i = 0; i < lista.size(); i++) {
            System.out.println("  " + (i + 1) + ". " + etiqueta.apply(lista.get(i)));
        }
        return lista.get(leerOpcion(1, lista.size()) - 1);
    }

    public boolean confirmar(String mensaje) {
        while (true) {
            String r = leerTexto(mensaje + " (s/n)").toLowerCase();
            if (r.equals("s")) return true;
            if (r.equals("n")) return false;
        }
    }
}
