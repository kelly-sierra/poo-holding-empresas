package co.edu.udec.poo.kelly.sierra.ui;

import co.edu.udec.poo.kelly.sierra.domain.model.*;

import java.time.LocalDate;

/** Carga datos de prueba para poder demostrar el sistema rápidamente. */
public class DatosEjemplo {

    public static void cargar(Holding holding) {
        // Países
        Pais colombia = holding.registrarPais("Colombia", 363000, 52000000L, "Bogota");
        Pais espana = holding.registrarPais("Espana", 1580000, 48000000L, "Madrid");
        Pais panama = holding.registrarPais("Panama", 83000, 4400000L, "Ciudad de Panama");

        // Áreas
        Area tecnologia = holding.registrarArea("Tecnologia", "Software, hardware y servicios digitales");
        Area comercio = holding.registrarArea("Comercio minorista", "Venta de productos al consumidor final");
        Area logistica = holding.registrarArea("Logistica", "Transporte, almacenamiento y distribucion");
        Area finanzas = holding.registrarArea("Finanzas", "Servicios financieros y contables");

        // Empresas (TecnoCaribe tiene sede en Panama pero NO opera alli: caso fiscal)
        Empresa tecno = holding.registrarEmpresa("TecnoCaribe S.A.", LocalDate.of(2018, 3, 15),
                12500000, "Ciudad de Panama", panama);
        tecno.agregarPaisOperacion(colombia);
        tecno.agregarPaisOperacion(espana);
        tecno.agregarArea(tecnologia);
        tecno.agregarArea(logistica);

        Empresa andino = holding.registrarEmpresa("ComercioAndino Ltda.", LocalDate.of(2020, 7, 1),
                8300000, "Bogota", colombia);
        andino.agregarPaisOperacion(colombia);
        andino.agregarArea(comercio);
        andino.agregarArea(finanzas);

        // Vendedores (jerarquia piramidal)
        Vendedor v1 = holding.registrarVendedor("V001", "Laura Gomez", "Calle 10 #5-20", tecno, null, null);
        Vendedor v2 = holding.registrarVendedor("V002", "Carlos Perez", "Carrera 8 #12-30", tecno, v1,
                LocalDate.of(2023, 2, 10));
        holding.registrarVendedor("V003", "Marta Diaz", "Avenida 4 #7-15", tecno, v1,
                LocalDate.of(2023, 5, 20));
        holding.registrarVendedor("V004", "Juan Rios", "Calle 22 #9-41", tecno, v2,
                LocalDate.of(2024, 1, 15));
        Vendedor v5 = holding.registrarVendedor("V005", "Sofia Mora", "Carrera 15 #30-12", andino, null, null);
        holding.registrarVendedor("V006", "Pedro Ruiz", "Calle 50 #20-10", andino, v5,
                LocalDate.of(2024, 6, 1));

        // Asesores y sus áreas
        Asesor a1 = holding.registrarAsesor("A001", "Ana Torres", "Calle 70 #3-25", "Ingeniera Industrial");
        a1.agregarArea(tecnologia);
        a1.agregarArea(logistica);
        Asesor a2 = holding.registrarAsesor("A002", "Luis Herrera", "Carrera 30 #45-18", "Contador Publico");
        a2.agregarArea(finanzas);
        a2.agregarArea(comercio);

        // Asesorías (contratos)
        holding.registrarAsesoria(a1, tecno, tecnologia, LocalDate.of(2022, 1, 10));
        holding.registrarAsesoria(a1, tecno, logistica, LocalDate.of(2022, 6, 1));
        holding.registrarAsesoria(a2, andino, finanzas, LocalDate.of(2021, 9, 1));
    }
}
