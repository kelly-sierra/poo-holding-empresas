package co.edu.udec.poo.kelly.sierra.domain.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Asesor del holding. Puede cubrir varias áreas, y un área puede ser cubierta
 * por varios asesores (relación muchos a muchos).
 */
public class Asesor {
    private String codigo;
    private String nombre;
    private String direccion;
    private String titulacion;
    private List<Area> areas;

    public Asesor(String codigo, String nombre, String direccion, String titulacion) {
        if (codigo == null || codigo.isBlank()) {
            throw new IllegalArgumentException("El codigo del asesor es obligatorio.");
        }
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre del asesor es obligatorio.");
        }
        if (direccion == null || direccion.isBlank()) {
            throw new IllegalArgumentException("La direccion del asesor es obligatoria.");
        }
        if (titulacion == null || titulacion.isBlank()) {
            throw new IllegalArgumentException("La titulacion del asesor es obligatoria.");
        }
        this.codigo = codigo;
        this.nombre = nombre;
        this.direccion = direccion;
        this.titulacion = titulacion;
        this.areas = new ArrayList<>();
    }

    /** Indica que el asesor cubre una nueva área de actividad. */
    public void agregarArea(Area area) {
        if (area == null) {
            throw new IllegalArgumentException("El area es obligatoria.");
        }
        if (areas.contains(area)) {
            throw new IllegalArgumentException(nombre + " ya cubre el area " + area.getNombre() + ".");
        }
        areas.add(area);
    }

    public boolean cubreArea(Area area) { return areas.contains(area); }

    public String getCodigo() { return codigo; }
    public String getNombre() { return nombre; }
    public String getDireccion() { return direccion; }
    public String getTitulacion() { return titulacion; }
    public List<Area> getAreas() { return Collections.unmodifiableList(areas); }

    @Override
    public String toString() { return codigo + " - " + nombre; }
}
