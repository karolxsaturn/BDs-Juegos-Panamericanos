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
import javax.swing.JOptionPane;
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
            //System.out.println("¡Conexion exitosa!");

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
               // System.out.println("¡Desconexion exitosa!");
            }
        } catch (SQLException ex) {
            System.out.println("Error al cerrar la conexión: " + ex.getMessage());
        }
    }
    
    //metodo para crear un país
    public void insertarPais(String nombre, String abrev, String subRegion){
        String sql="insert into pais(nombre, abrev,subRegion) values (?,?,?)";
        
        try{
            conectar();
            PreparedStatement ps = conexion.prepareStatement(sql);
            ps.setString(1, nombre);
            ps.setString(2, abrev);
            ps.setString(3, subRegion);
            ps.executeUpdate();
            
            JOptionPane.showMessageDialog(null, "País Registrado exitosamente.");
            ps.close();
            
        } catch (SQLException ex){
            JOptionPane.showMessageDialog(null, "Lo sentimos, ocurrio un error al registrar el País.");
        } finally{
            desconectar();
        }
    }
    
    //metodo para mostrar un país
    //public void mostrarPais(String  ){
        
    //}
}
