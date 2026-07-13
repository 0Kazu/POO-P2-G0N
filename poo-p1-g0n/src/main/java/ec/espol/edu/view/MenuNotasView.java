package ec.espol.edu.view;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

import ec.espol.edu.controller.SistemaControlador;
import ec.espol.edu.model.NotaSalud;
import ec.espol.edu.model.Perfil;

public class MenuNotasView {

    public static void mostrar(SistemaControlador sistema, Scanner scanner) {
        boolean regresar = false;

        while (!regresar) {
            Perfil perfil = sistema.getPerfilActual();
            
            System.out.println("\n======================================================================");
            System.out.println("           SISTEMA DE CONTROL DE MEDICAMENTOS (Versión 1.0)");
            System.out.println("======================================================================");
            System.out.println("[5. Notas de Salud]\n");
            
            System.out.println("Listado de notas registradas (Ordenadas desde la más reciente):\n");
            System.out.println("FECHA Y HORA       | DESCRIPCIÓN DE SALUD / SÍNTOMAS");
            System.out.println("----------------------------------------------------------------------");
            
            if (perfil.getNotas().isEmpty()) {
                System.out.println("No hay notas de salud registradas.");
            } else {
                DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy - HH:mm");
                // Recorremos la lista al revés para que salgan de la más nueva a la más vieja
                for (int i = perfil.getNotas().size() - 1; i >= 0; i--) {
                    NotaSalud n = perfil.getNotas().get(i);
                    System.out.println(n.getFechaHora().format(formato) + " | " + n.getDescripcion());
                }
            }
            System.out.println("----------------------------------------------------------------------\n");
            
            System.out.println("¿Qué acción desea realizar?");
            System.out.println(" [1] Añadir una nueva nota de salud");
            System.out.println(" [2] Regresar al Menú Principal\n");
            
            System.out.print("> Seleccione una opción (1-2): ");
            String opcion = scanner.nextLine();

            switch (opcion) {
                case "1":
                    añadirNota(sistema, scanner);
                    break;
                case "2":
                    regresar = true;
                    break;
                default:
                    System.out.print("\nOpción inválida. Presione ENTER para intentar de nuevo... ");
                    scanner.nextLine();
            }
        }
    }

    private static void añadirNota(SistemaControlador sistema, Scanner scanner) {
        System.out.println("\n----------------------------------------------------------------------");
        System.out.println("[Notas de Salud > Añadir Nueva Nota]");
        System.out.println("----------------------------------------------------------------------");
        
        LocalDateTime ahora = LocalDateTime.now();
        DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy - HH:mm");
        System.out.println("Fecha y hora actuales del registro: " + ahora.format(formato) + "\n");
        
        System.out.println("> Ingrese la descripción de su estado de salud o síntomas actuales:");
        System.out.print("  ");
        String descripcion = scanner.nextLine();

        NotaSalud nuevaNota = new NotaSalud(descripcion);
        sistema.getPerfilActual().getNotas().add(nuevaNota);

        System.out.println("\n----------------------------------------------------------------------");
        System.out.println("GUARDANDO NOTA...");
        System.out.println("----------------------------------------------------------------------");
        System.out.println("¡Éxito! Tu nota de salud ha sido guardada:");
        System.out.println("-> Registro: " + nuevaNota.getFechaHora().format(formato));
        System.out.println("-> Nota: \"" + descripcion + "\"");
        
        System.out.print("\n======================================================================\n");
        System.out.print("Presione ENTER para actualizar y volver a Notas de Salud... ");
        scanner.nextLine();
    }
}