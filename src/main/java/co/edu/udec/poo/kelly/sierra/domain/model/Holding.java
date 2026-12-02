package co.edu.udec.poo.kelly.sierra.domain.model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Clase "raíz" del sistema: representa al grupo empresarial (holding) y guarda en memoria
 * todos los objetos (países, áreas, empresas, vendedores, asesores, asesorías y usuarios).
 * La interfaz (paquete ui) solo habla con esta clase; aquí viven las reglas del negocio.
 */
public class Holding {
    private String nombre;
    private List<Pais> paises;
    private List<Area> areas;
    private List<Empresa> empresas;
    private List<Vendedor> vendedores;
    private List<Asesor> asesores;
    private List<Asesoria> asesorias;
    private List<Usuario> usuarios;

    public Holding(String nombre) {
        this.nombre = nombre;
        this.paises = new ArrayList<>();
        this.areas = new ArrayList<>();
        this.empresas = new ArrayList<>();
        this.vendedores = new ArrayList<>();
        this.asesores = new ArrayList<>();
        this.asesorias = new ArrayList<>();
        this.usuarios = new ArrayList<>();
    }

    // ---------- Registro ----------

    public Pais registrarPais(String nombre, double pib, long poblacion, String capital) {
        if (buscarPais(nombre) != null) {
            throw new IllegalArgumentException("Ya existe un pais llamado " + nombre + ".");
        }
        Pais pais = new Pais(nombre, pib, poblacion, capital);
        paises.add(pais);
        return pais;
    }

    public Area registrarArea(String nombre, String descripcion) {
        if (buscarArea(nombre) != null) {
            throw new IllegalArgumentException("Ya existe un area llamada " + nombre + ".");
        }
        Area area = new Area(nombre, descripcion);
        areas.add(area);
        return area;
    }

    public Empresa registrarEmpresa(String nombre, LocalDate fechaIncorporacion, double facturacionAnual,
                                    String ciudadSede, Pais paisSede) {
        if (buscarEmpresa(nombre) != null) {
            throw new IllegalArgumentException("Ya existe una empresa llamada " + nombre + ".");
        }
        Empresa empresa = new Empresa(nombre, fechaIncorporacion, facturacionAnual, ciudadSede, paisSede);
        empresas.add(empresa);
        return empresa;
    }

    /**
     * Registra un vendedor. Si se indica un reclutador, el vendedor queda dentro de su
     * jerarquía (y debe ser de la misma empresa). Si reclutador es null, es un vendedor "raíz".
     */
    public Vendedor registrarVendedor(String codigo, String nombre, String direccion, Empresa empresa,
                                      Vendedor reclutador, LocalDate fechaReclutamiento) {
        if (buscarVendedor(codigo) != null) {
            throw new IllegalArgumentException("Ya existe un vendedor con codigo " + codigo + ".");
        }
        if (reclutador != null && empresa != null && reclutador.getEmpresa() != empresa) {
            throw new IllegalArgumentException("El reclutador debe trabajar en la misma empresa.");
        }
        Vendedor vendedor = new Vendedor(codigo, nombre, direccion, empresa);
        if (reclutador != null) {
            reclutador.reclutar(vendedor, fechaReclutamiento);
        }
        vendedores.add(vendedor);
        return vendedor;
    }

    public Asesor registrarAsesor(String codigo, String nombre, String direccion, String titulacion) {
        if (buscarAsesor(codigo) != null) {
            throw new IllegalArgumentException("Ya existe un asesor con codigo " + codigo + ".");
        }
        Asesor asesor = new Asesor(codigo, nombre, direccion, titulacion);
        asesores.add(asesor);
        return asesor;
    }

    public Asesoria registrarAsesoria(Asesor asesor, Empresa empresa, Area area, LocalDate fechaInicio) {
        Asesoria asesoria = new Asesoria(asesor, empresa, area, fechaInicio);
        for (Asesoria existente : asesorias) {
            if (existente.getAsesor() == asesor && existente.getEmpresa() == empresa
                    && existente.getArea() == area) {
                throw new IllegalArgumentException("Ese asesor ya atiende a esa empresa en esa area.");
            }
        }
        asesorias.add(asesoria);
        return asesoria;
    }

    public Usuario registrarUsuario(String nombreUsuario, String contrasena, Rol rol) {
        if (buscarUsuario(nombreUsuario) != null) {
            throw new IllegalArgumentException("Ya existe el usuario " + nombreUsuario + ".");
        }
        Usuario usuario = new Usuario(nombreUsuario, contrasena, rol);
        usuarios.add(usuario);
        return usuario;
    }

    // ---------- Seguridad ----------

    /** Devuelve el usuario si el nombre y la contraseña son correctos y está activo; si no, null. */
    public Usuario autenticar(String nombreUsuario, String contrasena) {
        Usuario usuario = buscarUsuario(nombreUsuario);
        if (usuario != null && usuario.autenticar(contrasena)) {
            return usuario;
        }
        return null;
    }

    // ---------- Búsquedas ----------

    public Pais buscarPais(String nombre) {
        for (Pais p : paises) {
            if (p.getNombre().equalsIgnoreCase(nombre)) return p;
        }
        return null;
    }

    public Area buscarArea(String nombre) {
        for (Area a : areas) {
            if (a.getNombre().equalsIgnoreCase(nombre)) return a;
        }
        return null;
    }

    public Empresa buscarEmpresa(String nombre) {
        for (Empresa e : empresas) {
            if (e.getNombre().equalsIgnoreCase(nombre)) return e;
        }
        return null;
    }

    public Vendedor buscarVendedor(String codigo) {
        for (Vendedor v : vendedores) {
            if (v.getCodigo().equalsIgnoreCase(codigo)) return v;
        }
        return null;
    }

    public Asesor buscarAsesor(String codigo) {
        for (Asesor a : asesores) {
            if (a.getCodigo().equalsIgnoreCase(codigo)) return a;
        }
        return null;
    }

    public Usuario buscarUsuario(String nombreUsuario) {
        for (Usuario u : usuarios) {
            if (u.getNombreUsuario().equalsIgnoreCase(nombreUsuario)) return u;
        }
        return null;
    }

    // ---------- Consultas ----------

    public List<Asesoria> listarAsesoriasDeEmpresa(Empresa empresa) {
        List<Asesoria> resultado = new ArrayList<>();
        for (Asesoria a : asesorias) {
            if (a.getEmpresa() == empresa) resultado.add(a);
        }
        return resultado;
    }

    public List<Asesoria> listarAsesoriasDeAsesor(Asesor asesor) {
        List<Asesoria> resultado = new ArrayList<>();
        for (Asesoria a : asesorias) {
            if (a.getAsesor() == asesor) resultado.add(a);
        }
        return resultado;
    }

    public String getNombre() { return nombre; }
    public List<Pais> getPaises() { return Collections.unmodifiableList(paises); }
    public List<Area> getAreas() { return Collections.unmodifiableList(areas); }
    public List<Empresa> getEmpresas() { return Collections.unmodifiableList(empresas); }
    public List<Vendedor> getVendedores() { return Collections.unmodifiableList(vendedores); }
    public List<Asesor> getAsesores() { return Collections.unmodifiableList(asesores); }
    public List<Asesoria> getAsesorias() { return Collections.unmodifiableList(asesorias); }
    public List<Usuario> getUsuarios() { return Collections.unmodifiableList(usuarios); }
}
