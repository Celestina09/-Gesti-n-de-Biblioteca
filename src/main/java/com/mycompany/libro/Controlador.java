/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.libro;

import java.sql.SQLException;

/**
 *
 * @author celestina
 */

public class Controlador {
    
    private BibliotecaDAO biblioteca;

    public Controlador(BibliotecaDAO biblioteca) {
        this.biblioteca = biblioteca;
    }

    public void manejarAgregar(String titulo, String autor) throws SQLException {
        biblioteca.agregarLibro(titulo, autor);
    }

    public void manejarEliminar(String titulo) throws SQLException {
        biblioteca.eliminarLibro(titulo);
    }

    public void manejarListar() throws SQLException {
        for (Libro libro : biblioteca.listarLibros()) {
            System.out.println(libro.getId() + " - " + libro.getTitulo() + " (" + libro.getAutor() + ")");
     }   
    }

    public void manejarBuscar(String titulo) throws SQLException {
        if (biblioteca.buscarLibro(titulo)) {
            System.out.println("El libro '" + titulo + "' está disponible.");
        } else {
            System.out.println("El libro '" + titulo + "' no se encuentra.");
        }
}
}
