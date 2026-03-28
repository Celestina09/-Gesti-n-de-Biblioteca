/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package com.mycompany.libro;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;



/**
 *
 * @author celestina
 */
public class BibliotecaDAO {
    private Connection conexion;

public BibliotecaDAO() throws SQLException {
        // URL corregida con parámetros para evitar el error de clave pública
        String url = "jdbc:mysql://localhost:3306/biblioteca_db?allowPublicKeyRetrieval=true&useSSL=false&serverTimezone=UTC";
        String usuario = "CELESTINA";   
        String password = "celestina67G";      
        conexion = DriverManager.getConnection(url, usuario, password);
        System.out.println("Conexión exitosa a MySQL!");
    }

    public void agregarLibro(String titulo, String autor) throws SQLException {
        String sql = "INSERT INTO libros (titulo, autor) VALUES (?, ?)";
        try (PreparedStatement ps = conexion.prepareStatement(sql)) {
            ps.setString(1, titulo);
            ps.setString(2, autor);
            ps.executeUpdate();
        }
    }

    public void eliminarLibro(String titulo) throws SQLException {
        String sql = "DELETE FROM libros WHERE titulo = ?";
        try (PreparedStatement ps = conexion.prepareStatement(sql)) {
            ps.setString(1, titulo);
            ps.executeUpdate();
        }
    }

    public List<Libro> listarLibros() throws SQLException {
        List<Libro> lista = new ArrayList<>();
        String sql = "SELECT * FROM libros";
        try (Statement st = conexion.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                lista.add(new Libro(rs.getInt("id"), rs.getString("titulo"), rs.getString("autor")));
            }
        }
        return lista;
    }

    public boolean buscarLibro(String titulo) throws SQLException {
        String sql = "SELECT * FROM libros WHERE titulo = ?";
        try (PreparedStatement ps = conexion.prepareStatement(sql)) {
            ps.setString(1, titulo);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        }
    }
}