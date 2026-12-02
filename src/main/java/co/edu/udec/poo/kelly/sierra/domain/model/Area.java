package co.edu.udec.poo.kelly.sierra.domain.model;

/** Área (sector) de mercado en la que operan las empresas y que atienden los asesores. */
public class Area {
    private String nombre;
    private String descripcion;

    public Area(String nombre, String descripcion) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre del area es obligatorio.");
        }
        if (descripcion == null || descripcion.isBlank()) {
            throw new IllegalArgumentException("La descripcion del area es obligatoria.");
        }
        this.nombre = nombre;
        this.descripcion = descripcion;
    }

    public String getNombre() { return nombre; }
    public String getDescripcion() { return descripcion; }

    @Override
    public String toString() { return nombre; }
}
