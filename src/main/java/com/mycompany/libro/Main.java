/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.libro;
import java.util.Scanner;

/**
 *
 * @author celestina
 */
public class Main {
    public static void main(String[] args) {
        try {
            BibliotecaDAO dao = new BibliotecaDAO();
            Controlador controlador = new Controlador(dao);
            Scanner sc = new Scanner(System.in);

            while (true) {
                System.out.println("\n--- Sistema Biblioteca ---");
                System.out.println("1. Agregar libro");
                System.out.println("2. Eliminar libro");
                System.out.println("3. Listar libros");
                System.out.println("4. Buscar libro");
                System.out.println("5. Salir");
                System.out.print("Opción: ");
                int opcion = sc.nextInt();
                sc.nextLine();

                switch (opcion) {
                    case 1:
                        System.out.print("Título: ");
                        String titulo = sc.nextLine();
                        System.out.print("Autor: ");
                        String autor = sc.nextLine();
                        controlador.manejarAgregar(titulo, autor);
                        break;
                    case 2:
                        System.out.print("Título a eliminar: ");
                        controlador.manejarEliminar(sc.nextLine());
                        break;
                    case 3:
                        controlador.manejarListar();
                        break;
                    case 4:
                        System.out.print("Título a buscar: ");
                        controlador.manejarBuscar(sc.nextLine());
                        break;
                    case 5:
                        System.out.println("Saliendo...");
                        return;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
