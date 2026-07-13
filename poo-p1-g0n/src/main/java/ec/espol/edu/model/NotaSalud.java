package ec.espol.edu.model;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Representa una nota de salud o síntoma registrado por el usuario.
*/
public class NotaSalud {
    private LocalDateTime fechaHora;
    private String descripcion;

    /**
     * Constructor de la Nota. 
     * @param descripcion Los síntomas o texto de la nota.
     */
    public NotaSalud(String descripcion) {
        this.fechaHora = LocalDateTime.now(); // Captura el instante exacto automáticamente
        this.descripcion = descripcion;
    }

    // Getters y Setters
    public LocalDateTime getFechaHora() { return fechaHora; }
    public void setFechaHora (LocalDateTime fechaHora) { this.fechaHora = fechaHora; }

    public String getDescripcion() { return descripcion; }
    public void setDescripcion (String descripcion) { this.descripcion = descripcion; }

    public String toStringResumen() {
        DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy - HH:mm");
        return fechaHora.format(formato) + " | " + descripcion;
    }
}
