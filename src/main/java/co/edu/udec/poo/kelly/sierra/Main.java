package co.edu.udec.poo.kelly.sierra;

import co.edu.udec.poo.kelly.sierra.domain.model.Holding;
import co.edu.udec.poo.kelly.sierra.domain.model.Rol;
import co.edu.udec.poo.kelly.sierra.ui.ConsolaUI;

/** Clase principal: crea el holding, los usuarios iniciales y arranca la interfaz de consola. */
public class Main {
    public static void main(String[] args) {
        Holding holding = new Holding("Grupo Empresarial");

        // Usuarios iniciales para poder entrar al sistema
        holding.registrarUsuario("admin", "admin123", Rol.ADMINISTRADOR);
        holding.registrarUsuario("vendedor", "vendedor123", Rol.VENDEDOR);
        holding.registrarUsuario("asesor", "asesor123", Rol.ASESOR);

        new ConsolaUI(holding).iniciar();
    }
}
