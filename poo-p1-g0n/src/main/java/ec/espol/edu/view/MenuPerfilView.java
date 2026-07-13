package ec.espol.edu.view;

import java.util.Scanner;

import ec.espol.edu.controller.SistemaControlador;
import ec.espol.edu.model.Perfil;

/**
 * Vista encargada de mostrar el menú inicial de perfiles.
 * Maneja puramente entradas y salidas de la consola.
 */
public class MenuPerfilView {
    private static String[] opcionesRelacion = {"Padre/Madre", "Hijo/Hija", "Cónyuge", "Yo mismo"};

    public static void mostrar(SistemaControlador sistema, Scanner scanner) {
        boolean salir = false;

        while (!salir) {
            System.out.println("\n======================================================================");
            System.out.println("           SISTEMA DE CONTROL DE MEDICAMENTOS (Versión 1.0)");
            System.out.println("======================================================================\n");
            System.out.println("Perfiles disponibles:");

            if (sistema.getListaPerfiles().isEmpty()) {
                System.out.println("  No hay perfiles registrados.");
            } else {
                for (int i = 0; i < sistema.getListaPerfiles().size(); i++) {
                    Perfil p = sistema.getListaPerfiles().get(i);
                    System.out.println("  " + (i + 1) + ". " + p.getNombre() + " (" + p.getRelacion() + ")");
                }
            }

            System.out.println("\nOpciones:");
            System.out.println("1. Crear perfil");
            System.out.println("2. Seleccionar perfil");
            System.out.println("3. Salir del sistema\n");
            System.out.print("Seleccione una opción: ");

            String opcion = scanner.nextLine();

            switch (opcion) {
                case "1":
                    crearPerfil(sistema, scanner);
                    break;
                case "2":
                    seleccionarPerfil(sistema, scanner);
                    break;
                case "3":
                    System.out.println("Saliendo del sistema... ¡Hasta pronto!");
                    salir = true;
                    break;
                default:
                    System.out.print("\nOpción inválida. Presione cualquier tecla para intentar de nuevo... ");
                    scanner.nextLine();
            }
        }
    }

    private static void crearPerfil(SistemaControlador sistema, Scanner scanner) {
        System.out.println("\n--- CREAR NUEVO PERFIL ---");
        
        System.out.print("Nombre del Usuario: ");
        String nombre = scanner.nextLine();

        // Lógica de elegir relación
        int seleccion = 0;
        while (seleccion < 1 || seleccion > 4) {
            System.out.print("Relación (1.Padre/Madre, 2.Hijo/Hija, 3.Cónyuge, 4.Yo mismo): ");
            try {
                seleccion = Integer.parseInt(scanner.nextLine());

                if (seleccion < 1 || seleccion > 4){
                    System.out.print("\nOpción inválida. Presione cualquier tecla para intentar de nuevo...\n ");
                    scanner.nextLine();
                }
                
            } catch (NumberFormatException e) {
                System.out.print("\nOpción inválida. Presione cualquier tecla para intentar de nuevo...\n ");
                scanner.nextLine();
            }
        }

        System.out.print("Email (Opcional): ");
        String email = scanner.nextLine();

        sistema.crearPerfil(nombre, opcionesRelacion[seleccion - 1], email);
        System.out.println("\n¡Perfil " + nombre + " creado con éxito!");
        System.err.print("Presione cualquier tecla para continuar...");
        scanner.nextLine();
    }

    /**
     * Lógica visual para seleccionar un perfil existente
     */
    private static void seleccionarPerfil(SistemaControlador sistema, Scanner scanner) {
        if (sistema.getListaPerfiles().isEmpty()) {
            System.out.println("No hay perfiles para seleccionar. Cree uno primero.");
            return;
        }

        System.out.print("\nIngrese el número del perfil que desea seleccionar: ");
        try {
            int indice = Integer.parseInt(scanner.nextLine()) - 1;

            if (indice >= 0 && indice < sistema.getListaPerfiles().size()) {
                Perfil seleccionado = sistema.getListaPerfiles().get(indice);
                sistema.setPerfilActual(seleccionado);
                
                MenuFuncionesView.mostrar(sistema, scanner);
                
            } else {
                System.out.print("\nOpción inválida. Presione cualquier tecla para intentar de nuevo... ");
                scanner.nextLine();
            }
        } catch (NumberFormatException e) {
            System.out.print("\nOpción inválida. Presione cualquier tecla para intentar de nuevo... ");
            scanner.nextLine();
        }
    }
}
