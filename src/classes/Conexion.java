/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package classes;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author Andre
 */
public class Conexion {
    
    Connection conexion;
    
    public Conexion(){
        this.conexion = null;
    }
    
    //metodo para conectar
    public void conectar(){
        try{
            String url = "jdbc:mysql://localhost:3306/juegosPanamericanos?useSSL=false&serverTimezone=UTC";
            String usuario = "root";
            String password = "By29st2?_56";

            Class.forName("com.mysql.cj.jdbc.Driver");
            conexion = DriverManager.getConnection(url, usuario, password);
            System.out.println("¡Conexion exitosa!");

        } catch (ClassNotFoundException ex) {
            System.out.println("No se encontro el controlador de MySQL: " + ex.getMessage());
        } catch (SQLException ex) {
            System.out.println("Error al conectar: " + ex.getMessage());
        }    
    }
    
    //metodo para desconectar
    public void desconectar() {
        try {
            if (conexion != null && !conexion.isClosed()) {
                conexion.close();
                System.out.println("¡Desconexion exitosa!");
            }
        } catch (SQLException ex) {
            System.out.println("Error al cerrar la conexión: " + ex.getMessage());
        }
    }
}
