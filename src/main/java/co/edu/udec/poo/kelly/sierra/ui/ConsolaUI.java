package co.edu.udec.poo.kelly.sierra.ui;

import co.edu.udec.poo.kelly.sierra.domain.model.*;

import java.time.LocalDate;
import java.util.List;
import java.util.Locale;

/**
 * Interfaz de línea de comandos (CLI): menús en la consola.
 * Esta clase NO guarda datos ni tiene reglas del negocio: solo pide datos al usuario
 * y se los pasa al objeto Holding (modelo), y muestra lo que el modelo responde.
 */
public class ConsolaUI {
    private final Holding holding;
    private final Entrada entrada = new Entrada();
    private Usuario usuarioActual;

    public ConsolaUI(Holding holding) {
        this.holding = holding;
    }

    // =====================================================================
    //  INICIO Y LOGIN
    // =====================================================================

    public void iniciar() {
        System.out.println("=======================================");
        System.out.println("  SISTEMA DEL HOLDING DE EMPRESAS");
        System.out.println("=======================================");
        while (true) {
            System.out.println();
            System.out.println("1. Iniciar sesion");
            System.out.println("0. Salir");
            int opcion = entrada.leerOpcion(0, 1);
            if (opcion == 0) {
                System.out.println("Hasta pronto.");
                return;
            }
            if (iniciarSesion()) {
                switch (usuarioActual.getRol()) {
                    case ADMINISTRADOR -> menuAdministrador();
                    case VENDEDOR -> menuVendedor();
                    case ASESOR -> menuAsesor();
                }
                usuarioActual = null;
            }
        }
    }

    private boolean iniciarSesion() {
        for (int intento = 1; intento <= 3; intento++) {
            String nombre = entrada.leerTexto("Usuario");
            String clave = entrada.leerTexto("Contrasena");
            usuarioActual = holding.autenticar(nombre, clave);
            if (usuarioActual != null) {
                System.out.println("Bienvenida/o " + usuarioActual.getNombreUsuario()
                        + " (rol: " + usuarioActual.getRol() + ")");
                return true;
            }
            System.out.println("Usuario o contrasena incorrectos (intento " + intento + " de 3).");
        }
        System.out.println("Demasiados intentos fallidos.");
        return false;
    }

    // =====================================================================
    //  MENÚS POR ROL
    // =====================================================================

    private void menuAdministrador() {
        while (true) {
            System.out.println();
            System.out.println("--- MENU ADMINISTRADOR ---");
            System.out.println("1. Registrar datos");
            System.out.println("2. Consultar datos");
            System.out.println("3. Gestionar usuarios y permisos");
            System.out.println("4. Cargar datos de ejemplo");
            System.out.println("0. Cerrar sesion");
            int opcion = entrada.leerOpcion(0, 4);
            switch (opcion) {
                case 1 -> menuRegistrar();
                case 2 -> menuConsultar();
                case 3 -> menuUsuarios();
                case 4 -> ejecutar(() -> {
                    DatosEjemplo.cargar(holding);
                    System.out.println("Datos de ejemplo cargados correctamente.");
                });
                case 0 -> { return; }
            }
        }
    }

    private void menuVendedor() {
        while (true) {
            System.out.println();
            System.out.println("--- MENU VENDEDOR ---");
            System.out.println("1. Registrar vendedor (reclutar)");
            System.out.println("2. Consultar datos");
            System.out.println("0. Cerrar sesion");
            int opcion = entrada.leerOpcion(0, 2);
            switch (opcion) {
                case 1 -> ejecutar(this::registrarVendedor);
                case 2 -> menuConsultar();
                case 0 -> { return; }
            }
        }
    }

    private void menuAsesor() {
        while (true) {
            System.out.println();
            System.out.println("--- MENU ASESOR ---");
            System.out.println("1. Registrar asesoria (contrato con una empresa)");
            System.out.println("2. Consultar datos");
            System.out.println("0. Cerrar sesion");
            int opcion = entrada.leerOpcion(0, 2);
            switch (opcion) {
                case 1 -> ejecutar(this::registrarAsesoria);
                case 2 -> menuConsultar();
                case 0 -> { return; }
            }
        }
    }

    private void menuRegistrar() {
        while (true) {
            System.out.println();
            System.out.println("--- REGISTRAR ---");
            System.out.println("1. Pais");
            System.out.println("2. Area de mercado");
            System.out.println("3. Empresa");
            System.out.println("4. Asignar area a una empresa");
            System.out.println("5. Agregar pais de operaciones a una empresa");
            System.out.println("6. Vendedor");
            System.out.println("7. Asesor");
            System.out.println("8. Asignar area a un asesor");
            System.out.println("9. Asesoria (asesor - empresa - area)");
            System.out.println("0. Volver");
            int opcion = entrada.leerOpcion(0, 9);
            switch (opcion) {
                case 1 -> ejecutar(this::registrarPais);
                case 2 -> ejecutar(this::registrarArea);
                case 3 -> ejecutar(this::registrarEmpresa);
                case 4 -> ejecutar(this::asignarAreaAEmpresa);
                case 5 -> ejecutar(this::agregarPaisOperacion);
                case 6 -> ejecutar(this::registrarVendedor);
                case 7 -> ejecutar(this::registrarAsesor);
                case 8 -> ejecutar(this::asignarAreaAAsesor);
                case 9 -> ejecutar(this::registrarAsesoria);
                case 0 -> { return; }
            }
        }
    }

    private void menuConsultar() {
        while (true) {
            System.out.println();
            System.out.println("--- CONSULTAR ---");
            System.out.println("1. Listar paises");
            System.out.println("2. Listar areas de mercado");
            System.out.println("3. Informe de empresas (facturacion y numero de vendedores)");
            System.out.println("4. Detalle de una empresa");
            System.out.println("5. Listar vendedores");
            System.out.println("6. Jerarquia de reclutamiento de una empresa");
            System.out.println("7. Listar asesores");
            System.out.println("8. Asesorias de una empresa");
            System.out.println("9. Asesorias de un asesor");
            System.out.println("0. Volver");
            int opcion = entrada.leerOpcion(0, 9);
            switch (opcion) {
                case 1 -> listarPaises();
                case 2 -> listarAreas();
                case 3 -> informeEmpresas();
                case 4 -> detalleEmpresa();
                case 5 -> listarVendedores();
                case 6 -> mostrarJerarquia();
                case 7 -> listarAsesores();
                case 8 -> asesoriasDeEmpresa();
                case 9 -> asesoriasDeAsesor();
                case 0 -> { return; }
            }
        }
    }

    private void menuUsuarios() {
        while (true) {
            System.out.println();
            System.out.println("--- USUARIOS Y PERMISOS ---");
            System.out.println("1. Crear usuario");
            System.out.println("2. Cambiar rol (asignar permisos)");
            System.out.println("3. Revocar o restablecer acceso");
            System.out.println("4. Listar usuarios");
            System.out.println("0. Volver");
            int opcion = entrada.leerOpcion(0, 4);
            switch (opcion) {
                case 1 -> ejecutar(this::crearUsuario);
                case 2 -> ejecutar(this::cambiarRol);
                case 3 -> ejecutar(this::cambiarAcceso);
                case 4 -> holding.getUsuarios().forEach(u -> System.out.println("  " + u));
                case 0 -> { return; }
            }
        }
    }

    /** Ejecuta una acción y muestra el mensaje si el modelo rechaza los datos. */
    private void ejecutar(Runnable accion) {
        try {
            accion.run();
        } catch (IllegalArgumentException e) {
            System.out.println("ERROR: " + e.getMessage());
        }
    }

    // =====================================================================
    //  REGISTROS
    // =====================================================================

    private void registrarPais() {
        String nombre = entrada.leerTexto("Nombre del pais");
        double pib = entrada.leerDecimal("PIB (en millones de dolares)");
        long poblacion = entrada.leerLargo("Poblacion");
        String capital = entrada.leerTexto("Capital");
        Pais pais = holding.registrarPais(nombre, pib, poblacion, capital);
        System.out.println("Pais registrado: " + pais);
    }

    private void registrarArea() {
        String nombre = entrada.leerTexto("Nombre del area");
        String descripcion = entrada.leerTexto("Descripcion del area");
        Area area = holding.registrarArea(nombre, descripcion);
        System.out.println("Area registrada: " + area);
    }

    private void registrarEmpresa() {
        Pais paisSede = entrada.elegir("Pais de la sede principal", holding.getPaises(), Pais::getNombre);
        if (paisSede == null) return;
        String nombre = entrada.leerTexto("Nombre de la empresa");
        LocalDate fecha = entrada.leerFecha("Fecha de incorporacion al holding");
        double facturacion = entrada.leerDecimal("Facturacion anual");
        String ciudad = entrada.leerTexto("Ciudad de la sede principal");
        Empresa empresa = holding.registrarEmpresa(nombre, fecha, facturacion, ciudad, paisSede);
        System.out.println("Empresa registrada: " + empresa);
    }

    private void asignarAreaAEmpresa() {
        Empresa empresa = entrada.elegir("Empresa", holding.getEmpresas(), Empresa::getNombre);
        if (empresa == null) return;
        Area area = entrada.elegir("Area a asignar", holding.getAreas(), Area::getNombre);
        if (area == null) return;
        empresa.agregarArea(area);
        System.out.println("Area " + area + " asignada a " + empresa + ".");
    }

    private void agregarPaisOperacion() {
        Empresa empresa = entrada.elegir("Empresa", holding.getEmpresas(), Empresa::getNombre);
        if (empresa == null) return;
        Pais pais = entrada.elegir("Pais donde opera", holding.getPaises(), Pais::getNombre);
        if (pais == null) return;
        empresa.agregarPaisOperacion(pais);
        System.out.println(empresa + " ahora opera en " + pais + ".");
    }

    private void registrarVendedor() {
        Empresa empresa = entrada.elegir("Empresa donde trabajara el vendedor", holding.getEmpresas(),
                Empresa::getNombre);
        if (empresa == null) return;
        String codigo = entrada.leerTexto("Codigo del vendedor");
        String nombre = entrada.leerTexto("Nombre del vendedor");
        String direccion = entrada.leerTexto("Direccion del vendedor");

        Vendedor reclutador = null;
        LocalDate fecha = null;
        if (!empresa.getVendedores().isEmpty() && entrada.confirmar("Fue reclutado por otro vendedor de esta empresa?")) {
            reclutador = entrada.elegir("Quien lo recluto", empresa.getVendedores(), Vendedor::toString);
            fecha = entrada.leerFecha("Fecha de reclutamiento");
        }
        Vendedor vendedor = holding.registrarVendedor(codigo, nombre, direccion, empresa, reclutador, fecha);
        System.out.println("Vendedor registrado: " + vendedor);
    }

    private void registrarAsesor() {
        String codigo = entrada.leerTexto("Codigo del asesor");
        String nombre = entrada.leerTexto("Nombre del asesor");
        String direccion = entrada.leerTexto("Direccion del asesor");
        String titulacion = entrada.leerTexto("Titulacion");
        Asesor asesor = holding.registrarAsesor(codigo, nombre, direccion, titulacion);
        System.out.println("Asesor registrado: " + asesor);
    }

    private void asignarAreaAAsesor() {
        Asesor asesor = entrada.elegir("Asesor", holding.getAsesores(), Asesor::toString);
        if (asesor == null) return;
        Area area = entrada.elegir("Area que cubrira", holding.getAreas(), Area::getNombre);
        if (area == null) return;
        asesor.agregarArea(area);
        System.out.println(asesor.getNombre() + " ahora cubre el area " + area + ".");
    }

    private void registrarAsesoria() {
        Asesor asesor = entrada.elegir("Asesor", holding.getAsesores(), Asesor::toString);
        if (asesor == null) return;
        Empresa empresa = entrada.elegir("Empresa", holding.getEmpresas(), Empresa::getNombre);
        if (empresa == null) return;
        Area area = entrada.elegir("Area (debe ser una que el asesor cubra)", holding.getAreas(), Area::getNombre);
        if (area == null) return;
        LocalDate fecha = entrada.leerFecha("Fecha en que empieza a trabajar para la empresa");
        Asesoria asesoria = holding.registrarAsesoria(asesor, empresa, area, fecha);
        System.out.println("Asesoria registrada: " + asesoria);
    }

    // =====================================================================
    //  USUARIOS
    // =====================================================================

    private void crearUsuario() {
        String nombre = entrada.leerTexto("Nombre de usuario");
        String clave = entrada.leerTexto("Contrasena");
        Rol rol = entrada.elegir("Rol", List.of(Rol.values()), Rol::toString);
        Usuario usuario = holding.registrarUsuario(nombre, clave, rol);
        System.out.println("Usuario creado: " + usuario);
    }

    private void cambiarRol() {
        Usuario usuario = entrada.elegir("Usuario", holding.getUsuarios(), Usuario::toString);
        if (usuario == null) return;
        Rol rol = entrada.elegir("Nuevo rol", List.of(Rol.values()), Rol::toString);
        usuario.setRol(rol);
        System.out.println("Rol actualizado: " + usuario);
    }

    private void cambiarAcceso() {
        Usuario usuario = entrada.elegir("Usuario", holding.getUsuarios(), Usuario::toString);
        if (usuario == null) return;
        if (usuario == usuarioActual) {
            System.out.println("ERROR: no puedes revocar tu propio acceso.");
            return;
        }
        usuario.setActivo(!usuario.isActivo());
        System.out.println("Estado actualizado: " + usuario);
    }

    // =====================================================================
    //  CONSULTAS
    // =====================================================================

    private void listarPaises() {
        if (holding.getPaises().isEmpty()) {
            System.out.println("No hay paises registrados.");
            return;
        }
        for (Pais p : holding.getPaises()) {
            System.out.println(String.format(Locale.US, "  %s | PIB: %,.0f millones USD | Poblacion: %,d | Capital: %s",
                    p.getNombre(), p.getPib(), p.getPoblacion(), p.getCapital()));
        }
    }

    private void listarAreas() {
        if (holding.getAreas().isEmpty()) {
            System.out.println("No hay areas registradas.");
            return;
        }
        for (Area a : holding.getAreas()) {
            System.out.println("  " + a.getNombre() + ": " + a.getDescripcion());
        }
    }

    private void informeEmpresas() {
        if (holding.getEmpresas().isEmpty()) {
            System.out.println("No hay empresas registradas.");
            return;
        }
        double total = 0;
        for (Empresa e : holding.getEmpresas()) {
            System.out.println(String.format(Locale.US, "  %s | Incorporada: %s | Facturacion anual: %,.2f | Vendedores: %d",
                    e.getNombre(), e.getFechaIncorporacion(), e.getFacturacionAnual(), e.getNumeroVendedores()));
            total += e.getFacturacionAnual();
        }
        System.out.println(String.format(Locale.US, "  TOTAL facturacion del holding: %,.2f", total));
    }

    private void detalleEmpresa() {
        Empresa e = entrada.elegir("Empresa", holding.getEmpresas(), Empresa::getNombre);
        if (e == null) return;
        System.out.println("Empresa: " + e.getNombre());
        System.out.println("  Fecha de incorporacion: " + e.getFechaIncorporacion());
        System.out.println(String.format(Locale.US, "  Facturacion anual: %,.2f", e.getFacturacionAnual()));
        System.out.println("  Sede principal: " + e.getCiudadSede() + ", " + e.getPaisSede());
        System.out.println("  Paises con operaciones: " + (e.getPaisesOperacion().isEmpty() ? "ninguno" : e.getPaisesOperacion()));
        System.out.println("  Areas: " + (e.getAreas().isEmpty() ? "ninguna" : e.getAreas()));
        System.out.println("  Numero de vendedores: " + e.getNumeroVendedores());
        List<Asesoria> asesorias = holding.listarAsesoriasDeEmpresa(e);
        System.out.println("  Asesorias: " + (asesorias.isEmpty() ? "ninguna" : ""));
        asesorias.forEach(a -> System.out.println("    - " + a));
    }

    private void listarVendedores() {
        if (holding.getVendedores().isEmpty()) {
            System.out.println("No hay vendedores registrados.");
            return;
        }
        for (Vendedor v : holding.getVendedores()) {
            String reclutadoPor = v.getReclutador() == null
                    ? "vendedor raiz (sin reclutador)"
                    : "reclutado por " + v.getReclutador().getNombre() + " el " + v.getFechaReclutamiento();
            System.out.println("  " + v + " | " + v.getDireccion() + " | Empresa: " + v.getEmpresa()
                    + " | " + reclutadoPor);
        }
    }

    private void mostrarJerarquia() {
        Empresa e = entrada.elegir("Empresa", holding.getEmpresas(), Empresa::getNombre);
        if (e == null) return;
        boolean hayRaices = false;
        System.out.println("Jerarquia de " + e.getNombre() + ":");
        for (Vendedor v : e.getVendedores()) {
            if (v.getReclutador() == null) {
                imprimirArbol(v, 0);
                hayRaices = true;
            }
        }
        if (!hayRaices) {
            System.out.println("  Esta empresa aun no tiene vendedores.");
        }
    }

    /** Recorre la pirámide de forma recursiva: cada vendedor imprime a sus reclutas más a la derecha. */
    private void imprimirArbol(Vendedor v, int nivel) {
        String sangria = "  ".repeat(nivel + 1);
        String fecha = v.getFechaReclutamiento() == null ? "" : " (reclutado el " + v.getFechaReclutamiento() + ")";
        System.out.println(sangria + (nivel == 0 ? "" : "- ") + v + fecha);
        for (Vendedor recluta : v.getReclutas()) {
            imprimirArbol(recluta, nivel + 1);
        }
    }

    private void listarAsesores() {
        if (holding.getAsesores().isEmpty()) {
            System.out.println("No hay asesores registrados.");
            return;
        }
        for (Asesor a : holding.getAsesores()) {
            System.out.println("  " + a + " | " + a.getDireccion() + " | " + a.getTitulacion()
                    + " | Areas: " + (a.getAreas().isEmpty() ? "ninguna" : a.getAreas()));
        }
    }

    private void asesoriasDeEmpresa() {
        Empresa e = entrada.elegir("Empresa", holding.getEmpresas(), Empresa::getNombre);
        if (e == null) return;
        List<Asesoria> lista = holding.listarAsesoriasDeEmpresa(e);
        if (lista.isEmpty()) {
            System.out.println("Esta empresa no tiene asesorias.");
        }
        lista.forEach(a -> System.out.println("  " + a));
    }

    private void asesoriasDeAsesor() {
        Asesor asesor = entrada.elegir("Asesor", holding.getAsesores(), Asesor::toString);
        if (asesor == null) return;
        List<Asesoria> lista = holding.listarAsesoriasDeAsesor(asesor);
        if (lista.isEmpty()) {
            System.out.println("Este asesor no tiene asesorias.");
        }
        lista.forEach(a -> System.out.println("  " + a));
    }
}
