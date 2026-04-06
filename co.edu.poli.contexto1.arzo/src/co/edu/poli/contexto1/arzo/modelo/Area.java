package co.edu.poli.contexto1.arzo.modelo;

import java.io.Serializable;

/**
 * Representa un área dentro de la empresa con personal asignado.
 */
public class Area implements Serializable {
    private static final long serialVersionUID = 4L;

    private String nombre;
    private String codigo;
    private String descripcion;
    private Personal[] personal;

    /**
     * Constructor de Area.
     * @param codigo Código del área.
     * @param nombre Nombre del área.
     */
    public Area(String codigo, String nombre) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.descripcion = "";
        this.personal = new Personal[0];
    }

    public String getCodigo() { return codigo; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }
    public Personal[] getPersonal() { return personal; }
    public void setPersonal(Personal[] personal) { this.personal = personal; }

    @Override
    public String toString() {
        return "Area{codigo='" + codigo + "', nombre='" + nombre + "'}";
    }
}