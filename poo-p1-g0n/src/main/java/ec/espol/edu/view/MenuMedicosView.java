package ec.espol.edu.view;

import java.util.Scanner;

import ec.espol.edu.controller.SistemaControlador;
import ec.espol.edu.model.Medico;
import ec.espol.edu.model.Perfil;

public class MenuMedicosView {

    public static void mostrar(SistemaControlador sistema, Scanner scanner) {
        boolean regresar = false;

        while (!regresar) {
            Perfil perfil = sistema.getPerfilActual();
            
            System.out.println("\n======================================================================");
            System.out.println("           SISTEMA DE CONTROL DE MEDICAMENTOS (Versión 1.0)");
            System.out.println("======================================================================");
            System.out.println("[Menú Principal > 2. Gestión de Médicos]\n");
            
            System.out.println("Listado actual del personal médico registrado:\n");
            System.out.println("ID    | NOMBRE COMPLETO        | ESPECIALIDAD      | TELÉFONO / CONTACTO");
            System.out.println("----------------------------------------------------------------------");
            
            if (perfil.getMedicos().isEmpty()) {
                System.out.println("No hay médicos registrados en el sistema.");
            } else {
                for (Medico m : perfil.getMedicos()) {
                    System.out.printf("%-5s | %-22s | %-17s | %s\n", 
                        m.getCodigo(), m.getNombre(), m.getEspecialidad(), m.getTelefono());
                }
            }
            System.out.println("----------------------------------------------------------------------\n");
            
            System.out.println("¿Qué acción desea realizar?");
            System.out.println(" [1] Agregar un nuevo médico");
            System.out.println(" [2] Eliminar un médico existente");
            System.out.println(" [3] Regresar al Menú Principal\n");
            
            System.out.print("> Seleccione una opción (1-3): ");
            String opcion = scanner.nextLine();

            switch (opcion) {
                case "1":
                    agregarMedico(sistema, scanner);
                    break;
                case "2":
                    eliminarMedico(sistema, scanner);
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

    private static void agregarMedico(SistemaControlador sistema, Scanner scanner) {
        System.out.println("\n----------------------------------------------------------------------");
        System.out.println("[Gestión de Médicos > Agregar Médico]");
        System.out.println("----------------------------------------------------------------------");
        
        System.out.print("1. Nombre Completo: ");
        String nombre = scanner.nextLine();
        
        System.out.print("2. Especialidad: ");
        String especialidad = scanner.nextLine();
        
        System.out.print("3. Número de Teléfono: ");
        String telefono = scanner.nextLine();
        
        System.out.print("4. Correo Electrónico: ");
        String email = scanner.nextLine();
        
        System.out.print("5. Dirección de la Consulta: ");
        String direccion = scanner.nextLine();

        Medico nuevoMedico = new Medico(nombre, especialidad, telefono, email, direccion);
        sistema.getPerfilActual().getMedicos().add(nuevoMedico);

        System.out.println("\n¡Éxito! El/La " + nombre + " ha sido registrado/a con el ID " + nuevoMedico.getCodigo() + ".");
        System.out.print("\n======================================================================\n");
        System.out.print("Presione ENTER para actualizar y volver a Gestión de Médicos... ");
        scanner.nextLine();
    }

    private static void eliminarMedico(SistemaControlador sistema, Scanner scanner) {
        System.out.println("\n----------------------------------------------------------------------");
        System.out.println("[Gestión de Médicos > Eliminar Médico]");
        System.out.println("----------------------------------------------------------------------");
        
        System.out.print("> Ingrese el ID del médico que desea eliminar: ");
        String idBuscado = scanner.nextLine();
        
        Medico medicoEncontrado = null;
        for (Medico m : sistema.getPerfilActual().getMedicos()) {
            if (m.getCodigo().equalsIgnoreCase(idBuscado)) {
                medicoEncontrado = m;
                break; // Lo encontramos, rompemos el for
            }
        }
        
        if (medicoEncontrado != null) {
            System.out.print("\n¿Está seguro de que desea eliminar a " + medicoEncontrado.getNombre() + "? (S/N): ");
            if (scanner.nextLine().equalsIgnoreCase("S")) {
                sistema.getPerfilActual().getMedicos().remove(medicoEncontrado);
                System.out.println("\n¡Éxito! El registro del médico ha sido removido.");
            } else {
                System.out.println("\nOperación cancelada.");
            }
        } else {
            System.out.println("\n[!] No se encontró ningún médico con ese ID.");
        }
        
        System.out.print("\n======================================================================\n");
        System.out.print("Presione ENTER para actualizar y volver a Gestión de Médicos... ");
        scanner.nextLine();
    }
}