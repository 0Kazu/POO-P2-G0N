package ec.espol.edu.view;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.Scanner;

import ec.espol.edu.controller.SistemaControlador;
import ec.espol.edu.model.Medicamento;
import ec.espol.edu.model.Perfil;

public class MenuMedicamentosView {

    private static String[] opPresentacion = {"Pastilla", "Inyección", "Solución", "Gotas", "Inhalador", "Polvo"};
    private static String[] opFrecuencia = {"Cada día", "Cada dos días", "Días específicos de la semana", "Cada X días", "Cada X semanas", "Cada X meses"};
    private static String[] opFrecDia = {"Una vez al día", "Dos veces al día", "Tres veces al día"};

    public static void mostrar(SistemaControlador sistema, Scanner scanner) {
        boolean regresar = false;

        while (!regresar) {
            System.out.println("\n======================================================================");
            System.out.println("   SISTEMA DE CONTROL DE MEDICAMENTOS - Perfil: " + sistema.getPerfilActual().getNombre());
            System.out.println("======================================================================");
            
            System.out.println("1. Lista de Medicamentos activos");
            System.out.println("2. Añadir Medicina");
            System.out.println("3. Eliminar Medicina");
            System.out.println("4. Registrar Toma");
            System.out.println("5. Recarga de Medicina");
            System.out.println("6. Recordatorio de recarga");
            System.out.println("7. Regresar al Menú Principal");
            System.out.print("\nSeleccione una opción: ");

            String opcion = scanner.nextLine();

            switch (opcion) {
                case "1":
                    listarMedicamentos(sistema, scanner); 
                    break;
                case "2":
                    añadirMedicina(sistema, scanner);
                    break;
                case "3":
                    eliminarMedicina(sistema, scanner);
                    break;
                case "4":
                    registrarToma(sistema, scanner);
                    break;
                case "5":
                    recargaMedicina(sistema, scanner);
                    break;
                case "6":
                    recordatorioRecarga(sistema, scanner);
                    break;
                case "7":
                    regresar = true;
                    break;
                default:
                    System.out.print("\nOpción inválida. Presione ENTER para intentar de nuevo... ");
                    scanner.nextLine();
            }
        }
    }

    private static void listarMedicamentos(SistemaControlador sistema, Scanner scanner) {
        Perfil perfil = sistema.getPerfilActual();
        
        System.out.println("\n======================================================================");
        System.out.println("           SISTEMA DE CONTROL DE MEDICAMENTOS");
        System.out.println("======================================================================");
        System.out.println("[1.1. Lista de Medicamentos Activos]\n");
        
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
            
            System.out.println("Estadísticas rápidas:");
            System.out.println("-> Total de dosis administradas hoy: " + tomasHoy);
            
            if (alertas == 0) {
                System.out.println("-> Alertas: Ningún medicamento está próximo a agotarse.");
            } else {
                System.out.println("-> Alertas: ¡Tiene " + alertas + " medicamento(s) por agotarse!");
            }
        }
        
        System.out.println("\n======================================================================");
        System.out.print("Presione ENTER para regresar al Menú Principal... ");
        scanner.nextLine();
    }

    private static void añadirMedicina(SistemaControlador sistema, Scanner scanner) {
        System.out.println("\n======================================================================");
        System.out.println("           SISTEMA DE CONTROL DE MEDICAMENTOS (Versión 1.0)");
        System.out.println("======================================================================");
        System.out.println("[1.2. Añadir Medicina]\n");
        System.out.println("Por favor, ingrese los datos del nuevo medicamento:\n");

        System.out.print("1. Nombre del Medicamento: ");
        String nombre = scanner.nextLine();

        int stock = 0;
        boolean stockValido = false;
        while (!stockValido) {
            System.out.print("\n2. Cantidad de unidades disponibles (inventario): ");
            try {
                stock = Integer.parseInt(scanner.nextLine());
                if (stock >= 0) stockValido = true;
            } catch (NumberFormatException e) {
                System.out.print("\nOpción inválida. Presione cualquier tecla para intentar de nuevo... ");
                scanner.nextLine();
            }
        }

        int selPresentacion = pedirOpcionMenu(scanner, "3. Presentación", opPresentacion);
        String presentacion = opPresentacion[selPresentacion - 1];

        int selFrecuencia = pedirOpcionMenu(scanner, "4. Frecuencia de consumo", opFrecuencia);
        String frecuencia = opFrecuencia[selFrecuencia - 1];

        if (selFrecuencia == 3) {
            System.out.print("\n   > Seleccione los días (separe con comas, ej: L,Mi,V): ");
            String dias = scanner.nextLine();
            frecuencia = formatearDiasEspecificos(dias);
        } else if (selFrecuencia >= 4 && selFrecuencia <= 6) {
            System.out.print("\n   > Ingrese el número (X): ");
            String x = scanner.nextLine();
            frecuencia = frecuencia.replace("X", x);
        }

        int selFrecDia = pedirOpcionMenu(scanner, "5. Frecuencia del Día", opFrecDia);
        String frecuenciaDia = opFrecDia[selFrecDia - 1];

        System.out.println("\n6. Configuración de Horarios (Formato 24h):");
        ArrayList<LocalTime> horasAsignadas = new ArrayList<>();
        
        for (int i = 1; i <= selFrecDia; i++) {
            boolean horaValida = false;
            while (!horaValida) {
                System.out.print("   > Ingrese la hora para la Toma " + i + " (HH:MM): ");
                try {
                    LocalTime hora = LocalTime.parse(scanner.nextLine());
                    horasAsignadas.add(hora);
                    horaValida = true;
                } catch (DateTimeParseException e) {
                    System.out.println("     [!] Error: Formato inválido. Asegúrese de usar HH:MM (ej: 08:30).");
                }
            }
        }

        System.out.println("\n7. Dosis por toma:");
        System.out.print("   > Ingrese la cantidad a tomar en cada ocasión (ej: 1 pastilla, 5ml): ");
        String dosis = scanner.nextLine();

        Medicamento nuevoMed = new Medicamento(nombre, stock, presentacion, frecuencia, frecuenciaDia, dosis);
        nuevoMed.setHorasToma(horasAsignadas); 
        sistema.getPerfilActual().getMedicamentos().add(nuevoMed);

        StringBuilder horasStr = new StringBuilder();
        for (int i = 0; i < horasAsignadas.size(); i++) {
            horasStr.append(horasAsignadas.get(i).toString());
            if (i < horasAsignadas.size() - 2) horasStr.append(", ");
            else if (i == horasAsignadas.size() - 2) horasStr.append(" y ");
        }

        System.out.println("\n----------------------------------------------------------------------");
        System.out.println("PROCESANDO REGISTRO...");
        System.out.println("----------------------------------------------------------------------\n");
        System.out.println("¡Éxito! El medicamento ha sido registrado correctamente:");
        System.out.println("-> Medicina: " + nombre + " (" + stock + " unidades en inventario)");
        System.out.println("-> Presentación: " + presentacion);
        System.out.println("-> Horario: " + frecuencia + " a las " + horasStr.toString() + " (Dosis: " + dosis + ")");
        
        System.out.println("\n======================================================================");
        System.out.print("Presione ENTER para regresar al Menú de Medicamentos... ");
        scanner.nextLine();
    }

    /**
     * 1.3. Eliminar Medicina
     */
    private static void eliminarMedicina(SistemaControlador sistema, Scanner scanner) {
        System.out.println("\n----------------------------------------------------------------------");
        System.out.println("[1.3. Eliminar Medicina]");
        System.out.print("> Ingrese el ID del medicamento a eliminar (Ej. MED-1): ");
        String idBuscado = scanner.nextLine();
        
        Medicamento medEncontrado = null;
        for (Medicamento m : sistema.getPerfilActual().getMedicamentos()) {
            if (m.getCodigo().equalsIgnoreCase(idBuscado)) {
                medEncontrado = m;
                break;
            }
        }

        if (medEncontrado != null) {
            System.out.print("¿Seguro que desea eliminar " + medEncontrado.getNombre() + "? (S/N): ");
            if (scanner.nextLine().equalsIgnoreCase("S")) {
                sistema.getPerfilActual().getMedicamentos().remove(medEncontrado);
                System.out.println("¡Éxito! Medicamento eliminado.");
            } else {
                System.out.println("Operación cancelada.");
            }
        } else {
            System.out.println("[!] No se encontró ningún medicamento con ese ID.");
        }
        System.out.print("Presione ENTER para regresar... ");
        scanner.nextLine();
    }

    /**
     * 1.4. Registrar Toma
     */
    private static void registrarToma(SistemaControlador sistema, Scanner scanner) {
        System.out.println("\n----------------------------------------------------------------------");
        System.out.println("[1.4. Registrar Toma]");
        System.out.print("> Ingrese el ID del medicamento que acaba de tomar: ");
        String idBuscado = scanner.nextLine();
        
        Medicamento medEncontrado = null;
        for (Medicamento m : sistema.getPerfilActual().getMedicamentos()) {
            if (m.getCodigo().equalsIgnoreCase(idBuscado)) {
                medEncontrado = m;
                break;
            }
        }

        if (medEncontrado != null) {
            System.out.print("¿Desea registrar la toma con la fecha y hora actual del sistema? (S/N): ");
            String fecha, hora;
            
            if (scanner.nextLine().equalsIgnoreCase("S")) {
                fecha = LocalDate.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy"));
                hora = LocalTime.now().format(DateTimeFormatter.ofPattern("HH:mm"));
            } else {
                System.out.print("Ingrese la fecha (dd/MM/yyyy): ");
                fecha = scanner.nextLine();
                System.out.print("Ingrese la hora (HH:mm): ");
                hora = scanner.nextLine();
            }
            
            medEncontrado.registrarToma(fecha, hora);
            System.out.println("¡Éxito! Toma registrada. Stock actual: " + medEncontrado.getCantidadInventario() + " unidades.");
        } else {
            System.out.println("[!] No se encontró ningún medicamento con ese ID.");
        }
        System.out.print("Presione ENTER para regresar... ");
        scanner.nextLine();
    }

    /**
     * 1.5. Recarga de Medicina
     */
    private static void recargaMedicina(SistemaControlador sistema, Scanner scanner) {
        System.out.println("\n----------------------------------------------------------------------");
        System.out.println("[1.5. Recarga de Medicina]");
        System.out.print("> Ingrese el ID del medicamento a recargar: ");
        String idBuscado = scanner.nextLine();
        
        Medicamento medEncontrado = null;
        for (Medicamento m : sistema.getPerfilActual().getMedicamentos()) {
            if (m.getCodigo().equalsIgnoreCase(idBuscado)) {
                medEncontrado = m;
                break;
            }
        }

        if (medEncontrado != null) {
            System.out.print("¿Cuántas unidades desea agregar al inventario?: ");
            try {
                int unidades = Integer.parseInt(scanner.nextLine());
                if (unidades > 0) {
                    String fechaHora = LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy - HH:mm"));
                    medEncontrado.registrarRecarga(unidades, fechaHora);
                    System.out.println("¡Éxito! Recarga completada. Nuevo stock: " + medEncontrado.getCantidadInventario() + " unidades.");
                } else {
                    System.out.println("[!] La cantidad debe ser mayor a 0.");
                }
            } catch (NumberFormatException e) {
                System.out.println("[!] Cantidad inválida.");
            }
        } else {
            System.out.println("[!] No se encontró ningún medicamento con ese ID.");
        }
        System.out.print("Presione ENTER para regresar... ");
        scanner.nextLine();
    }

    /**
     * 1.6. Recordatorio de recarga
     */
    private static void recordatorioRecarga(SistemaControlador sistema, Scanner scanner) {
        System.out.println("\n----------------------------------------------------------------------");
        System.out.println("[1.6. Configurar Alerta de Recarga]");
        System.out.print("> Ingrese el ID del medicamento para configurar su alerta: ");
        String idBuscado = scanner.nextLine();
        
        Medicamento medEncontrado = null;
        for (Medicamento m : sistema.getPerfilActual().getMedicamentos()) {
            if (m.getCodigo().equalsIgnoreCase(idBuscado)) {
                medEncontrado = m;
                break;
            }
        }

        if (medEncontrado != null) {
            System.out.print("Ingrese la cantidad mínima (umbral) para que el sistema le avise: ");
            try {
                int umbral = Integer.parseInt(scanner.nextLine());
                if (umbral >= 0) {
                    medEncontrado.setUmbralAlerta(umbral);
                    System.out.println("¡Éxito! El sistema le alertará cuando queden " + umbral + " unidades o menos de " + medEncontrado.getNombre() + ".");
                } else {
                    System.out.println("[!] El umbral no puede ser negativo.");
                }
            } catch (NumberFormatException e) {
                System.out.println("[!] Valor inválido.");
            }
        } else {
            System.out.println("[!] No se encontró ningún medicamento con ese ID.");
        }
        System.out.print("Presione ENTER para regresar... ");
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
}