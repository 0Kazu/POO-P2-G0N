package ec.espol.edu.controller;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;

import ec.espol.edu.model.ActividadFisica;
import ec.espol.edu.model.Cita;
import ec.espol.edu.model.Medicamento;
import ec.espol.edu.model.Medico;
import ec.espol.edu.model.NotaSalud;
import ec.espol.edu.model.Perfil;

/**
 * Controlador principal que maneja la ejecución del programa y 
 * almacena la lista global de perfiles.
 */
public class SistemaControlador {
    private ArrayList<Perfil> listaPerfiles;
    private Perfil perfilActual;

    public SistemaControlador() {
        this.listaPerfiles = new ArrayList<>();
        cargarDatosIniciales();
    }

    // Datos iniciales que pide el documento
    private void cargarDatosIniciales() {
        Perfil p1 = new Perfil("Daniel Noboa", "Usuario Principal", "daniel@ejemplo.com");
        
        Medicamento med = new Medicamento("Paracetamol", 30, "Pastilla", "Cada día", "Una vez al día", "1 pastilla");
        med.getHorasToma().add(LocalTime.of(8, 0));
        p1.getMedicamentos().add(med);
        
        ActividadFisica act = new ActividadFisica(LocalDate.now(), "Caminar", 30, "Mañana");
        p1.getActividades().add(act);
        
        Medico doc = new Medico("Dr. Carlos Mendoza", "Pediatría", "+593 98 765 4321", "carlos@med.com", "Centro Médico");
        p1.getMedicos().add(doc);
        
        Cita cita = new Cita("Chequeo Semestral", doc, LocalDate.now().plusDays(5), LocalTime.of(15, 0));
        p1.getCitas().add(cita);
        
        NotaSalud nota = new NotaSalud("Inicio del control médico en el sistema.");
        p1.getNotas().add(nota);
        
        this.listaPerfiles.add(p1);
    }
    
    // Getters y Setters
    public ArrayList<Perfil> getListaPerfiles() {
        return listaPerfiles;
    }

    public void agregarPerfil(Perfil nuevoPerfil) {
        this.listaPerfiles.add(nuevoPerfil);
    }

    public Perfil getPerfilActual() {
        return perfilActual;
    }

    public void setPerfilActual(Perfil perfilActual) {
        this.perfilActual = perfilActual;
    }

    public void crearPerfil(String nombre, String relacion, String email) {
        Perfil nuevo = new Perfil(nombre, relacion, email);
        this.listaPerfiles.add(nuevo);
    }

}
