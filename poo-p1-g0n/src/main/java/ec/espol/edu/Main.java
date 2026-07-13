package ec.espol.edu;

import java.util.Scanner;

import ec.espol.edu.controller.SistemaControlador;
import ec.espol.edu.view.MenuPerfilView;

public class Main {
    public static void main(String[] args) {
        SistemaControlador sistema = new SistemaControlador();
        Scanner scanner = new Scanner(System.in);

        // Mostrar perfiles registrados (1 perfil por defecto)
        System.out.println("Cargando sistema...");
        System.out.println("Se ha cargado " + sistema.getListaPerfiles().size() + " perfil con datos iniciales con éxito.");
        
        MenuPerfilView.mostrar(sistema, scanner);
        
        scanner.close();
    }
}
