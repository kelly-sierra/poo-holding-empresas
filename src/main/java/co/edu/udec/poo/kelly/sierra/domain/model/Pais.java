package co.edu.udec.poo.kelly.sierra.domain.model;

/** País con sus datos de interés: nombre, PIB, población y capital. */
public class Pais {
    private String nombre;
    private double pib;        // en millones de dólares
    private long poblacion;
    private String capital;

    public Pais(String nombre, double pib, long poblacion, String capital) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre del pais es obligatorio.");
        }
        if (capital == null || capital.isBlank()) {
            throw new IllegalArgumentException("La capital es obligatoria.");
        }
        if (pib < 0 || poblacion < 0) {
            throw new IllegalArgumentException("El PIB y la poblacion no pueden ser negativos.");
        }
        this.nombre = nombre;
        this.pib = pib;
        this.poblacion = poblacion;
        this.capital = capital;
    }

    public String getNombre() { return nombre; }
    public double getPib() { return pib; }
    public long getPoblacion() { return poblacion; }
    public String getCapital() { return capital; }

    @Override
    public String toString() { return nombre; }
}
