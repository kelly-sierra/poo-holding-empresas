package co.edu.udec.poo.kelly.sierra.domain.model;

/** Usuario que puede entrar al sistema. Su rol define qué puede hacer. */
public class Usuario {
    private String nombreUsuario;
    private String contrasena;
    private Rol rol;
    private boolean activo;

    public Usuario(String nombreUsuario, String contrasena, Rol rol) {
        if (nombreUsuario == null || nombreUsuario.isBlank()) {
            throw new IllegalArgumentException("El nombre de usuario es obligatorio.");
        }
        if (contrasena == null || contrasena.isBlank()) {
            throw new IllegalArgumentException("La contrasena es obligatoria.");
        }
        if (rol == null) {
            throw new IllegalArgumentException("El rol es obligatorio.");
        }
        this.nombreUsuario = nombreUsuario;
        this.contrasena = contrasena;
        this.rol = rol;
        this.activo = true;
    }

    /** Devuelve true si la contraseña coincide y el usuario está activo. */
    public boolean autenticar(String contrasenaIngresada) {
        return activo && contrasena.equals(contrasenaIngresada);
    }

    public String getNombreUsuario() { return nombreUsuario; }
    public Rol getRol() { return rol; }
    public boolean isActivo() { return activo; }

    /** Asignar o cambiar permisos = cambiar el rol. */
    public void setRol(Rol rol) {
        if (rol == null) {
            throw new IllegalArgumentException("El rol es obligatorio.");
        }
        this.rol = rol;
    }

    /** Revocar acceso = desactivar al usuario. */
    public void setActivo(boolean activo) { this.activo = activo; }

    @Override
    public String toString() {
        return nombreUsuario + " [" + rol + "] " + (activo ? "activo" : "REVOCADO");
    }
}
