package ec.espol.edu.model;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

/**
 * Representa un registro de actividad física realizada por el usuario.
 */
public class ActividadFisica {
    private LocalDate fecha;
    private int duracionMinutos;
    private String horarioDia, tipoActividad;
    
    public ActividadFisica (LocalDate fecha, String tipoActividad, int duracionMinutos, String horarioDia){
        this.fecha = fecha;
        this.tipoActividad = tipoActividad;
        this.duracionMinutos = duracionMinutos;
        this.horarioDia = horarioDia;
    }

    // Getters y Setters
    public LocalDate getFecha() { return fecha; }
    public void setFecha (LocalDate fecha) { this.fecha = fecha; }

    public String getTipoActividad() { return tipoActividad; }
    public void setTipoActividad (String tipoActividad) { this.tipoActividad = tipoActividad; }

    public int getDuracionMinutos() { return duracionMinutos; }
    public void setDuracionMinutos (int duracionMinutos) { this.duracionMinutos = duracionMinutos; }

    public String getHorarioDia() { return horarioDia; }
    public void setHorarioDia (String horarioDia) { this.horarioDia = horarioDia; }

    public String toStringResumen() {
        DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        return fecha.format(formato) + " | " + tipoActividad + " | " + duracionMinutos + " min | " + horarioDia;
    }
}
