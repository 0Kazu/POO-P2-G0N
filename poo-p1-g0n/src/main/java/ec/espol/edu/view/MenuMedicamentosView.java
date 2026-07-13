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
import ec.espol.edu.utils.Utilidades;

public class MenuMedicamentosView {

    private static String[] opPresentacion = {"Pastilla", "Inyección", "Solución", "Gotas", "Inhalador", "Polvo"};
    private static String[] opFrecuencia = {"Cada día", "Cada dos días", "Días específicos de la semana", "Cada X días", "Cada X semanas", "Cada X meses"};
    private static String[] opFrecDia = {"Una vez al día", "Dos veces al día", "Tres veces al día"};

    public static void mostrar(SistemaControlador sistema, Scanner scanner) {
        boolean regresar = false;

        while (!regresar) {
            Utilidades.imprimirCabecera("", sistema);
            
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
                    Utilidades.mostrarMensajeError(scanner);
            }
        }
    }

    private static void listarMedicamentos(SistemaControlador sistema, Scanner scanner) {
        Perfil perfil = sistema.getPerfilActual();
        
        Utilidades.imprimirCabecera("1.1. Lista de Medicamentos Activos", sistema);
        
        Utilidades.listarMedicamentos(perfil, true);
        
        Utilidades.mostrarRegresarMenu(scanner);
    }

    private static void añadirMedicina(SistemaControlador sistema, Scanner scanner) {
        Utilidades.imprimirCabecera("1.2. Añadir Medicina", sistema);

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
                Utilidades.mostrarMensajeError(scanner);
            }
        }

        int selPresentacion = pedirOpcionMenu(scanner, "3. Presentación", opPresentacion);
        String presentacion = opPresentacion[selPresentacion - 1];

        int selFrecuencia = pedirOpcionMenu(scanner, "4. Frecuencia de consumo", opFrecuencia);
        String frecuencia = opFrecuencia[selFrecuencia - 1];

        if (selFrecuencia == 3) {
            System.out.print("\n   > Seleccione los días (separe con comas, ej: L,Mi,V): ");
            String dias = scanner.nextLine();
            frecuencia = Utilidades.formatearDiasEspecificos(dias);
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
        
        Utilidades.mostrarRegresarMenu(scanner);
    }

    /**
     * 1.3. Eliminar Medicina
     */
    private static void eliminarMedicina(SistemaControlador sistema, Scanner scanner) {
        Utilidades.imprimirCabecera("1.3. Eliminar Medicina", sistema);

        Utilidades.listarMedicamentos(sistema.getPerfilActual(), false);
        System.out.print("> Ingrese el ID del medicamento que desea eliminar (Ej. MED-1): ");
        String idBuscado = scanner.nextLine();
        
        Medicamento medEncontrado = null;
        for (Medicamento m : sistema.getPerfilActual().getMedicamentos()) {
            if (m.getCodigo().equalsIgnoreCase(idBuscado)) {
                medEncontrado = m;
                break;
            }
        }

        if (medEncontrado != null) {
            System.out.println("\n======================================================================");
            System.out.println("¡ADVERTENCIA: ESTA ACCIÓN NO SE PUEDE DESHACER!");
            System.out.println("======================================================================");
            System.out.println("¿Está seguro de que desea eliminar permanentenmente el medicamento?");

            System.out.println("[Medicina seleccionada]: ID: " + medEncontrado.getCodigo() + " - " + medEncontrado.getNombre() + "(" + medEncontrado.getPresentacion() + ")");
            System.out.print("\n¿Confirmar elimimnación? (S/N): ");
            if (scanner.nextLine().equalsIgnoreCase("S")) {
                System.out.println("\nEliminando registro...");
                sistema.getPerfilActual().getMedicamentos().remove(medEncontrado);
                System.out.println("¡Éxito! El medicamento " + medEncontrado.getNombre() + "ha sido removido del sistema.");
            } else {
                System.out.println("Operación cancelada.");
            }
        } else {
            System.out.println("[!] No se encontró ningún medicamento con ese ID.");
        }

        Utilidades.mostrarRegresarMenu(scanner);
    }

    /**
     * 1.4. Registrar Toma
     */
    private static void registrarToma(SistemaControlador sistema, Scanner scanner) {
        Utilidades.imprimirCabecera("1.4. Registrar Toma", sistema);

        Utilidades.listarMedicamentos(sistema.getPerfilActual(), false);
        System.out.print("\n> Ingrese el ID del medicamento que acaba de tomar: ");
        String idBuscado = scanner.nextLine();
        
        Medicamento medEncontrado = null;
        for (Medicamento m : sistema.getPerfilActual().getMedicamentos()) {
            if (m.getCodigo().equalsIgnoreCase(idBuscado)) {
                medEncontrado = m;
                break;
            }
        }

        if (medEncontrado != null) {
            System.out.println("\n======================================================================");
            System.out.println("REGISTRANDO TOMA...");
            System.out.println("======================================================================");

            Utilidades.mostrarMedicamentoSeleccionado(medEncontrado);

            System.out.println("\n¿Desea registrar la toma con la fecha y hora actual del sistema?");
            String fechaActual, horaActual;

            fechaActual = LocalDate.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy"));
            horaActual = LocalTime.now().format(DateTimeFormatter.ofPattern("HH:mm"));

            System.out.println("Fecha actual: " + fechaActual + " | Hora actual: " + horaActual);

            System.out.print("¿Confirmar? (S/N): ");
            
            if (!(scanner.nextLine().equalsIgnoreCase("S"))) {
                boolean fechaValida = false;
                DateTimeFormatter formatoFecha = DateTimeFormatter.ofPattern("dd/MM/yyyy");

                while (!fechaValida) {
                    System.out.print("\n   > Ingrese la fecha de la Toma (DD/MM/AAAA): ");
                    try {
                        LocalDate fecha = LocalDate.parse(scanner.nextLine(), formatoFecha);
                        fechaActual = fecha.format(DateTimeFormatter.ofPattern("dd/MM/yyyy"));
                        fechaValida = true;
                    } catch (DateTimeParseException e) {
                        System.out.println("     [!] Error: Formato inválido. Asegúrese de usar DD/MM/AAAA (ej: 13/07/2026).");
                    }
                }

                boolean horaValida = false;
                DateTimeFormatter formatoHora = DateTimeFormatter.ofPattern("HH:mm");
                while (!horaValida) {
                    System.out.print("   > Ingrese la hora de la Toma (HH:MM): ");
                    try {
                        LocalTime hora = LocalTime.parse(scanner.nextLine(), formatoHora);
                        horaActual = hora.format(DateTimeFormatter.ofPattern("HH:mm"));
                        horaValida = true;
                    } catch (DateTimeParseException e) {
                        System.out.println("     [!] Error: Formato inválido. Asegúrese de usar HH:MM (ej: 08:30).");
                    }
                }
            }
            else {

                System.out.println("\nGuardando registro en el historial...");
                System.out.println("Actualizando inventario de la medicina...");
            }

            medEncontrado.registrarToma(fechaActual, horaActual);
            medEncontrado.setHistorialTomas(horaActual, fechaActual);
            
            System.out.println("\n¡Éxito! Toma registrada correctamente.");
            System.out.println("-> Detalles: " + medEncontrado.getNombre() + " tomado el " + fechaActual + " a las " + horaActual + ".");
            System.out.println("-> Nuevo stock disponible: " + medEncontrado.getCantidadInventario() + ".");
        } else {
            System.out.println("\n[!] No se encontró ningún medicamento con ese ID.");
        }
        Utilidades.mostrarRegresarMenu(scanner);
    }

    /**
     * 1.5. Recarga de Medicina
     */
    private static void recargaMedicina(SistemaControlador sistema, Scanner scanner) {
        Utilidades.imprimirCabecera("1.5. Recarga de Medicina", sistema);Utilidades.listarMedicamentos(sistema.getPerfilActual(), false);

        System.out.print("> Ingrese el ID del medicamento que desea recargar: ");
        String idBuscado = scanner.nextLine();
        
        Medicamento medEncontrado = null;
        for (Medicamento m : sistema.getPerfilActual().getMedicamentos()) {
            if (m.getCodigo().equalsIgnoreCase(idBuscado)) {
                medEncontrado = m;
                break;
            }
        }

        if (medEncontrado != null) {
            System.out.println("\n======================================================================");
            System.out.println("RECARGA DE INVENTARIO");
            System.out.println("======================================================================");
            Utilidades.mostrarMedicamentoSeleccionado(medEncontrado);

            System.out.print("   > Ingrese la cantidad de unidades que va a agregar: ");
            try {
                int unidades = Integer.parseInt(scanner.nextLine());
                if (unidades > 0) {
                    System.out.print("¿Confirmar el ingreso de " + unidades + " a " + medEncontrado.getNombre() + "? (S/N): ");
                    if ((scanner.nextLine().equalsIgnoreCase("S"))) {
                        String fechaHora = LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy - HH:mm"));
                        medEncontrado.registrarRecarga(unidades, fechaHora);
                        System.out.println("\n¡Éxito! Recarga completada. Nuevo stock: " + medEncontrado.getCantidadInventario() + " unidades.");
                    }
                    else{
                        System.out.println("Operación cancelada");
                    }
                } else {
                    System.out.println("[!] La cantidad de unidades debe ser mayor a 0.");
                }
            } catch (NumberFormatException e) {
                System.out.println("[!] Cantidad inválida.");
            }
        } else {
            System.out.println("[!] No se encontró ningún medicamento con ese ID.");
        }
        Utilidades.mostrarRegresarMenu(scanner);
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
}