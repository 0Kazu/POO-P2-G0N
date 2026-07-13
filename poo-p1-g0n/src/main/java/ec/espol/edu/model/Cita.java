package ec.espol.edu.model;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

/**
 * Representa una cita médica programada en el sistema.
 */
public class Cita extends Entidad {
    private static int contador = 1;

    private String titulo;
    private Medico medico;
    private LocalDate fecha;
    private LocalTime hora;

    /**
     * Constructor para programar una nueva cita.
     * @param titulo Motivo de la cita (ej. Consulta General).
     * @param medico Objeto de tipo Medico asignado a la cita.
     * @param fecha Fecha programada para la cita.
     * @param hora Hora programada para la cita.
     */
    public Cita (String titulo, Medico medico, LocalDate fecha, LocalTime hora){
        this.codigo = "C-" + contador;
        contador++;

        this.titulo = titulo;
        this.medico = medico;
        this.fecha = fecha;
        this.hora = hora;
    }

    // Getters y Setters
    public String getTitulo() { return titulo; }
    public void setTitulo (String titulo) { this.titulo = titulo; }

    public Medico getMedico() { return medico; }
    public void setMedico (Medico medico) { this.medico = medico; }

    public LocalDate getFecha() { return fecha; }
    public void setFecha (LocalDate fecha) { this.fecha = fecha; }

    public LocalTime getHora() { return hora; }
    public void setHora (LocalTime hora) { this.hora = hora; }

    @Override
    public String toStringResumen() {
        DateTimeFormatter formatoFecha = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        String fechaTexto = fecha.format(formatoFecha);
        
        return codigo + " | " + titulo + " | " + medico.getNombre() + " | " + fechaTexto + " - " + hora.toString();
    }
}
