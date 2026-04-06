package co.edu.poli.contexto1.arzo.servicios;

import co.edu.poli.contexto1.arzo.modelo.Turno;
import java.io.*;

/**
 * Implementación del CRUD de turnos con arreglo dinámico
 * y persistencia mediante serialización binaria.
 */
public class ImplementacionOperacionCRUD implements OperacionCRUD {

    /** Arreglo dinámico de turnos. Tamaño inicial: 2. */
    private Turno[] turnos;
    /** Capacidad actual del arreglo. */
    private int capacidad;

    /**
     * Constructor que inicializa el arreglo con capacidad 2.
     */
    public ImplementacionOperacionCRUD() {
        this.capacidad = 2;
        this.turnos = new Turno[capacidad];
    }

    /**
     * {@inheritDoc}
     * Inserta en el primer null de izquierda a derecha.
     * Si está lleno, expande el arreglo en una posición.
     */
    @Override
    public void crear(Turno turno) {
        if (turno == null) {
            System.out.println("  [CREAR] Error: el turno no puede ser null.");
            return;
        }
        for (Turno t : turnos) {
            if (t != null && t.getNumerodeTurno().equals(turno.getNumerodeTurno())) {
                System.out.println("  [CREAR] Error: ya existe el turno '"
                                 + turno.getNumerodeTurno() + "'.");
                return;
            }
        }
        for (int i = 0; i < turnos.length; i++) {
            if (turnos[i] == null) {
                turnos[i] = turno;
                System.out.println("  [CREAR] Turno '" + turno.getNumerodeTurno()
                                 + "' insertado en posición " + i + ".");
                return;
            }
        }
        capacidad++;
        Turno[] nuevo = new Turno[capacidad];
        for (int i = 0; i < turnos.length; i++) nuevo[i] = turnos[i];
        nuevo[capacidad - 1] = turno;
        turnos = nuevo;
        System.out.println("  [CREAR] Arreglo expandido a " + capacidad
                         + ". Turno '" + turno.getNumerodeTurno()
                         + "' insertado en posición " + (capacidad - 1) + ".");
    }

    /** {@inheritDoc} */
    @Override
    public Turno consultar(String numerodeTurno) {
        if (numerodeTurno == null || numerodeTurno.isEmpty()) {
            System.out.println("  [CONSULTAR] Error: número de turno vacío.");
            return null;
        }
        for (Turno t : turnos) {
            if (t != null && t.getNumerodeTurno().equals(numerodeTurno)) {
                System.out.println("  [CONSULTAR] Encontrado → " + t.consultarEstado());
                return t;
            }
        }
        System.out.println("  [CONSULTAR] No se encontró el turno '" + numerodeTurno + "'.");
        return null;
    }

    /** {@inheritDoc} */
    @Override
    public boolean modificar(String numerodeTurno, Turno nuevoTurno) {
        if (numerodeTurno == null || nuevoTurno == null) {
            System.out.println("  [MODIFICAR] Error: parámetro nulo.");
            return false;
        }
        for (int i = 0; i < turnos.length; i++) {
            if (turnos[i] != null && turnos[i].getNumerodeTurno().equals(numerodeTurno)) {
                turnos[i] = nuevoTurno;
                System.out.println("  [MODIFICAR] Turno '" + numerodeTurno + "' actualizado.");
                return true;
            }
        }
        System.out.println("  [MODIFICAR] No se encontró el turno '" + numerodeTurno + "'.");
        return false;
    }

    /** {@inheritDoc} */
    @Override
    public boolean eliminar(String numerodeTurno) {
        if (numerodeTurno == null || numerodeTurno.isEmpty()) {
            System.out.println("  [ELIMINAR] Error: número de turno vacío.");
            return false;
        }
        for (int i = 0; i < turnos.length; i++) {
            if (turnos[i] != null && turnos[i].getNumerodeTurno().equals(numerodeTurno)) {
                System.out.println("  [ELIMINAR] Turno '" + turnos[i].getNumerodeTurno() + "' eliminado.");
                turnos[i] = null;
                return true;
            }
        }
        System.out.println("  [ELIMINAR] No se encontró el turno '" + numerodeTurno + "'.");
        return false;
    }

    /** {@inheritDoc} */
    @Override
    public void listarTodos() {
        System.out.println("  [LISTAR] Capacidad del arreglo: " + turnos.length);
        boolean hay = false;
        for (int i = 0; i < turnos.length; i++) {
            if (turnos[i] != null) {
                System.out.println("  [" + i + "] " + turnos[i].consultarEstado());
                hay = true;
            } else {
                System.out.println("  [" + i + "] (vacío)");
            }
        }
        if (!hay) System.out.println("  No hay turnos registrados.");
    }

    /** {@inheritDoc} */
    @Override
    public void serializar(String nombreArchivo) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(nombreArchivo))) {
            oos.writeObject(turnos);
            System.out.println("  [ARCHIVO] Datos guardados en: " + nombreArchivo);
        } catch (IOException e) {
            System.out.println("  [ARCHIVO] Error al guardar: " + e.getMessage());
        }
    }

    /** {@inheritDoc} */
    @Override
    public void deserializar(String nombreArchivo) {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(nombreArchivo))) {
            turnos = (Turno[]) ois.readObject();
            capacidad = turnos.length;
            System.out.println("  [ARCHIVO] Datos cargados desde: " + nombreArchivo);
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("  [ARCHIVO] Error al cargar: " + e.getMessage());
        }
    }
}