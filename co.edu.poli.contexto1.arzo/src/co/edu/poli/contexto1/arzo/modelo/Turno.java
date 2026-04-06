package co.edu.poli.contexto1.arzo.modelo;

import java.io.Serializable;

/**
 * Representa un turno de uso de simulador asignado a un usuario.
 * Es la clase central del CRUD.
 */
public class Turno implements Serializable {
    private static final long serialVersionUID = 7L;

    private String fecha;
    private String hora;
    private String numerodeTurno;
    private Area area;
    private Simulador[] simulador;
    private Usuario usuario;
    private Personal instructor;
    private boolean autorizado;
    /** Contador estático del total de turnos creados. */
    private static int totalTurnos = 0;

    /**
     * Constructor de Turno.
     * @param numerodeTurno Número identificador del turno.
     * @param fecha         Fecha del turno.
     * @param hora          Hora del turno.
     */
    public Turno(String numerodeTurno, String fecha, String hora) {
        this.numerodeTurno = numerodeTurno;
        this.fecha = fecha;
        this.hora = hora;
        this.autorizado = false;
        this.simulador = new Simulador[0];
        totalTurnos++;
    }

    public String getNumerodeTurno() { return numerodeTurno; }
    public String getFecha() { return fecha; }
    public void setFecha(String fecha) { this.fecha = fecha; }
    public String getHora() { return hora; }
    public void setHora(String hora) { this.hora = hora; }
    public boolean isAutorizado() { return autorizado; }
    public void setAutorizado(boolean autorizado) { this.autorizado = autorizado; }
    public Area getArea() { return area; }
    public void setArea(Area area) { this.area = area; }
    public Simulador[] getSimulador() { return simulador; }
    public void setSimulador(Simulador[] simulador) { this.simulador = simulador; }
    public Usuario getUsuario() { return usuario; }
    public void setUsuario(Usuario usuario) { this.usuario = usuario; }
    public Personal getInstructor() { return instructor; }
    public void setInstructor(Personal instructor) { this.instructor = instructor; }

    /** @return total de turnos creados. */
    public static int getTotalTurnos() { return totalTurnos; }

    /**
     * Consulta el estado actual del turno.
     * @return estado del turno como cadena.
     */
    public String consultarEstado() {
        return "Turno " + numerodeTurno + " | Fecha: " + fecha
             + " | Hora: " + hora + " | Autorizado: " + autorizado;
    }

    @Override
    public String toString() {
        return "Turno{numero='" + numerodeTurno + "', fecha='" + fecha
             + "', hora='" + hora + "', autorizado=" + autorizado + "}";
    }
}