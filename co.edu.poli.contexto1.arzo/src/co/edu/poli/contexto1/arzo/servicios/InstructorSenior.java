package co.edu.poli.contexto1.arzo.servicios;

import co.edu.poli.contexto1.arzo.modelo.Instructor;

/**
 * Subclase final de Instructor. Representa un instructor de nivel senior
 * con certificación adicional.
 */
public class InstructorSenior extends Instructor {
    private static final long serialVersionUID = 10L;

    private String certificacion;

    /**
     * Constructor de InstructorSenior.
     * @param ID           Identificador único.
     * @param nombre       Nombre del instructor senior.
     * @param especialidad Especialidad.
     * @param certificacion Certificación que posee.
     */
    public InstructorSenior(String ID, String nombre, String especialidad, String certificacion) {
        super(ID, nombre, especialidad);
        this.certificacion = certificacion;
        setNivel("SENIOR");
    }

    public String getCertificacion() { return certificacion; }
    public void setCertificacion(String certificacion) { this.certificacion = certificacion; }

    /**
     * Valida si la certificación del instructor es vigente.
     * @return true si la certificación es válida.
     */
    public boolean validarCertificacion() {
        return certificacion != null && !certificacion.isEmpty();
    }

    /**
     * Genera un código único para el instructor senior.
     * @return código generado con prefijo IS-.
     */
    public static String generarCodigoSenior() {
        return "IS-" + System.currentTimeMillis();
    }

    /**
     * {@inheritDoc}
     * La autorización incluye validación de certificación.
     */
    @Override
    public String autorizarTurno() {
        if (validarCertificacion()) {
            return "InstructorSenior " + getNombre() + " [Cert: " + certificacion
                 + "] AUTORIZA el turno con certificación válida.";
        }
        return "InstructorSenior " + getNombre() + " NO puede autorizar: certificación inválida.";
    }

    @Override
    public String toString() {
        return "InstructorSenior{ID='" + getID() + "', nombre='" + getNombre()
             + "', certificacion='" + certificacion + "'}";
    }
}