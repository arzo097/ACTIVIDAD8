package co.edu.poli.contexto1.arzo.modelo;

import java.io.Serializable;

/**
 * Representa la disponibilidad de un simulador o personal.
 */
public class Disponibilidad implements Serializable {
    private static final long serialVersionUID = 1L;

    /** Identificador de la disponibilidad. */
    private String ID;
    /** Indica si está disponible. */
    private boolean disponible;
    /** Motivo de no disponibilidad. */
    private String motivo;
    /** Técnico responsable. */
    private String tecnico;
    /** Fecha de fin de indisponibilidad. */
    private String fechaFin;

    /**
     * Constructor de Disponibilidad.
     * @param ID         Identificador.
     * @param disponible Estado de disponibilidad.
     * @param motivo     Motivo si no está disponible.
     */
    public Disponibilidad(String ID, boolean disponible, String motivo) {
        this.ID = ID;
        this.disponible = disponible;
        this.motivo = motivo;
        this.tecnico = "";
        this.fechaFin = "";
    }

    public String getID() { return ID; }
    public boolean isDisponible() { return disponible; }
    public void setDisponible(boolean disponible) { this.disponible = disponible; }
    public String getMotivo() { return motivo; }
    public void setMotivo(String motivo) { this.motivo = motivo; }
    public String getTecnico() { return tecnico; }
    public void setTecnico(String tecnico) { this.tecnico = tecnico; }
    public String getFechaFin() { return fechaFin; }
    public void setFechaFin(String fechaFin) { this.fechaFin = fechaFin; }

    @Override
    public String toString() {
        return "Disponibilidad{ID='" + ID + "', disponible=" + disponible + ", motivo='" + motivo + "'}";
    }
}