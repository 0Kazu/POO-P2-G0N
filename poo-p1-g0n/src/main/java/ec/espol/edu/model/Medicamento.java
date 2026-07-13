package ec.espol.edu.model;

import java.time.LocalTime;
import java.util.ArrayList;


/** Representa a la medicina en particular, con
 * sus respectivos atributos
 */
public class Medicamento extends Entidad {
    private static int contador = 1;

    private String nombre;
    private int stock;

    private String presentacion; 
    private String frecuencia; 
    private String frecuenciaDia; 
    
    private ArrayList<LocalTime> horasToma; 
    private String dosis;
    private int umbralAlerta;
    
    private ArrayList<String> historialTomas;
    private ArrayList<String> historialRecargas;

    /**
     * Constructor para inicializar una nueva medicina.
     * @param nombre El nombre del medicamento.
     * @param stock La cantidad inicial en inventario.
     * @param presentacion Tipo de empaque (ej. Pastilla, Jarabe).
     * @param frecuencia Cada cuánto se toma en días/semanas.
     * @param frecuenciaDia Cuántas veces al día.
     * @param dosis Cantidad por toma.
     */
    public Medicamento (String nombre, int stock, String presentacion, String frecuencia, String frecuenciaDia, String dosis) {
        
        // Usamos el atributo 'codigo' heredado de la clase Entidad.
        // Asignamos un código para facilitar la selección de objetos
        this.codigo = "MED-" + contador; 
        contador++;
        
        this.nombre = nombre;
        this.stock = stock;
        this.presentacion = presentacion;
        this.frecuencia = frecuencia;
        this.frecuenciaDia = frecuenciaDia;
        this.dosis = dosis;
        
        this.horasToma = new ArrayList<>();
        this.umbralAlerta = 0;

        this.historialTomas = new ArrayList<>();
        this.historialRecargas = new ArrayList<>();
    }

    // Métodos
    public void registrarToma(String fecha, String hora) {
        if (this.stock > 0) {
            this.stock = this.stock - 1;
            this.historialTomas.add("Toma: " + fecha + " a las " + hora);
        }
    }

    public void registrarRecarga(int unidadesAgregadas, String fechaHoraActual) {
        this.stock = this.stock + unidadesAgregadas; // Sumamos al inventario
        this.historialRecargas.add("Recarga de " + unidadesAgregadas + " unidades el " + fechaHoraActual);
    }

    public boolean necesitaAlerta() {
        if (this.umbralAlerta > 0 && this.stock <= this.umbralAlerta) {
            return true;
        }
        return false;
    }

    // Getters y Setters
    public String getNombre() { return nombre; }
    public void setNombre (String nombre) { this.nombre = nombre; }

    public int getCantidadInventario() { return stock; }
    public void setCantidadInventario (int cantidadInventario) { this.stock = cantidadInventario; }

    public String getPresentacion() { return presentacion; }
    public void setPresentacion (String presentacion) { this.presentacion = presentacion; }

    public String getFrecuencia() { return frecuencia; }
    public void setFrecuencia (String frecuencia) { this.frecuencia = frecuencia; }

    public String getFrecuenciaDia() { return frecuenciaDia; }
    public void setFrecuenciaDia (String frecuenciaDia) { this.frecuenciaDia = frecuenciaDia; }

    public ArrayList<LocalTime> getHorasToma() { return horasToma; }
    public void setHorasToma (ArrayList<LocalTime> horasToma) { this.horasToma = horasToma; }

    public String getDosis() { return dosis; }
    public void setDosis (String dosis) { this.dosis = dosis; }

    public int getUmbralAlerta() { return umbralAlerta; }
    public void setUmbralAlerta (int umbralAlerta) { this.umbralAlerta = umbralAlerta; }

    public ArrayList<String> getHistorialTomas() { return historialTomas; }
    public void setHistorialTomas(String hora, String fecha) { 
        historialTomas.add(hora + " en " + fecha);
    }

    // Override obligatorio de Entidad
    @Override
    public String toStringResumen() {
        return codigo + " | " + nombre + " | " + presentacion + " | " + stock + " unidades";
    }
}
