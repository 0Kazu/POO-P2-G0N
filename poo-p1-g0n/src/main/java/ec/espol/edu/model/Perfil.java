package ec.espol.edu.model;

import java.util.ArrayList;

/** Representa el perfil de un usuario o miembro de la familia
 * dentro del sistema. Esta clase contiene la información personal
 * como medicamentos. citas, actividades y notas.
 */
public class Perfil
{
    private static int contador = 1;

    private String nombreUsuario, relacion, email, idPerfil;

    private ArrayList<Medicamento> medicamentos;
    private ArrayList<Medico> medicos;
    private ArrayList<Cita> citas;
    private ArrayList<ActividadFisica> actividades;
    private ArrayList<NotaSalud> notas;
    

    public Perfil (String nombreUsuario, String relacion, String email){
        this.idPerfil = "P-" + contador;
        contador++;

        this.nombreUsuario = nombreUsuario;
        this.relacion = relacion;
        this.email = email;

        this.medicamentos = new ArrayList<>();
        this.medicos = new ArrayList<>();
        this.citas = new ArrayList<>();
        this.actividades = new ArrayList<>();
        this.notas = new ArrayList<>();
        
    }

    // Getters y Setters
    // Id perfil
    public String getIdPerfil() { return idPerfil; }
    
    // Nombre usuario
    public String getNombre() { return nombreUsuario; }
    public void setNombre(String nombre) { this.nombreUsuario = nombre; }

    // Relacion
    public String getRelacion() { return relacion; }
    public void setRelacion(String relacion) { this.relacion = relacion; }

    // Email
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    // Getters de ArrayLists
    public ArrayList<Medicamento> getMedicamentos() { return medicamentos; }
    public ArrayList<Medico> getMedicos() { return medicos; }
    public ArrayList<Cita> getCitas() { return citas; }
    public ArrayList<ActividadFisica> getActividades() { return actividades; }
    public ArrayList<NotaSalud> getNotas() { return notas; }
    
}
