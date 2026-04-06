package co.edu.poli.contexto1.arzo.modelo;

/**
 * Subclase de Personal que representa un instructor de simuladores.
 * Sobreescribe autorizarTurno() según especialidad y nivel.
 */
public class Instructor extends Personal {
    private static final long serialVersionUID = 8L;

    private String especialidad;
    private String nivel;

    /**
     * Constructor de Instructor.
     * @param ID          Identificador único.
     * @param nombre      Nombre del instructor.
     * @param especialidad Especialidad del instructor.
     */
    public Instructor(String ID, String nombre, String especialidad) {
        super(ID, nombre, "INSTRUCTOR");
        this.especialidad = especialidad;
        this.nivel = "BASICO";
    }

    public String getEspecialidad() { return especialidad; }
    public void setEspecialidad(String especialidad) { this.especialidad = especialidad; }
    public String getNivel() { return nivel; }
    public void setNivel(String nivel) { this.nivel = nivel; }

    /**
     * {@inheritDoc}
     * La autorización depende de la especialidad y nivel del instructor.
     */
    @Override
    public String autorizarTurno() {
        return "Instructor " + getNombre() + " [" + especialidad + " - Nivel: " + nivel
             + "] autoriza el turno.";
    }

    @Override
    public String toString() {
        return "Instructor{ID='" + getID() + "', nombre='" + getNombre()
             + "', especialidad='" + especialidad + "', nivel='" + nivel + "'}";
    }
}