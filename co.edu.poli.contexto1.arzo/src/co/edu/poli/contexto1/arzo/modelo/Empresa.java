package co.edu.poli.contexto1.arzo.modelo;

import java.io.Serializable;

/**
 * Representa una empresa que administra simuladores.
 */
public class Empresa implements Serializable {
    private static final long serialVersionUID = 2L;

    private String nombre;
    private String nit;
    private String razonSocial;
    private String antiguedad;
    private String actividadEconomica;

    /**
     * Constructor de Empresa.
     * @param nit    NIT de la empresa.
     * @param nombre Nombre de la empresa.
     */
    public Empresa(String nit, String nombre) {
        this.nit = nit;
        this.nombre = nombre;
        this.razonSocial = "";
        this.antiguedad = "";
        this.actividadEconomica = "";
    }

    public String getNit() { return nit; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getRazonSocial() { return razonSocial; }
    public void setRazonSocial(String razonSocial) { this.razonSocial = razonSocial; }
    public String getAntiguedad() { return antiguedad; }
    public void setAntiguedad(String antiguedad) { this.antiguedad = antiguedad; }
    public String getActividadEconomica() { return actividadEconomica; }
    public void setActividadEconomica(String a) { this.actividadEconomica = a; }

    /**
     * Administra los simuladores asignados a la empresa.
     * @return mensaje de administración.
     */
    public String administrarSimuladores() {
        return "Empresa " + nombre + " administrando simuladores.";
    }

    @Override
    public String toString() {
        return "Empresa{nit='" + nit + "', nombre='" + nombre + "'}";
    }
}