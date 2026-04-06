package co.edu.poli.contexto1.arzo.vista;

import co.edu.poli.contexto1.arzo.modelo.*;
import co.edu.poli.contexto1.arzo.servicios.ImplementacionOperacionCRUD;
import co.edu.poli.contexto1.arzo.servicios.InstructorSenior;
import java.util.Scanner;

/**
 * Clase principal con menú interactivo por consola.
 * Gestiona turnos de uso de simuladores de gravedad artificial.
 */
public class Principal {

    static final String ARCHIVO = "turnos.dat";
    static ImplementacionOperacionCRUD crud = new ImplementacionOperacionCRUD();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        // ── Demostración actividad 5 ──────────────────────────
        System.out.println("=== SOBREESCRITURA Y SOBRECARGA ===");
        Personal inst = new Instructor("I01", "Carlos Ruiz", "Gravedad");
        Personal admin = new Administrativo("A01", "Laura Mora", "Coordinadora");
        InstructorSenior senior = new InstructorSenior("IS01", "Pedro Leal", "Cuántica", "CERT-2024");

        // Sobreescritura de autorizarTurno()
        System.out.println(inst.autorizarTurno());
        System.out.println(admin.autorizarTurno());
        System.out.println(senior.autorizarTurno());

        // Sobrecarga: autorizarTurno(motivo) — método protegido llamado desde subclase
        System.out.println("\n=== SOBRECARGA autorizarTurno(motivo) ===");
        System.out.println(inst.autorizarTurno());

        // Atributo estático: todos los objetos Personal comparten totalPersonal
        System.out.println("\n=== ATRIBUTO ESTÁTICO totalPersonal ===");
        System.out.println("Total personal creado: " + Personal.getTotalPersonal());
        System.out.println("Verificado desde inst:   " + Personal.getTotalPersonal());
        System.out.println("Verificado desde admin:  " + Personal.getTotalPersonal());
        System.out.println("Verificado desde senior: " + Personal.getTotalPersonal());

        // Creación y presentación de objetos Turno
        System.out.println("\n=== OBJETOS TURNO ===");
        Turno t1 = new Turno("T-001", "2026-03-10", "08:00");
        t1.setUsuario(new Usuario("U01", "Ana Torres", "25"));
        t1.setInstructor(inst);
        t1.setAutorizado(true);
        System.out.println(t1.consultarEstado());

        Turno t2 = new Turno("T-002", "2026-03-10", "10:00");
        t2.setUsuario(new Usuario("U02", "Juan Perez", "30"));
        t2.setInstructor(admin);
        System.out.println(t2.consultarEstado());

        System.out.println("Total turnos creados (static): " + Turno.getTotalTurnos());
        System.out.println("Código senior generado: " + InstructorSenior.generarCodigoSenior());
        System.out.println();
        // ─────────────────────────────────────────────────────

        // Menú interactivo
        int opcion;
        do {
            mostrarMenu();
            opcion = leerEntero("Seleccione una opción: ");
            switch (opcion) {
                case 1: opcionCrear();              break;
                case 2: crud.listarTodos();         break;
                case 3: opcionConsultar();          break;
                case 4: opcionModificar();          break;
                case 5: opcionEliminar();           break;
                case 6: crud.serializar(ARCHIVO);   break;
                case 7: crud.deserializar(ARCHIVO); break;
                case 8: System.out.println("Saliendo del sistema..."); break;
                default: System.out.println("Opción no válida.");
            }
        } while (opcion != 8);
        sc.close();
    }

    static void mostrarMenu() {
        System.out.println("\n==========================================");
        System.out.println("  SISTEMA DE TURNOS — SIMULADORES");
        System.out.println("==========================================");
        System.out.println("  1. Crear turno");
        System.out.println("  2. Listar todos los turnos");
        System.out.println("  3. Consultar turno por número");
        System.out.println("  4. Modificar turno por número");
        System.out.println("  5. Eliminar turno por número");
        System.out.println("  6. Guardar en archivo (serializar)");
        System.out.println("  7. Cargar desde archivo (deserializar)");
        System.out.println("  8. Salir");
        System.out.println("==========================================");
    }

    static void opcionCrear() {
        String numero = leerTexto("Número de turno: ");
        String fecha  = leerTexto("Fecha (YYYY-MM-DD): ");
        String hora   = leerTexto("Hora (HH:MM): ");
        Turno t = new Turno(numero, fecha, hora);

        String idU  = leerTexto("ID usuario: ");
        String nomU = leerTexto("Nombre usuario: ");
        String edU  = leerTexto("Edad usuario: ");
        t.setUsuario(new Usuario(idU, nomU, edU));

        System.out.println("Tipo instructor: 1) Instructor  2) Administrativo  3) InstructorSenior");
        int tipo = leerEntero("Seleccione: ");
        String idP = leerTexto("ID personal: ");
        String nomP = leerTexto("Nombre personal: ");
        switch (tipo) {
            case 1:
                String esp = leerTexto("Especialidad: ");
                t.setInstructor(new Instructor(idP, nomP, esp));
                break;
            case 2:
                String cargo = leerTexto("Cargo: ");
                t.setInstructor(new Administrativo(idP, nomP, cargo));
                break;
            case 3:
                String esp2 = leerTexto("Especialidad: ");
                String cert = leerTexto("Certificación: ");
                t.setInstructor(new InstructorSenior(idP, nomP, esp2, cert));
                break;
            default:
                System.out.println("Tipo no válido, sin instructor asignado.");
        }
        crud.crear(t);
    }

    static void opcionConsultar() {
        String numero = leerTexto("Número de turno a consultar: ");
        crud.consultar(numero);
    }

    static void opcionModificar() {
        String numero = leerTexto("Número de turno a modificar: ");
        System.out.println("Ingrese los nuevos datos del turno:");
        String fecha = leerTexto("Nueva fecha (YYYY-MM-DD): ");
        String hora  = leerTexto("Nueva hora (HH:MM): ");
        Turno nuevo = new Turno(numero, fecha, hora);
        String idU  = leerTexto("ID usuario: ");
        String nomU = leerTexto("Nombre usuario: ");
        String edU  = leerTexto("Edad usuario: ");
        nuevo.setUsuario(new Usuario(idU, nomU, edU));
        crud.modificar(numero, nuevo);
    }

    static void opcionEliminar() {
        String numero = leerTexto("Número de turno a eliminar: ");
        crud.eliminar(numero);
    }

    static int leerEntero(String mensaje) {
        while (true) {
            try {
                System.out.print(mensaje);
                return Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("  Ingrese un número entero válido.");
            }
        }
    }

    static String leerTexto(String mensaje) {
        System.out.print(mensaje);
        return sc.nextLine().trim();
    }
}