# Holding de Empresas (POO - Unidad 4, Ejercicio 26)

Aplicación Java (Maven) por consola para gestionar un holding: países, áreas de mercado,
empresas, vendedores (jerarquía piramidal), asesores, asesorías y usuarios con roles.

- **Estudiante:** Kelly Sierra — Universidad de Cartagena, Ingeniería de Software, Grupo A1
- **Asignatura:** Programación Orientada a Objetos
- **Java:** 21 o superior (probado con JDK 26) | **Build:** Maven

## Estructura
- `co.edu.udec.poo.kelly.sierra.Main`: clase principal.
- `...domain.model`: clases del dominio (equivalentes al diagrama de clases).
- `...ui`: interfaz de consola (`ConsolaUI`), lectura de datos (`Entrada`) y datos de prueba (`DatosEjemplo`).

## Cómo ejecutar
Abrir el proyecto en IntelliJ IDEA y ejecutar `Main`.

Usuarios iniciales: `admin / admin123` (ADMINISTRADOR), `vendedor / vendedor123`, `asesor / asesor123`.
Con el administrador, opción 4 del menú carga datos de ejemplo.

## Reglas implementadas
- Un vendedor trabaja para una sola empresa y solo puede reclutar vendedores de su misma empresa (se guarda la fecha).
- Una empresa tiene una sede (ciudad + país) y puede operar en varios países, incluso sin operar en el país de la sede.
- Un asesor cubre varias áreas; una asesoría (asesor-empresa-área) guarda la fecha de inicio y exige que el asesor cubra esa área.
- Roles: ADMINISTRADOR (todo), VENDEDOR (reclutar y consultar), ASESOR (registrar asesorías y consultar).
