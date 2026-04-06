package co.edu.poli.contexto1.arzo.modelo;

import java.io.Serializable;

/**
 * Representa un simulador de gravedad artificial.
 * Implementa Serializable para persistencia en archivo binario.
 */
public class Simulador implements Serializable {
    private static final long serialVersionUID = 5L;

    private String marca;
    private String estado;
    private String material;
    private String tipo;
    private String ID;
    private int generacion;
    private Empresa empresa;
    private Disponibilidad disponibilidad;
    /** Contador estático del total de simuladores creados. */
    private static int totalSimuladores = 0;

    /**
     * Constructor de Simulador.
     * @param ID    Identificador único.
     * @param marca Marca del simulador.
     * @param tipo  Tipo de simulador.
     */
    public Simulador(String ID, String marca, String tipo) {
        this.ID = ID;
        this.marca = marca;
        this.tipo = tipo;
        this.estado = "APAGADO";
        this.material = "";
        this.generacion = 1;
        totalSimuladores++;
    }

    public String getID() { return ID; }
    public String getMarca() { return marca; }
    public void setMarca(String marca) { this.marca = marca; }
    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }
    public String getMaterial() { return material; }
    public void setMaterial(String material) { this.material = material; }
    public String getTipo() { return tipo; }
    public void setTipo(String tipo) { this.tipo = tipo; }
    public int getGeneracion() { return generacion; }
    public void setGeneracion(int generacion) { this.generacion = generacion; }
    public Empresa getEmpresa() { return empresa; }
    public void setEmpresa(Empresa empresa) { this.empresa = empresa; }
    public Disponibilidad getDisponibilidad() { return disponibilidad; }
    public void setDisponibilidad(Disponibilidad disponibilidad) { this.disponibilidad = disponibilidad; }

    /** @return total de simuladores creados. */
    public static int getTotalSimuladores() { return totalSimuladores; }

    /**
     * Enciende el simulador.
     * @return mensaje de encendido.
     */
    public String encender() {
        this.estado = "ENCENDIDO";
        return "Simulador " + ID + " encendido.";
    }

    /**
     * Apaga el simulador.
     * @return mensaje de apagado.
     */
    public String apagar() {
        this.estado = "APAGADO";
        return "Simulador " + ID + " apagado.";
    }

    @Override
    public String toString() {
        return "Simulador{ID='" + ID + "', marca='" + marca + "', tipo='" + tipo + "', estado='" + estado + "'}";
    }
}