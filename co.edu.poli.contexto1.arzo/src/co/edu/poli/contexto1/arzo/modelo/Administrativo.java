package co.edu.poli.contexto1.arzo.modelo;

/**
 * Subclase de Personal que representa un administrativo.
 * Sobreescribe autorizarTurno() con validación administrativa.
 */
public class Administrativo extends Personal {
    private static final long serialVersionUID = 9L;

    private String cargo;
    private String dependencia;

    /**
     * Constructor de Administrativo.
     * @param ID          Identificador único.
     * @param nombre      Nombre del administrativo.
     * @param cargo       Cargo que ocupa.
     */
    public Administrativo(String ID, String nombre, String cargo) {
        super(ID, nombre, "ADMINISTRATIVO");
        this.cargo = cargo;
        this.dependencia = "";
    }

    public String getCargo() { return cargo; }
    public void setCargo(String cargo) { this.cargo = cargo; }
    public String getDependencia() { return dependencia; }
    public void setDependencia(String dependencia) { this.dependencia = dependencia; }

    /**
     * {@inheritDoc}
     * Autoriza según validación administrativa del cargo.
     */
    @Override
    public String autorizarTurno() {
        return "Administrativo " + getNombre() + " [Cargo: " + cargo
             + "] autoriza el turno según validación administrativa.";
    }

    @Override
    public String toString() {
        return "Administrativo{ID='" + getID() + "', nombre='" + getNombre()
             + "', cargo='" + cargo + "'}";
    }
}