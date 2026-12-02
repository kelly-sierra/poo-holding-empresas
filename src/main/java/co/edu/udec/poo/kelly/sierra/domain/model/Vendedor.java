package co.edu.udec.poo.kelly.sierra.domain.model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Vendedor de la jerarquía piramidal.
 * - Trabaja para UNA sola empresa.
 * - Puede reclutar a otros vendedores (reclutas) de SU MISMA empresa.
 * - Tiene como máximo un reclutador (el vendedor "raíz" no tiene) y se guarda la fecha de reclutamiento.
 * La relación consigo misma (reclutador / reclutas) es lo que forma la pirámide.
 */
public class Vendedor {
    private String codigo;
    private String nombre;
    private String direccion;
    private Empresa empresa;
    private Vendedor reclutador;
    private LocalDate fechaReclutamiento;
    private List<Vendedor> reclutas;

    public Vendedor(String codigo, String nombre, String direccion, Empresa empresa) {
        if (codigo == null || codigo.isBlank()) {
            throw new IllegalArgumentException("El codigo del vendedor es obligatorio.");
        }
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre del vendedor es obligatorio.");
        }
        if (direccion == null || direccion.isBlank()) {
            throw new IllegalArgumentException("La direccion del vendedor es obligatoria.");
        }
        if (empresa == null) {
            throw new IllegalArgumentException("El vendedor debe trabajar para una empresa.");
        }
        this.codigo = codigo;
        this.nombre = nombre;
        this.direccion = direccion;
        this.empresa = empresa;
        this.reclutas = new ArrayList<>();
        empresa.agregarVendedor(this);
    }

    /**
     * Este vendedor recluta a otro. Reglas del caso:
     * - Solo se puede reclutar a vendedores de la misma empresa.
     * - Un vendedor solo puede ser reclutado una vez.
     * - No se puede crear un ciclo (nadie puede reclutar a su propio jefe).
     */
    public void reclutar(Vendedor nuevo, LocalDate fecha) {
        if (nuevo == null || fecha == null) {
            throw new IllegalArgumentException("El vendedor y la fecha de reclutamiento son obligatorios.");
        }
        if (nuevo == this) {
            throw new IllegalArgumentException("Un vendedor no puede reclutarse a si mismo.");
        }
        if (nuevo.empresa != this.empresa) {
            throw new IllegalArgumentException("Solo se puede reclutar a vendedores de la misma empresa.");
        }
        if (nuevo.reclutador != null) {
            throw new IllegalArgumentException(nuevo.nombre + " ya fue reclutado por " + nuevo.reclutador.nombre + ".");
        }
        for (Vendedor jefe = this; jefe != null; jefe = jefe.reclutador) {
            if (jefe == nuevo) {
                throw new IllegalArgumentException("No se puede reclutar a un superior en la jerarquia.");
            }
        }
        nuevo.reclutador = this;
        nuevo.fechaReclutamiento = fecha;
        this.reclutas.add(nuevo);
    }

    public String getCodigo() { return codigo; }
    public String getNombre() { return nombre; }
    public String getDireccion() { return direccion; }
    public Empresa getEmpresa() { return empresa; }
    public Vendedor getReclutador() { return reclutador; }
    public LocalDate getFechaReclutamiento() { return fechaReclutamiento; }
    public List<Vendedor> getReclutas() { return Collections.unmodifiableList(reclutas); }

    @Override
    public String toString() { return codigo + " - " + nombre; }
}
