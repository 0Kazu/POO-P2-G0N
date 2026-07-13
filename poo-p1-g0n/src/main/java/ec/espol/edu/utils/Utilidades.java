package ec.espol.edu.utils;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

import ec.espol.edu.controller.SistemaControlador;
import ec.espol.edu.model.Medicamento;
import ec.espol.edu.model.Perfil;

public class Utilidades {
    
    private Utilidades() {}

    public static void mostrarMensajeError (Scanner scanner){
        System.out.print("\nOpción inválida. Presione ENTER para intentar de nuevo... ");
        scanner.nextLine();
    }

    public static void imprimirCabecera(String tituloModulo, SistemaControlador sistema) {
        System.out.println("\n======================================================================");
        if (sistema != null && !tituloModulo.isEmpty()) {
            System.out.println("   SISTEMA DE CONTROL DE MEDICAMENTOS - Perfil: " + sistema.getPerfilActual().getNombre());
            System.out.println("======================================================================");
            System.out.println("[" + tituloModulo + "]\n");
        } else if (sistema != null && tituloModulo.isEmpty()) {
            System.out.println("   SISTEMA DE CONTROL DE MEDICAMENTOS - Perfil: " + sistema.getPerfilActual().getNombre());
            System.out.println("======================================================================");
        }
        else {
            System.out.println("   SISTEMA DE CONTROL DE MEDICAMENTOS (Versión 1.0)");
            System.out.println("======================================================================\n");
        }
    }

    public static void mostrarRegresarMenu (Scanner scanner){
        System.out.println("\n======================================================================");
        System.out.print("Presione ENTER para regresar al Menú Principal... ");
        scanner.nextLine();
    }

    public static void mostrarMedicamentoSeleccionado (Medicamento medicamento){
        System.out.println("Medicamento seleccionado: " + medicamento.getNombre() + "(Dosis: " + medicamento.getDosis() + ")");
    }

    public static String formatearDiasEspecificos (String diasInput) {
        String[] diasArray = diasInput.split(",");
        StringBuilder diasFormateados = new StringBuilder();
        
        for (int i = 0; i < diasArray.length; i++) {
            String diaAbrev = diasArray[i].trim().toLowerCase();
            String diaCompleto = "";
            
            switch (diaAbrev) {
                case "l": diaCompleto = "Lunes"; break;
                case "ma": diaCompleto = "Martes"; break;
                case "mi": diaCompleto = "Miércoles"; break;
                case "j": diaCompleto = "Jueves"; break;
                case "v": diaCompleto = "Viernes"; break;
                case "s": diaCompleto = "Sábado"; break;
                case "d": diaCompleto = "Domingo"; break;
                default: diaCompleto = diasArray[i].trim();
            }
            
            diasFormateados.append(diaCompleto);
            
            if (i < diasArray.length - 2) {
                diasFormateados.append(", ");
            } else if (i == diasArray.length - 2) {
                diasFormateados.append(" y ");
            }
        }
        return diasFormateados.toString();
    }

    public static void listarMedicamentos (Perfil perfil, boolean mostrarEstadisticas){
        if (perfil.getMedicamentos().isEmpty()) {
            System.out.println("No hay medicamentos registrados.");
        } else {
            System.out.println("Se encontraron " + perfil.getMedicamentos().size() + " medicamentos activos.\n");
            System.out.println("----------------------------------------------------------------------");
            System.out.println("ID    | NOMBRE          | PRESENTACIÓN  | FRECUENCIA    | STOCK/CANT.");
            System.out.println("----------------------------------------------------------------------");
            
            int alertas = 0;
            int tomasHoy = 0;
            String fechaHoy = LocalDate.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy"));

            for (Medicamento med : perfil.getMedicamentos()) {
                System.out.printf("%-5s | %-15s | %-13s | %-13s | %d unidades\n", 
                    med.getCodigo(), med.getNombre(), med.getPresentacion(), med.getFrecuencia(), med.getCantidadInventario());
                
                if (med.necesitaAlerta()) { alertas++; }

                for (String registro : med.getHistorialTomas()) {
                    if (registro.contains(fechaHoy)) { tomasHoy++; }
                }
            }
            System.out.println("----------------------------------------------------------------------\n");
            
            if (mostrarEstadisticas){
                System.out.println("Estadísticas rápidas:");
                System.out.println("-> Total de dosis administradas hoy: " + tomasHoy);
                
                if (alertas == 0) {
                    System.out.println("-> Alertas: Ningún medicamento está próximo a agotarse.");
                } else {
                    System.out.println("-> Alertas: ¡Tiene " + alertas + " medicamento(s) por agotarse!");
                }
            }
        }
    }
}
