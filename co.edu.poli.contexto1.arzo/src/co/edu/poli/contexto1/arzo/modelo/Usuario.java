package co.edu.poli.contexto1.arzo.modelo;

import java.io.Serializable;

/**
 * Representa un usuario del sistema de turnos de simuladores.
 */
public class Usuario implements Serializable {
    private static final long serialVersionUID = 3L;

    private String nombreUsuario;
    private String ID;
    private String edad;
    private String razonSocial;
    private String antiguedad;
    private int eduInt;
    private double peso;
    private double estatura;
    /** Contador estático del total de usuarios creados. */
    private static int totalUsuarios = 0;

    /**
     * Constructor de Usuario.
     * @param ID     Identificador único.
     * @param nombre Nombre del usuario.
     * @param edad   Edad del usuario.
     */
    public Usuario(String ID, String nombre, String edad) {
        this.ID = ID;
        this.nombreUsuario = nombre;
        this.edad = edad;
        totalUsuarios++;
    }

    public String getID() { return ID; }
    public String getNombreUsuario() { return nombreUsuario; }
    public void setNombreUsuario(String nombreUsuario) { this.nombreUsuario = nombreUsuario; }
    public String getEdad() { return edad; }
    public void setEdad(String edad) { this.edad = edad; }
    public double getPeso() { return peso; }
    public void setPeso(double peso) { this.peso = peso; }
    public double getEstatura() { return estatura; }
    public void setEstatura(double estatura) { this.estatura = estatura; }

    /** @return total de usuarios creados. */
    public static int getTotalUsuarios() { return totalUsuarios; }

    /**
     * Calcula el índice de masa corporal del usuario.
     * @return IMC calculado.
     */
    public double calcularIMC() {
        if (estatura == 0) return 0;
        return peso / (estatura * estatura);
    }

    @Override
    public String toString() {
        return "Usuario{ID='" + ID + "', nombre='" + nombreUsuario + "', edad='" + edad + "'}";
    }
}