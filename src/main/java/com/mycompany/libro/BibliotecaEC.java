/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.libro;

import javax.swing.*;
import java.awt.*;
import java.sql.SQLException;


/**
 *
 * @author celestina
 */

public class BibliotecaEC extends JFrame {
    private BibliotecaDAO dao;

    public BibliotecaEC() throws SQLException {
        dao = new BibliotecaDAO();

        setTitle("Sistema Biblioteca EC");
        setSize(800, 650); // ventana más grande
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Fondo rosa pastel
        getContentPane().setBackground(new Color(255, 182, 193));

        // Usamos GridBagLayout para centrar los botones
        setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(15, 15, 15, 15); // espacio entre botones
        gbc.gridx = 0;
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Botón agregar
        JButton btnAgregar = new JButton("Agregar libro");
        estilizarBoton(btnAgregar);
        gbc.gridy = 0;
        add(btnAgregar, gbc);

        // Botón listar
        JButton btnListar = new JButton("Listar libros");
        estilizarBoton(btnListar);
        gbc.gridy = 1;
        add(btnListar, gbc);

        // Botón buscar
        JButton btnBuscar = new JButton("Buscar libro");
        estilizarBoton(btnBuscar);
        gbc.gridy = 2;
        add(btnBuscar, gbc);

        // Botón eliminar
        JButton btnEliminar = new JButton("Eliminar libro");
        estilizarBoton(btnEliminar);
        gbc.gridy = 3;
        add(btnEliminar, gbc);

        // Acción para agregar
        btnAgregar.addActionListener(e -> {
            String titulo = JOptionPane.showInputDialog("Título:");
            String autor = JOptionPane.showInputDialog("Autor:");
            try {
                dao.agregarLibro(titulo, autor);
                JOptionPane.showMessageDialog(this, "Libro agregado correctamente.");
            } catch (SQLException ex) {
                ex.printStackTrace();
            }
        });

        // Acción para listar
        btnListar.addActionListener(e -> {
            try {
                var libros = dao.listarLibros();
                StringBuilder sb = new StringBuilder("Lista de libros:\n\n");
                for (Libro l : libros) {
                    sb.append("ID: ").append(l.getId())
                      .append(" | ").append(l.getTitulo())
                      .append(" - ").append(l.getAutor())
                      .append("\n");
                }
                JOptionPane.showMessageDialog(this, sb.toString());
            } catch (SQLException ex) {
                ex.printStackTrace();
            }
        });

        // Acción para buscar
        btnBuscar.addActionListener(e -> {
            String titulo = JOptionPane.showInputDialog("Título a buscar:");
            try {
                boolean existe = dao.buscarLibro(titulo);
                JOptionPane.showMessageDialog(this, existe ? "El libro existe." : "No encontrado.");
            } catch (SQLException ex) {
                ex.printStackTrace();
            }
        });

        // Acción para eliminar
        btnEliminar.addActionListener(e -> {
            String titulo = JOptionPane.showInputDialog("Título a eliminar:");
            try {
                dao.eliminarLibro(titulo);
                JOptionPane.showMessageDialog(this, "Libro eliminado correctamente.");
            } catch (SQLException ex) {
                ex.printStackTrace();
            }
        });
    }

    // Método para dar estilo a los botones
    private void estilizarBoton(JButton boton) {
        boton.setBackground(new Color(255, 105, 180)); // rosa fuerte
        boton.setForeground(Color.WHITE); // texto blanco
        boton.setFont(new Font("Arial", Font.BOLD, 16));
        boton.setFocusPainted(false);
        boton.setPreferredSize(new Dimension(200, 40)); // tamaño uniforme
    }

    public static void main(String[] args) throws SQLException {
        new BibliotecaEC().setVisible(true);
    }
    }