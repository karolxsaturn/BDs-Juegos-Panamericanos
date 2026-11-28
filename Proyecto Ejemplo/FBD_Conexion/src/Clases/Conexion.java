/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Clases;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

public class Conexion {

    Connection oConexion;

    public Conexion() {
        this.oConexion = null;
    }

    public void conectar() {
        try {
            String url = "jdbc:mysql://localhost:3306/hospital?useSSL=false&serverTimezone=UTC";
            String usuario = "root";
            String password = "12345";

            Class.forName("com.mysql.cj.jdbc.Driver");
            oConexion = DriverManager.getConnection(url, usuario, password);
           //System.out.println("¡Conexion exitosa!");

        } catch (ClassNotFoundException ex) {
            System.out.println("No se encontro el controlador de MySQL: " + ex.getMessage());
        } catch (SQLException ex) {
            System.out.println("Error al conectar: " + ex.getMessage());
        }
    }

    public void desconectar() {
        try {
            if (oConexion != null && !oConexion.isClosed()) {
                oConexion.close();
             //   System.out.println("¡Desconexion exitosa!");
            }
        } catch (SQLException ex) {
            System.out.println("Error al cerrar la conexión: " + ex.getMessage());
        }
    }

    // PERSONA: entidad general de la herencia

    public void insertarPersona(int id,String nombre, String fechaNacimiento) {
        String sql = "INSERT INTO Persona (idpersona, nombre, fechaNacimiento) VALUES (?,?, ?)";

        try {
            conectar();
            PreparedStatement ps = oConexion.prepareStatement(sql);
            ps.setInt(1, id);
            ps.setString(2, nombre);
            ps.setString(3, fechaNacimiento);
            ps.executeUpdate();

            System.out.println("Persona insertada correctamente.");
            ps.close();
        } catch (SQLException e) {
            System.out.println("Error al insertar persona: " + e.getMessage());
        } finally {
            desconectar();
        }
    }

    public void modificarPersona(int idPersona, String nombre, String fechaNacimiento) {
        String sql = "UPDATE Persona SET nombre=?, fechaNacimiento=? WHERE idPersona=?";

        try {
            conectar();
            PreparedStatement ps = oConexion.prepareStatement(sql);
            ps.setString(1, nombre);
            ps.setString(2, fechaNacimiento);
            ps.setInt(3, idPersona);
            ps.executeUpdate();

            System.out.println("Persona actualizada correctamente.");
            ps.close();
        } catch (SQLException e) {
            System.out.println("Error al actualizar persona: " + e.getMessage());
        } finally {
            desconectar();
        }
    }

    public void eliminarPersona(int idPersona) {
        String sql = "DELETE FROM Persona WHERE idPersona=?";

        try {
            conectar();
            PreparedStatement ps = oConexion.prepareStatement(sql);
            ps.setInt(1, idPersona);
            ps.executeUpdate();

            System.out.println("Persona eliminada correctamente.");
            ps.close();
        } catch (SQLException e) {
            System.out.println("No se puede eliminar la persona. Verifique si tiene registros relacionados: "
                    + e.getMessage());
        } finally {
            desconectar();
        }
    }

    public void mostrarPersonas(int id,JTable tabla) {
        DefaultTableModel modelo = (DefaultTableModel) tabla.getModel();
        modelo.setRowCount(0);

        String sql = "SELECT nombre, fechaNacimiento FROM Persona WHERE idpersona='"+id+"'";

        try {
            conectar();
            Statement st = oConexion.createStatement();
            ResultSet rs = st.executeQuery(sql);

            Object[] arr = new Object[2];

            while (rs.next()) {
                arr[0] = rs.getString("nombre");
                arr[1] = rs.getDate("FechaNacimiento");
                modelo.addRow(arr);
            }

            rs.close();
            st.close();
            tabla.setModel(modelo);

        } catch (SQLException e) {
            System.out.println("Error al mostrar personas: " + e.getMessage());
        } finally {
            desconectar();
        }
    }

    public void mostrarPersonaUnica(JTable tabla, int idPersona) {
        DefaultTableModel modelo = (DefaultTableModel) tabla.getModel();
        modelo.setRowCount(0);

        String sql = "SELECT idPersona, nombre, fechaNacimiento "
                   + "FROM Persona WHERE idPersona=?";

        try {
            conectar();
            PreparedStatement ps = oConexion.prepareStatement(sql);
            ps.setInt(1, idPersona);
            ResultSet rs = ps.executeQuery();

            Object[] arr = new Object[3];

            while (rs.next()) {
                arr[0] = rs.getInt("idPersona");
                arr[1] = rs.getString("nombre");
                arr[2] = rs.getDate("fechaNacimiento");
                modelo.addRow(arr);
            }

            rs.close();
            ps.close();
            tabla.setModel(modelo);

        } catch (SQLException e) {
            System.out.println("Error al buscar persona: " + e.getMessage());
        } finally {
            desconectar();
        }
    }

    // PACIENTE: tabla especializada que hereda de Persona

    public void insertarPaciente(int idPersona) {
        String sql = "INSERT INTO Paciente (idPersona) VALUES (?)";

        try {
            conectar();
            PreparedStatement ps = oConexion.prepareStatement(sql);
            ps.setInt(1, idPersona);
            ps.executeUpdate();

            System.out.println("Paciente registrado correctamente.");
            ps.close();
        } catch (SQLException e) {
            System.out.println("Error al registrar paciente: " + e.getMessage());
        } finally {
            desconectar();
        }
    }

    // MEDICO: tabla especializada que hereda de Persona.
    // idSupervisor puede ser null cuando el medico no tiene supervisor.

    public void insertarMedico(int idPersona, Integer idSupervisor) {
        String sql = "INSERT INTO Medico (idPersona, idSupervisor) VALUES (?, ?)";

        try {
            conectar();
            PreparedStatement ps = oConexion.prepareStatement(sql);
            ps.setInt(1, idPersona);

            if (idSupervisor == null) {
                ps.setNull(2, java.sql.Types.INTEGER);
            } else {
                ps.setInt(2, idSupervisor);
            }

            ps.executeUpdate();

            System.out.println("Medico registrado correctamente.");
            ps.close();
        } catch (SQLException e) {
            System.out.println("Error al registrar medico: " + e.getMessage());
        } finally {
            desconectar();
        }
    }

    public void modificarSupervisor(int idMedico, Integer idSupervisor) {
        String sql = "UPDATE Medico SET idSupervisor=? WHERE idPersona=?";

        try {
            conectar();
            PreparedStatement ps = oConexion.prepareStatement(sql);

            if (idSupervisor == null) {
                ps.setNull(1, java.sql.Types.INTEGER);
            } else {
                ps.setInt(1, idSupervisor);
            }

            ps.setInt(2, idMedico);
            ps.executeUpdate();

            System.out.println("Supervisor actualizado correctamente.");
            ps.close();
        } catch (SQLException e) {
            System.out.println("Error al actualizar supervisor: " + e.getMessage());
        } finally {
            desconectar();
        }
    }

    // TELEFONO: atributo multivaluado de Paciente

    public void insertarTelefono(int idPaciente, String numTelefono) {
        String sql = "INSERT INTO Telefono (idPaciente, numTelefono) VALUES (?, ?)";

        try {
            conectar();
            PreparedStatement ps = oConexion.prepareStatement(sql);
            ps.setInt(1, idPaciente);
            ps.setString(2, numTelefono);
            ps.executeUpdate();

            System.out.println("Telefono insertado correctamente.");
            ps.close();
        } catch (SQLException e) {
            System.out.println("Error al insertar telefono: " + e.getMessage());
        } finally {
            desconectar();
        }
    }

    public void modificarTelefono(int idPaciente, String telefonoAnterior,
                                  String telefonoNuevo) {
        String sql = "UPDATE Telefono SET numTelefono=? "
                   + "WHERE idPaciente=? AND numTelefono=?";

        try {
            conectar();
            PreparedStatement ps = oConexion.prepareStatement(sql);
            ps.setString(1, telefonoNuevo);
            ps.setInt(2, idPaciente);
            ps.setString(3, telefonoAnterior);
            ps.executeUpdate();

            System.out.println("Telefono actualizado correctamente.");
            ps.close();
        } catch (SQLException e) {
            System.out.println("Error al actualizar telefono: " + e.getMessage());
        } finally {
            desconectar();
        }
    }

    public void eliminarTelefono(int idPaciente, String numTelefono) {
        String sql = "DELETE FROM Telefono WHERE idPaciente=? AND numTelefono=?";

        try {
            conectar();
            PreparedStatement ps = oConexion.prepareStatement(sql);
            ps.setInt(1, idPaciente);
            ps.setString(2, numTelefono);
            ps.executeUpdate();

            System.out.println("Telefono eliminado correctamente.");
            ps.close();
        } catch (SQLException e) {
            System.out.println("Error al eliminar telefono: " + e.getMessage());
        } finally {
            desconectar();
        }
    }

    public void mostrarTelefonos(JTable tabla, int idPaciente) {
        DefaultTableModel modelo = (DefaultTableModel) tabla.getModel();
        modelo.setRowCount(0);

        String sql = "SELECT idPaciente, numTelefono FROM Telefono WHERE idPaciente=?";

        try {
            conectar();
            PreparedStatement ps = oConexion.prepareStatement(sql);
            ps.setInt(1, idPaciente);
            ResultSet rs = ps.executeQuery();

            Object[] arr = new Object[2];

            while (rs.next()) {
                arr[0] = rs.getInt("idPaciente");
                arr[1] = rs.getString("numTelefono");
                modelo.addRow(arr);
            }

            rs.close();
            ps.close();

        } catch (SQLException e) {
            System.out.println("Error al mostrar telefonos: " + e.getMessage());
        } finally {
            desconectar();
        }
    }

    // Consulta de personas que ya estan registradas como pacientes

    public void mostrarPacientes(JTable tabla) {
        DefaultTableModel modelo = (DefaultTableModel) tabla.getModel();
        modelo.setRowCount(0);

        String sql = "SELECT p.idPersona, p.nombre, p.fechaNacimiento "
                   + "FROM Persona p INNER JOIN Paciente pa "
                   + "ON p.idPersona = pa.idPersona";

        try {
            conectar();
            Statement st = oConexion.createStatement();
            ResultSet rs = st.executeQuery(sql);

            Object[] arr = new Object[3];

            while (rs.next()) {
                arr[0] = rs.getInt("idPersona");
                arr[1] = rs.getString("nombre");
                arr[2] = rs.getDate("fechaNacimiento");
                modelo.addRow(arr);
            }

            rs.close();
            st.close();

        } catch (SQLException e) {
            System.out.println("Error al mostrar pacientes: " + e.getMessage());
        } finally {
            desconectar();
        }
    }

    // Consulta de personas que ya estan registradas como medicos

    public void mostrarMedicos(JTable tabla) {
        DefaultTableModel modelo = (DefaultTableModel) tabla.getModel();
        modelo.setRowCount(0);

        String sql = "SELECT p.idPersona, p.nombre, m.idSupervisor "
                   + "FROM Persona p INNER JOIN Medico m "
                   + "ON p.idPersona = m.idPersona";

        try {
            conectar();
            Statement st = oConexion.createStatement();
            ResultSet rs = st.executeQuery(sql);

            Object[] arr = new Object[3];

            while (rs.next()) {
                arr[0] = rs.getInt("idPersona");
                arr[1] = rs.getString("nombre");
                arr[2] = rs.getObject("idSupervisor");
                modelo.addRow(arr);
            }

            rs.close();
            st.close();

        } catch (SQLException e) {
            System.out.println("Error al mostrar medicos: " + e.getMessage());
        } finally {
            desconectar();
        }
    }
}
