package ec.espol.edu.view;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

import ec.espol.edu.controller.SistemaControlador;
import ec.espol.edu.model.Cita;
import ec.espol.edu.model.Medico;
import ec.espol.edu.model.Perfil;

public class MenuCitasView {

    public static void mostrar(SistemaControlador sistema, Scanner scanner) {
        boolean regresar = false;

        while (!regresar) {
            Perfil perfil = sistema.getPerfilActual();
            
            System.out.println("\n======================================================================");
            System.out.println("           SISTEMA DE CONTROL DE MEDICAMENTOS (Versión 1.0)");
            System.out.println("======================================================================");
            System.out.println("[Gestión de Citas Médicas]\n");
            
            System.out.println("Listado de citas programadas:\n");
            System.out.println("ID   | TÍTULO DE LA CITA    | MÉDICO ASIGNADO      | FECHA Y HORA");
            System.out.println("----------------------------------------------------------------------");
            
            if (perfil.getCitas().isEmpty()) {
                System.out.println("No hay citas programadas.");
            } else {
                for (Cita c : perfil.getCitas()) {
                    System.out.printf("%-4s | %-20s | %-20s | %s - %s\n", 
                        c.getCodigo(), 
                        c.getTitulo(), 
                        c.getMedico().getNombre(), 
                        c.getFecha().format(DateTimeFormatter.ofPattern("dd/MM/yyyy")),
                        c.getHora().toString());
                }
            }
            System.out.println("----------------------------------------------------------------------\n");
            
            System.out.println("¿Qué acción desea realizar?");
            System.out.println(" [1] Programar una nueva cita");
            System.out.println(" [2] Cancelar/Eliminar una cita futura");
            System.out.println(" [3] Regresar al Menú Principal\n");
            
            System.out.print("> Seleccione una opción (1-3): ");
            String opcion = scanner.nextLine();

            switch (opcion) {
                case "1":
                    programarCita(sistema, scanner);
                    break;
                case "2":
                    cancelarCita(sistema, scanner);
                    break;
                case "3":
                    regresar = true;
                    break;
                default:
                    System.out.print("\nOpción inválida. Presione ENTER para intentar de nuevo... ");
                    scanner.nextLine();
            }
        }
    }

    private static void programarCita(SistemaControlador sistema, Scanner scanner) {
        System.out.println("\n----------------------------------------------------------------------");
        System.out.println("[Gestión de Citas > Programar Nueva Cita]");
        System.out.println("----------------------------------------------------------------------");
        
        Perfil perfil = sistema.getPerfilActual();
        if (perfil.getMedicos().isEmpty()) {
            System.out.println("[!] Debe registrar al menos un médico antes de programar una cita.");
            System.out.print("Presione ENTER para regresar... ");
            scanner.nextLine();
            return;
        }

        System.out.print("1. Título de la cita (ej: Consulta General): ");
        String titulo = scanner.nextLine();
        
        System.out.println("\n2. Seleccione el médico para la cita de la lista disponible:");
        for (int i = 0; i < perfil.getMedicos().size(); i++) {
            Medico m = perfil.getMedicos().get(i);
            System.out.println("   [" + (i + 1) + "] " + m.getNombre() + " (" + m.getEspecialidad() + ")");
        }
        
        int indiceMedico = -1;
        while (indiceMedico < 0 || indiceMedico >= perfil.getMedicos().size()) {
            System.out.print("   Seleccione el número de médico: ");
            try {
                indiceMedico = Integer.parseInt(scanner.nextLine()) - 1;
            } catch (NumberFormatException e) {
                System.out.println("   [!] Número inválido.");
            }
        }
        Medico medicoSeleccionado = perfil.getMedicos().get(indiceMedico);
        
        LocalDate fecha = null;
        while (fecha == null) {
            System.out.print("\n3. Ingrese la fecha de la cita (DD/MM/AAAA): ");
            try {
                fecha = LocalDate.parse(scanner.nextLine(), DateTimeFormatter.ofPattern("dd/MM/yyyy"));
            } catch (Exception e) {
                System.out.println("   [!] Formato inválido. Use DD/MM/AAAA.");
            }
        }
        
        LocalTime hora = null;
        while (hora == null) {
            System.out.print("4. Ingrese la hora de la cita (HH:MM - Formato 24h): ");
            try {
                hora = LocalTime.parse(scanner.nextLine());
            } catch (Exception e) {
                System.out.println("   [!] Formato inválido. Use HH:MM.");
            }
        }

        Cita nuevaCita = new Cita(titulo, medicoSeleccionado, fecha, hora);
        perfil.getCitas().add(nuevaCita);

        System.out.println("\n----------------------------------------------------------------------");
        System.out.println("PROCESANDO CITA...");
        System.out.println("----------------------------------------------------------------------");
        System.out.println("¡Éxito! Cita programada correctamente:");
        System.out.println("-> ID: " + nuevaCita.getCodigo());
        System.out.println("-> Título: " + titulo);
        System.out.println("-> Médico: " + medicoSeleccionado.getNombre());
        System.out.println("-> Horario: " + fecha.format(DateTimeFormatter.ofPattern("dd/MM/yyyy")) + " a las " + hora.toString());
        
        System.out.print("\n======================================================================\n");
        System.out.print("Presione ENTER para actualizar y volver a Gestión de Citas... ");
        scanner.nextLine();
    }

    private static void cancelarCita(SistemaControlador sistema, Scanner scanner) {
        System.out.println("\n----------------------------------------------------------------------");
        System.out.println("[Gestión de Citas > Cancelar Cita Futura]");
        System.out.println("----------------------------------------------------------------------");
        
        System.out.print("> Ingrese el ID de la cita que desea eliminar: ");
        String idBuscado = scanner.nextLine();
        
        Cita citaEncontrada = null;
        LocalDate hoy = LocalDate.now();
        
        for (Cita c : sistema.getPerfilActual().getCitas()) {
            if (c.getCodigo().equalsIgnoreCase(idBuscado)) {
                citaEncontrada = c;
                break;
            }
        }
        
        if (citaEncontrada != null) {
            // Regla de negocio: El sistema solo permite eliminación de citas posteriores a la actual
            if (citaEncontrada.getFecha().isAfter(hoy)) {
                System.out.println("\n----------------------------------------------------------------------");
                System.out.println("¡CONFIRMACIÓN DE CANCELACIÓN!");
                System.out.println("----------------------------------------------------------------------");
                System.out.println("¿Está seguro de que desea eliminar la siguiente cita?");
                System.out.println("[Cita a eliminar]: " + citaEncontrada.getCodigo() + " - " + citaEncontrada.getTitulo() + " con " + citaEncontrada.getMedico().getNombre() + " (" + citaEncontrada.getFecha().format(DateTimeFormatter.ofPattern("dd/MM/yyyy")) + ")");
                
                System.out.print("\n¿Confirmar eliminación? (S/N): ");
                if (scanner.nextLine().equalsIgnoreCase("S")) {
                    sistema.getPerfilActual().getCitas().remove(citaEncontrada);
                    System.out.println("\nEliminando registro de la agenda...");
                    System.out.println("¡Éxito! La cita \"" + citaEncontrada.getCodigo() + " - " + citaEncontrada.getTitulo() + "\" ha sido cancelada.");
                } else {
                    System.out.println("\nOperación cancelada.");
                }
            } else {
                System.out.println("\n[!] Error: No se puede cancelar esta cita porque su fecha ya ha pasado o es hoy.");
            }
        } else {
            System.out.println("\n[!] No se encontró ninguna cita con ese ID.");
        }
        
        System.out.print("\n======================================================================\n");
        System.out.print("Presione ENTER para actualizar y volver a Gestión de Citas... ");
        scanner.nextLine();
    }
}