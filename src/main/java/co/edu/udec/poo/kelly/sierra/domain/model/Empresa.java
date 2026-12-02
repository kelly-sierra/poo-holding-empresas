package co.edu.udec.poo.kelly.sierra.domain.model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Empresa del holding.
 * - Tiene UNA sede principal: una ciudad (ciudadSede) en un país (paisSede).
 * - Puede tener operaciones en VARIOS países (paisesOperacion). La sede puede estar
 *   en un país donde no opera (razones fiscales), por eso son dos relaciones distintas.
 * - Opera en varias áreas, y varias empresas pueden compartir un área.
 * - Emplea vendedores; el número de vendedores se calcula (atributo derivado).
 */
public class Empresa {
    private String nombre;
    private LocalDate fechaIncorporacion;
    private double facturacionAnual;
    private String ciudadSede;
    private Pais paisSede;
    private List<Pais> paisesOperacion;
    private List<Area> areas;
    private List<Vendedor> vendedores;

    public Empresa(String nombre, LocalDate fechaIncorporacion, double facturacionAnual,
                   String ciudadSede, Pais paisSede) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre de la empresa es obligatorio.");
        }
        if (fechaIncorporacion == null) {
            throw new IllegalArgumentException("La fecha de incorporacion es obligatoria.");
        }
        if (facturacionAnual < 0) {
            throw new IllegalArgumentException("La facturacion no puede ser negativa.");
        }
        if (ciudadSede == null || ciudadSede.isBlank()) {
            throw new IllegalArgumentException("La ciudad de la sede es obligatoria.");
        }
        if (paisSede == null) {
            throw new IllegalArgumentException("El pais de la sede es obligatorio.");
        }
        this.nombre = nombre;
        this.fechaIncorporacion = fechaIncorporacion;
        this.facturacionAnual = facturacionAnual;
        this.ciudadSede = ciudadSede;
        this.paisSede = paisSede;
        this.paisesOperacion = new ArrayList<>();
        this.areas = new ArrayList<>();
        this.vendedores = new ArrayList<>();
    }

    /** Agrega un país donde la empresa tiene operaciones (puede ser distinto al de la sede). */
    public void agregarPaisOperacion(Pais pais) {
        if (pais == null) {
            throw new IllegalArgumentException("El pais es obligatorio.");
        }
        if (paisesOperacion.contains(pais)) {
            throw new IllegalArgumentException("La empresa ya opera en " + pais.getNombre() + ".");
        }
        paisesOperacion.add(pais);
    }

    /** Asigna un área de mercado a la empresa. */
    public void agregarArea(Area area) {
        if (area == null) {
            throw new IllegalArgumentException("El area es obligatoria.");
        }
        if (areas.contains(area)) {
            throw new IllegalArgumentException("La empresa ya tiene el area " + area.getNombre() + ".");
        }
        areas.add(area);
    }

    /** Lo invoca el constructor de Vendedor para que la empresa conozca a sus vendedores. */
    void agregarVendedor(Vendedor vendedor) {
        vendedores.add(vendedor);
    }

    /** Atributo derivado: se calcula a partir de la lista de vendedores. */
    public int getNumeroVendedores() { return vendedores.size(); }

    public String getNombre() { return nombre; }
    public LocalDate getFechaIncorporacion() { return fechaIncorporacion; }
    public double getFacturacionAnual() { return facturacionAnual; }
    public String getCiudadSede() { return ciudadSede; }
    public Pais getPaisSede() { return paisSede; }
    public List<Pais> getPaisesOperacion() { return Collections.unmodifiableList(paisesOperacion); }
    public List<Area> getAreas() { return Collections.unmodifiableList(areas); }
    public List<Vendedor> getVendedores() { return Collections.unmodifiableList(vendedores); }

    @Override
    public String toString() { return nombre; }
}
