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
import javax.swing.JComboBox;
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
    
    
    //metodo para mostrar un deporte
    public void insertarDeporte(String nombre, String tipo, String descripcion) {
    String sql = "INSERT INTO deporte (nombre, tipo, descripcion) VALUES (?, ?, ?)";
    try {
        conectar();
        PreparedStatement ps = conexion.prepareStatement(sql);
        ps.setString(1, nombre);
        ps.setString(2, tipo);
        ps.setString(3, descripcion);
        ps.executeUpdate();
        javax.swing.JOptionPane.showMessageDialog(null, "Deporte insertado correctamente.");
        ps.close();
    } catch (SQLException e) {
        javax.swing.JOptionPane.showMessageDialog(null, "Error al insertar deporte: " + e.getMessage());
    } finally {
        desconectar();
    }
}

public void modificarDeporte(int idDeporte, String nombre, String tipo, String descripcion) {
    String sql = "UPDATE deporte SET nombre=?, tipo=?, descripcion=? WHERE idDeporte=?";
    try {
        conectar();
        PreparedStatement ps = conexion.prepareStatement(sql);
        ps.setString(1, nombre);
        ps.setString(2, tipo);
        ps.setString(3, descripcion);
        ps.setInt(4, idDeporte);
        ps.executeUpdate();
        javax.swing.JOptionPane.showMessageDialog(null, "Deporte actualizado correctamente.");
        ps.close();
    } catch (SQLException e) {
        javax.swing.JOptionPane.showMessageDialog(null, "Error al actualizar deporte: " + e.getMessage());
    } finally {
        desconectar();
    }
}

public void eliminarDeporte(int idDeporte) {
    String sql = "DELETE FROM deporte WHERE idDeporte=?";
    try {
        conectar();
        PreparedStatement ps = conexion.prepareStatement(sql);
        ps.setInt(1, idDeporte);
        ps.executeUpdate();
        javax.swing.JOptionPane.showMessageDialog(null, "Deporte eliminado correctamente.");
        ps.close();
    } catch (SQLException e) {
        javax.swing.JOptionPane.showMessageDialog(null, "No se puede eliminar el deporte: " + e.getMessage());
    } finally {
        desconectar();
    }
}

public void mostrarDeportes(JTable tabla) {
    DefaultTableModel modelo = (DefaultTableModel) tabla.getModel();
    modelo.setRowCount(0);
    String sql = "SELECT idDeporte, nombre, tipo, descripcion FROM deporte ORDER BY idDeporte";
    try {
        conectar();
        Statement st = conexion.createStatement();
        ResultSet rs = st.executeQuery(sql);
        Object[] arr = new Object[4];
        while (rs.next()) {
            arr[0] = rs.getInt("idDeporte");
            arr[1] = rs.getString("nombre");
            arr[2] = rs.getString("tipo");
            arr[3] = rs.getString("descripcion");
            modelo.addRow(arr);
        }
        rs.close();
        st.close();
        tabla.setModel(modelo);
    } catch (SQLException e) {
        System.out.println("Error al mostrar deportes: " + e.getMessage());
    } finally {
        desconectar();
    }
}

public void mostrarDeporteUnico(JTable tabla, int idDeporte) {
    DefaultTableModel modelo = (DefaultTableModel) tabla.getModel();
    modelo.setRowCount(0);
    String sql = "SELECT idDeporte, nombre, tipo, descripcion FROM deporte WHERE idDeporte=?";
    try {
        conectar();
        PreparedStatement ps = conexion.prepareStatement(sql);
        ps.setInt(1, idDeporte);
        ResultSet rs = ps.executeQuery();
        Object[] arr = new Object[4];
        while (rs.next()) {
            arr[0] = rs.getInt("idDeporte");
            arr[1] = rs.getString("nombre");
            arr[2] = rs.getString("tipo");
            arr[3] = rs.getString("descripcion");
            modelo.addRow(arr);
        }
        rs.close();
        ps.close();
        tabla.setModel(modelo);
    } catch (SQLException e) {
        System.out.println("Error al buscar deporte: " + e.getMessage());
    } finally {
        desconectar();
    }
}

public void llenarComboDeportes(JComboBox<String> combo) {
    combo.removeAllItems();
    combo.addItem("-- Seleccione --");
    String sql = "SELECT idDeporte, nombre FROM deporte ORDER BY idDeporte";
    try {
        conectar();
        Statement st = conexion.createStatement();
        ResultSet rs = st.executeQuery(sql);
        while (rs.next()) {
            combo.addItem(rs.getInt("idDeporte") + " - " + rs.getString("nombre"));
        }
        rs.close();
        st.close();
    } catch (SQLException e) {
        System.out.println("Error al llenar combo: " + e.getMessage());
    } finally {
        desconectar();
    }
}
    
}
