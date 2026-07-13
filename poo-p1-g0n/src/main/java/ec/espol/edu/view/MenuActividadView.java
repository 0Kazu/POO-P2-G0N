package ec.espol.edu.view;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

import ec.espol.edu.controller.SistemaControlador;
import ec.espol.edu.model.ActividadFisica;
import ec.espol.edu.model.Perfil;

public class MenuActividadView {

    private static String[] opActividades = {"Caminar", "Trotar", "Correr", "Funcional", "Crossfit", "Entrenamiento de pesas", "Nadar"};
    private static String[] opHorarios = {"Mañana", "Tarde", "Noche"};

    public static void mostrar(SistemaControlador sistema, Scanner scanner) {
        boolean regresar = false;

        while (!regresar) {
            Perfil perfil = sistema.getPerfilActual();
            
            System.out.println("\n======================================================================");
            System.out.println("           SISTEMA DE CONTROL DE MEDICAMENTOS (Versión 1.0)");
            System.out.println("======================================================================");
            System.out.println("[Menú Principal > 4. Notas de Salud: Actividad Física]\n");
            
            System.out.println("Listado de actividades registradas (Ordenadas desde la más reciente):\n");
            System.out.println("FECHA      | ACTIVIDAD              | DURACIÓN   | HORARIO");
            System.out.println("----------------------------------------------------------------------");
            
            if (perfil.getActividades().isEmpty()) {
                System.out.println("No hay actividades registradas.");
            } else {
                // Recorremos de atrás hacia adelante para simular que las nuevas salen primero
                for (int i = perfil.getActividades().size() - 1; i >= 0; i--) {
                    ActividadFisica act = perfil.getActividades().get(i);
                    System.out.printf("%s | %-22s | %-10s | %s\n", 
                        act.getFecha().format(DateTimeFormatter.ofPattern("dd/MM/yyyy")), 
                        act.getTipoActividad(), 
                        act.getDuracionMinutos() + " min", 
                        act.getHorarioDia());
                }
            }
            System.out.println("----------------------------------------------------------------------\n");
            
            System.out.println("¿Qué acción desea realizar?");
            System.out.println(" [1] Registrar una nueva actividad física");
            System.out.println(" [2] Regresar al Menú Principal\n");
            
            System.out.print("> Seleccione una opción (1-2): ");
            String opcion = scanner.nextLine();

            switch (opcion) {
                case "1":
                    registrarActividad(sistema, scanner);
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

    private static void registrarActividad(SistemaControlador sistema, Scanner scanner) {
        System.out.println("\n----------------------------------------------------------------------");
        System.out.println("[> Registrar Actividad Física]");
        System.out.println("----------------------------------------------------------------------");
        
        LocalDate fecha = null;
        boolean fechaValida = false;
        DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        
        while (!fechaValida) {
            System.out.print("1. Ingrese la fecha de la actividad (DD/MM/AAAA): ");
            try {
                fecha = LocalDate.parse(scanner.nextLine(), formato);
                // Validación estricta del documento: NO puede ser fecha futura
                if (fecha.isAfter(LocalDate.now())) {
                    System.out.println("   [!] Error: La fecha de la actividad no puede ser en el futuro.");
                } else {
                    fechaValida = true;
                }
            } catch (Exception e) {
                System.out.println("   [!] Error: Formato inválido. Use DD/MM/AAAA.");
            }
        }
        
        int selActividad = pedirOpcionMenu(scanner, "2. Seleccione el tipo de actividad física realizada", opActividades);
        String tipo = opActividades[selActividad - 1];
        
        int duracion = 0;
        boolean duracionValida = false;
        while (!duracionValida) {
            System.out.print("\n3. Ingrese la duración de la actividad física (en minutos): ");
            try {
                duracion = Integer.parseInt(scanner.nextLine());
                if (duracion > 0) duracionValida = true;
            } catch (NumberFormatException e) {
                System.out.println("   [!] Por favor ingrese un número válido.");
            }
        }
        
        int selHorario = pedirOpcionMenu(scanner, "4. Seleccione el horario en el que realizó la actividad", opHorarios);
        String horario = opHorarios[selHorario - 1];

        ActividadFisica nuevaActividad = new ActividadFisica(fecha, tipo, duracion, horario);
        sistema.getPerfilActual().getActividades().add(nuevaActividad);

        System.out.println("\n----------------------------------------------------------------------");
        System.out.println("PROCESANDO REGISTRO...");
        System.out.println("----------------------------------------------------------------------");
        System.out.println("¡Éxito! Actividad registrada correctamente en tus notas de salud:");
        System.out.println("-> Fecha: " + fecha.format(formato));
        System.out.println("-> Actividad: " + tipo);
        System.out.println("-> Duración: " + duracion + " minutos");
        System.out.println("-> Horario: " + horario);
        
        System.out.print("\n======================================================================\n");
        System.out.print("Presione ENTER para actualizar y volver a las actividades... ");
        scanner.nextLine();
    }

    private static int pedirOpcionMenu(Scanner scanner, String titulo, String[] opciones) {
        System.out.println("\n" + titulo + ":");
        for (int i = 0; i < opciones.length; i++) {
            System.out.println("   [" + (i + 1) + "] " + opciones[i]);
        }
        
        int seleccion = 0;
        while (seleccion < 1 || seleccion > opciones.length) {
            System.out.print("   Seleccione una opción (1-" + opciones.length + "): ");
            try {
                seleccion = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.print("   [!] Opción inválida. Intente de nuevo.\n");
            }
        }
        return seleccion;
    }
}