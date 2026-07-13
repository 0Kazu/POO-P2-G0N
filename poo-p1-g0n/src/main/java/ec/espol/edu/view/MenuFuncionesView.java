package ec.espol.edu.view;

import java.util.Scanner;

import ec.espol.edu.controller.SistemaControlador;

/**
 * Vista del menú principal de opciones para un perfil seleccionado.
 */
public class MenuFuncionesView {
    public static void mostrar(SistemaControlador sistema, Scanner scanner) {
        boolean regresar = false;

        while (!regresar) {
            System.out.println("\n======================================================================");
            System.out.println("   MENÚ PRINCIPAL - Perfil activo: " + sistema.getPerfilActual().getNombre());
            System.out.println("======================================================================");
            
            System.out.println("1. Administrar medicamentos");
            System.out.println("2. Administrar médicos");
            System.out.println("3. Administrar citas médicas");
            System.out.println("4. Administrar Actividad Física");
            System.out.println("5. Administrar Notas de salud");
            System.out.println("6. Cambiar de perfil (Regresar)");
            System.out.print("\nSeleccione una opción: ");

            String opcion = scanner.nextLine();

            switch (opcion) {
                case "1":
                    MenuMedicamentosView.mostrar(sistema, scanner);
                    break;
                case "2":
                    System.out.println("\n[!] En construcción: Módulo de Médicos...");
                    MenuMedicosView.mostrar(sistema, scanner);
                    break;
                case "3":
                    // Menú para administrar citas médicas [cite: 81]
                    System.out.println("\n[!] En construcción: Módulo de Citas...");
                    // MenuCitasView.mostrar(sistema, scanner);
                    break;
                case "4":
                    // Menú para administrar Actividad Física [cite: 89]
                    System.out.println("\n[!] En construcción: Módulo de Actividad Física...");
                    // MenuActividadView.mostrar(sistema, scanner);
                    break;
                case "5":
                    System.out.println("\n[!] En construcción: Módulo de Notas de Salud...");
                    MenuNotasView.mostrar(sistema, scanner);
                    break;
                case "6":
                    System.out.println("Cerrando sesión del perfil...");
                    regresar = true;
                    break;
                default:
                    System.out.print("\nOpción inválida. Presione cualquier tecla para intentar de nuevo... ");
                    scanner.nextLine();
            }
        }
    }
}