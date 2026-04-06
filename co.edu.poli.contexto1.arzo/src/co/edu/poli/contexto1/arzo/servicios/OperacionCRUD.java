package co.edu.poli.contexto1.arzo.servicios;

import co.edu.poli.contexto1.arzo.modelo.Turno;

/**
 * Interfaz que define las operaciones CRUD y de archivo
 * para la gestión de turnos de simuladores.
 */
public interface OperacionCRUD {

    /**
     * Crea e inserta un turno en el arreglo.
     * @param turno Turno a insertar.
     */
    void crear(Turno turno);

    /**
     * Consulta un turno por su número.
     * @param numerodeTurno Número del turno a buscar.
     * @return El turno encontrado o null.
     */
    Turno consultar(String numerodeTurno);

    /**
     * Modifica un turno existente buscando por número.
     * @param numerodeTurno Número del turno a reemplazar.
     * @param nuevoTurno    Nuevo turno.
     * @return true si fue modificado, false si no se encontró.
     */
    boolean modificar(String numerodeTurno, Turno nuevoTurno);

    /**
     * Elimina un turno por su número.
     * @param numerodeTurno Número del turno a eliminar.
     * @return true si fue eliminado, false si no se encontró.
     */
    boolean eliminar(String numerodeTurno);

    /**
     * Lista todos los turnos registrados.
     */
    void listarTodos();

    /**
     * Serializa y guarda el arreglo en un archivo binario.
     * @param nombreArchivo Ruta del archivo destino.
     */
    void serializar(String nombreArchivo);

    /**
     * Deserializa y carga el arreglo desde un archivo binario.
     * @param nombreArchivo Ruta del archivo origen.
     */
    void deserializar(String nombreArchivo);
}