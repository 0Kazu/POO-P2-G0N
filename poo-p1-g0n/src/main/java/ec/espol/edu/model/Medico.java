package ec.espol.edu.model;

/**
 * Representa a un médico registrado en el sistema.
 */
public class Medico extends Entidad{
    private static int contador = 1;

    private String nombre, especialidad, telefono, email, direccion;

    /**
     * Constructor para registrar un nuevo médico.
     * @param nombre El nombre completo del médico.
     * @param especialidad La especialidad (ej. Pediatra, Cardiólogo).
     * @param telefono El número de contacto.
     * @param email El correo electrónico del médico.
     * @param direccion La dirección de la consulta médica.
     */
    public Medico (String nombre, String especialidad, String telefono, String email, String direccion){
        this.codigo = "M-" + contador; 
        contador++;

        this.nombre = nombre;
        this.especialidad = especialidad;
        this.telefono = telefono;
        this.email = email;
        this.direccion = direccion;
    }

    // Getters y Setters
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getEspecialidad() { return especialidad; }
    public void setEspecialidad(String especialidad) { this.especialidad = especialidad; }

    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getDireccion() { return direccion; }
    public void setDireccion(String direccion) { this.direccion = direccion; }

    // Override obligatorio de Entidad
    @Override
    public String toStringResumen() {
        return codigo + " | " + nombre + " | " + especialidad + " | " + telefono;
    }
}
