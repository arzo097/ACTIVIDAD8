package co.edu.poli.contexto1.arzo.modelo;

import java.io.Serializable;

/**
 * Clase abstracta que representa al personal del sistema.
 * Supersuperclase de Instructor y Administrativo.
 */
public abstract class Personal implements Serializable {
    private static final long serialVersionUID = 6L;

    private String nombre;
    private String ID;
    private Area area;
    private Disponibilidad disponibilidad;
    private String tecnico;
    private String tipo;
    /** Contador estático del total de personal creado. */
    private static int totalPersonal = 0;

    /**
     * Constructor de Personal.
     * @param ID     Identificador único.
     * @param nombre Nombre del personal.
     * @param tipo   Tipo de personal.
     */
    public Personal(String ID, String nombre, String tipo) {
        this.ID = ID;
        this.nombre = nombre;
        this.tipo = tipo;
        this.tecnico = "";
        totalPersonal++;
    }

    public String getID() { return ID; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getTipo() { return tipo; }
    public void setTipo(String tipo) { this.tipo = tipo; }
    public Area getArea() { return area; }
    public void setArea(Area area) { this.area = area; }
    public Disponibilidad getDisponibilidad() { return disponibilidad; }
    public void setDisponibilidad(Disponibilidad d) { this.disponibilidad = d; }
    public String getTecnico() { return tecnico; }
    public void setTecnico(String tecnico) { this.tecnico = tecnico; }

    /** @return total de personal creado. */
    public static int getTotalPersonal() { return totalPersonal; }

    /**
     * Autoriza un turno sin motivo específico.
     * @return mensaje de autorización.
     */
    public String autorizarTurno() {
        return "Personal " + nombre + " autoriza el turno.";
    }

    /**
     * Autoriza un turno con motivo específico. Sobrecarga de autorizarTurno().
     * @param motivo Motivo de la autorización.
     * @return mensaje de autorización con motivo.
     */
    protected String autorizarTurno(String motivo) {
        return "Personal " + nombre + " autoriza el turno. Motivo: " + motivo;
    }

    @Override
    public String toString() {
        return "Personal{ID='" + ID + "', nombre='" + nombre + "', tipo='" + tipo + "'}";
    }
}