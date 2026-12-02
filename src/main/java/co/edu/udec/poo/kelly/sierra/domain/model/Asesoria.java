package co.edu.udec.poo.kelly.sierra.domain.model;

import java.time.LocalDate;

/**
 * Contrato / asignación de un asesor a una empresa en un área determinada.
 * Es una "clase de asociación": une Asesor + Empresa + Area y guarda la fecha de inicio.
 */
public class Asesoria {
    private Asesor asesor;
    private Empresa empresa;
    private Area area;
    private LocalDate fechaInicio;

    public Asesoria(Asesor asesor, Empresa empresa, Area area, LocalDate fechaInicio) {
        if (asesor == null || empresa == null || area == null || fechaInicio == null) {
            throw new IllegalArgumentException("Asesor, empresa, area y fecha de inicio son obligatorios.");
        }
        if (!asesor.cubreArea(area)) {
            throw new IllegalArgumentException(asesor.getNombre() + " no cubre el area " + area.getNombre() + ".");
        }
        this.asesor = asesor;
        this.empresa = empresa;
        this.area = area;
        this.fechaInicio = fechaInicio;
    }

    public Asesor getAsesor() { return asesor; }
    public Empresa getEmpresa() { return empresa; }
    public Area getArea() { return area; }
    public LocalDate getFechaInicio() { return fechaInicio; }

    @Override
    public String toString() {
        return asesor.getNombre() + " -> " + empresa.getNombre() + " en " + area.getNombre()
                + " (desde " + fechaInicio + ")";
    }
}
