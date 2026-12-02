package co.edu.udec.poo.kelly.sierra.domain.model;

/**
 * Roles de acceso del sistema (Control de Acceso y Seguridad).
 * ADMINISTRADOR: puede registrar y consultar todo.
 * VENDEDOR: puede registrar vendedores (reclutar) y consultar.
 * ASESOR: puede registrar asesorías (contratos) y consultar.
 */
public enum Rol {
    ADMINISTRADOR,
    VENDEDOR,
    ASESOR
}
