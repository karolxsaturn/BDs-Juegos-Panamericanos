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

    public Conexion() {
        this.conexion = null;
    }

    //metodo para conectar
    public void conectar() {
        try {
            String url = "jdbc:mysql://localhost:3306/juegosPanamericanos?useSSL=false&serverTimezone=UTC";
            String usuario = "panamericanos";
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
    public void insertarPais(String nombre, String abrev, String subRegion) {
        String sql = "insert into pais(nombre, abrev,subRegion) values (?,?,?)";

        try {
            conectar();
            PreparedStatement ps = conexion.prepareStatement(sql);
            ps.setString(1, nombre);
            ps.setString(2, abrev);
            ps.setString(3, subRegion);
            ps.executeUpdate();

            JOptionPane.showMessageDialog(null, "País registrado exitosamente.");
            ps.close();

        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Lo sentimos, ocurrio un error al registrar el País.");
        } finally {
            desconectar();
        }
    }

    //metodo para mostrar todos los paises
    public void mostrarPaises(JTable tabla) {
        DefaultTableModel modelo = (DefaultTableModel) tabla.getModel();
        modelo.setRowCount(0);
        String sql = "select idPais, nombre, abrev, subRegion from pais order by idPais";

        try {
            conectar();
            PreparedStatement ps = conexion.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                modelo.addRow(new Object[]{rs.getInt("idPais"), rs.getString("nombre"),
                    rs.getString("abrev"), rs.getString("subRegion")});
            }
            rs.close();
            ps.close();
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Error al mostrar los países: " + ex.getMessage());
        } finally {
            desconectar();
        }
    }

    //mostrar un país por su id
    public void mostrarPaisPorId(JTable tabla, int idPais) {
        DefaultTableModel modelo = (DefaultTableModel) tabla.getModel();
        modelo.setRowCount(0);
        String sql = "select idPais, nombre, abrev, subRegion from pais where idPais = ?";

        try {
            conectar();
            PreparedStatement ps = conexion.prepareStatement(sql);
            ps.setInt(1, idPais);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                modelo.addRow(new Object[]{rs.getInt("idPais"), rs.getString("nombre"),
                    rs.getString("abrev"), rs.getString("subRegion")});
            } else {
                JOptionPane.showMessageDialog(null, "No existe un país con ese ID.");
            }
            rs.close();
            ps.close();
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Error al buscar el país: " + ex.getMessage());
        } finally {
            desconectar();
        }
    }

    //actualizar un país 
    public void actualizarPais(int idPais, String nombre, String abrev, String subRegion) {
        String sql = "update pais set nombre = ?, abrev = ?, subRegion = ? where idPais = ?";

        try {
            conectar();
            PreparedStatement ps = conexion.prepareStatement(sql);
            ps.setString(1, nombre);
            ps.setString(2, abrev);
            ps.setString(3, subRegion);
            ps.setInt(4, idPais);
            ps.executeUpdate();

            JOptionPane.showMessageDialog(null, "País actualizado exitosamente.");
            ps.close();
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Error al actualizar el país: " + ex.getMessage());
        } finally {
            desconectar();
        }
    }

    //metodo para eliminar un país
    public void eliminarPais(int idPais) {
        String sql = "delete from pais where idPais = ?";

        try {
            conectar();
            PreparedStatement ps = conexion.prepareStatement(sql);
            ps.setInt(1, idPais);
            int filas = ps.executeUpdate();

            if (filas > 0) {
                JOptionPane.showMessageDialog(null, "País eliminado exitosamente.");
            } else {
                JOptionPane.showMessageDialog(null, "No se encontró el país.");
            }
            ps.close();

        } catch (SQLException ex) {
            if (ex.getErrorCode() == 1451) {
                JOptionPane.showMessageDialog(null, "No se puede eliminar: hay personas registradas con este país.");
            } else {
                JOptionPane.showMessageDialog(null, "Error al eliminar el país: " + ex.getMessage());
            }
        } finally {
            desconectar();
        }
    }

    //pasar el id de los paises al combobox
    public void cargarIdsPaises(JComboBox<String> combo) {
        String sql = "select idPais, nombre from pais order by idPais";
        try {
            conectar();
            PreparedStatement ps = conexion.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            //limpia del indice 1 en adelante
            while (combo.getItemCount() > 1) {
                combo.removeItemAt(1);
            }
            while (rs.next()) {
                combo.addItem(rs.getInt("idPais") + "");
            }
            rs.close();
            ps.close();
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Error al cargar los países: " + ex.getMessage());
        } finally {
            desconectar();
        }
    }

    //obtiene los datos de un país por su id
    public String[] obtenerPais(int idPais) {
        String sql = "select nombre, abrev, subRegion from pais where idPais = ?";
        String[] datos = null;

        try {
            conectar();
            PreparedStatement ps = conexion.prepareStatement(sql);
            ps.setInt(1, idPais);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                datos = new String[]{rs.getString("nombre"), rs.getString("abrev"), rs.getString("subRegion")};
            }
            rs.close();
            ps.close();
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Error al obtener el país: " + ex.getMessage());
        } finally {
            desconectar();
        }
        return datos;
    }

    //lena un comobox con los paises que ya estan en la tabla
    public void cargarPaisesConNombre(JComboBox<String> combo) {
        String sql = "SELECT nombre FROM pais ORDER BY idPais";
        try {
            conectar();
            PreparedStatement ps = conexion.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            //limpia del indice 1 en adelante
            while (combo.getItemCount() > 1) {
                combo.removeItemAt(1);
            }
            while (rs.next()) {
                combo.addItem(rs.getString("nombre"));
            }
            rs.close();
            ps.close();
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Error al cargar los países: " + ex.getMessage());
        } finally {
            desconectar();
        }
    }

    //busca un pais por su nombre y da su id 
    public int obtenerIdPaisPorNombre(String nombrePais) {
        String sql = "SELECT idPais FROM pais WHERE nombre = ?";
        int id = -1;
        try {
            conectar();
            PreparedStatement ps = conexion.prepareStatement(sql);
            ps.setString(1, nombrePais);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                id = rs.getInt("idPais");
            }
            rs.close();
            ps.close();
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Error al buscar el país: " + ex.getMessage());
        } finally {
            desconectar();
        }
        return id;
    }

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
            JOptionPane.showMessageDialog(null, "Deporte insertado correctamente.");
            ps.close();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al insertar deporte: " + e.getMessage());
        } finally {
            desconectar();
        }
    }

    //metodo para actualizar un deporte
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
            JOptionPane.showMessageDialog(null, "Deporte actualizado correctamente.");
            ps.close();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al actualizar deporte: " + e.getMessage());
        } finally {
            desconectar();
        }
    }

    //metodo para eliminar el deporte
    public void eliminarDeporte(int idDeporte) {
        String sql = "DELETE FROM deporte WHERE idDeporte=?";
        try {
            conectar();
            PreparedStatement ps = conexion.prepareStatement(sql);
            ps.setInt(1, idDeporte);
            ps.executeUpdate();
            JOptionPane.showMessageDialog(null, "Deporte eliminado correctamente.");
            ps.close();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "No se puede eliminar el deporte: " + e.getMessage());
        } finally {
            desconectar();
        }
    }

    //metodo para mostrar todos los deportes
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

    //metodo para mostrar un deporte por su id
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

    //llenar el comobobox de deporte
    public void llenarComboDeportes(JComboBox<String> combo) {
        String sql = "SELECT idDeporte, nombre FROM deporte ORDER BY idDeporte";
        try {
            conectar();
            Statement st = conexion.createStatement();
            ResultSet rs = st.executeQuery(sql);
            //limpia del indice 1 en adelante
            while (combo.getItemCount() > 1) {
                combo.removeItemAt(1);
            }
            while (rs.next()) {
                combo.addItem(rs.getInt("idDeporte") + "");
            }
            rs.close();
            st.close();
        } catch (SQLException e) {
            System.out.println("Error al llenar combo: " + e.getMessage());
        } finally {
            desconectar();
        }
    }

    //metodo para crear una sede
    public void insertarSede(String nombSede, double presupuesto, String primNom, String segNom, String primApe, String segApe) {
        String sql = "insert into sede(nombSede, presupuesto, primNom, segNom, primApe, segApe) values (?,?,?,?,?,?)";
        try {
            conectar();
            PreparedStatement ps = conexion.prepareStatement(sql);
            ps.setString(1, nombSede);
            ps.setDouble(2, presupuesto);
            ps.setString(3, primNom);
            ps.setString(4, segNom);
            ps.setString(5, primApe);
            ps.setString(6, segApe);
            ps.executeUpdate();

            JOptionPane.showMessageDialog(null, "Sede registrada exitosamente.");
            ps.close();

        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Lo sentimos, ocurrio un error al registrar el País.");
        } finally {
            desconectar();
        }
    }

    //metodo para mostrar todos las sedes
    public void mostrarSede(JTable tabla) {
        DefaultTableModel modelo = (DefaultTableModel) tabla.getModel();
        modelo.setRowCount(0);
        String sql = "select idSede, presupuesto, nombSede,concat_ws(' ', primNom, nullif(segNom, ''), primApe, nullif(segApe, '')) as responsable from sede order by idSede";
        try {
            conectar();
            PreparedStatement ps = conexion.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                modelo.addRow(new Object[]{rs.getInt("idSede"), rs.getString("nombSede"), rs.getDouble("presupuesto"), rs.getString("responsable")});
            }
            rs.close();
            ps.close();
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Error al mostrar las sedes: " + ex.getMessage());
        } finally {
            desconectar();
        }
    }

    //metodo para mostrar una sede por su id
    public void mostrarSedePorId(JTable tabla, int idSede) {
        DefaultTableModel modelo = (DefaultTableModel) tabla.getModel();
        modelo.setRowCount(0);
        String sql = "select idSede, presupuesto, nombSede, concat_ws(' ', primNom, nullif(segNom, ''), primApe, nullif(segApe, '')) as responsable from sede where idSede = ?";
        try {
            conectar();
            PreparedStatement ps = conexion.prepareStatement(sql);
            ps.setInt(1, idSede);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                modelo.addRow(new Object[]{rs.getInt("idSede"), rs.getDouble("presupuesto"), rs.getString("nombSede"), rs.getString("responsable")});
            } else {
                JOptionPane.showMessageDialog(null, "No existe una sede con ese ID.");
            }
            rs.close();
            ps.close();
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Error al buscar la sede: " + ex.getMessage());
        } finally {
            desconectar();
        }
    }

    //pasar el id de las sedes al combobox
    public void cargarIdsSedes(JComboBox<String> combo) {
        String sql = "select idSede from sede order by idSede";
        try {
            conectar();
            PreparedStatement ps = conexion.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            //limpia del indice 1 en adelante
            while (combo.getItemCount() > 1) {
                combo.removeItemAt(1);
            }
            while (rs.next()) {
                combo.addItem(rs.getInt("idSede") + "");
            }
            rs.close();
            ps.close();
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Error al cargar los países: " + ex.getMessage());
        } finally {
            desconectar();
        }
    }

    //metodo para eliminar sedes
    public void eliminarSede(int idSede) {
        String sql = "delete from sede where idSede = ?";

        try {
            conectar();
            PreparedStatement ps = conexion.prepareStatement(sql);
            ps.setInt(1, idSede);
            int filas = ps.executeUpdate();

            if (filas > 0) {
                JOptionPane.showMessageDialog(null, "Sede eliminada exitosamente.");
            } else {
                JOptionPane.showMessageDialog(null, "No se encontró la Sede.");
            }
            ps.close();

        } catch (SQLException ex) {
            if (ex.getErrorCode() == 1451) {
                JOptionPane.showMessageDialog(null, "No se puede eliminar: hay instalaciones registradas en esta Sede.");
            } else {
                JOptionPane.showMessageDialog(null, "Error al eliminar la Sede: " + ex.getMessage());
            }
        } finally {
            desconectar();
        }
    }

    //obtiene los datos de una sede por su id
    public String[] obtenerSede(int idSede) {
        String sql = "select nombSede, presupuesto, primNom, segNom, primApe, segApe from sede where idSede = ?";
        String[] datos = null;

        try {
            conectar();
            PreparedStatement ps = conexion.prepareStatement(sql);
            ps.setInt(1, idSede);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                datos = new String[]{rs.getString("nombSede"), rs.getString("presupuesto"), rs.getString("primNom"), rs.getString("segNom"), rs.getString("primApe"), rs.getString("SegApe")};
            }
            rs.close();
            ps.close();
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Error al obtener el país: " + ex.getMessage());
        } finally {
            desconectar();
        }
        return datos;
    }

    //actualizar una sede 
    public void actualizarSede(int idSede, String nombSede, double presupuesto, String primNom,
            String segNom, String primApe, String segApe) {
        String sql = "update sede set nombSede = ?, presupuesto = ?, primNom = ?, segNom = ?, "
                + "primApe = ?, segApe = ? where idSede = ?";

        try {
            conectar();
            PreparedStatement ps = conexion.prepareStatement(sql);
            ps.setString(1, nombSede);
            ps.setDouble(2, presupuesto);
            ps.setString(3, primNom);

            // segNom y segApe son opcionales: si vienen vacíos se guarda null
            if (segNom == null || segNom.trim().isEmpty()) {
                ps.setNull(4, java.sql.Types.VARCHAR);
            } else {
                ps.setString(4, segNom);
            }

            ps.setString(5, primApe);

            if (segApe == null || segApe.trim().isEmpty()) {
                ps.setNull(6, java.sql.Types.VARCHAR);
            } else {
                ps.setString(6, segApe);
            }

            ps.setInt(7, idSede);
            int filas = ps.executeUpdate();

            if (filas > 0) {
                JOptionPane.showMessageDialog(null, "Sede actualizada exitosamente.");
            } else {
                JOptionPane.showMessageDialog(null, "No se encontró la sede.");
            }
            ps.close();
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Error al actualizar la sede: " + ex.getMessage());
        } finally {
            desconectar();
        }
    }

    //metodo para crear persona
    public void insertarPersona(String primNom, String segNom, String primApe, String segApe,
            String fechaNac, String sexo, int idPais, String nacionalidad,
            String tel1, String tel2, String idioma1, String idioma2) {
        String sql = "INSERT INTO persona (primNom, segNom, primApe, segApe, fechaNac, sexo, idPais, nacionalidad) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        try {
            conectar();
            PreparedStatement ps = conexion.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            ps.setString(1, primNom);
            if (segNom.equals("")) {
                ps.setNull(2, java.sql.Types.VARCHAR);
            } else {
                ps.setString(2, segNom);
            }
            ps.setString(3, primApe);
            if (segApe.equals("")) {
                ps.setNull(4, java.sql.Types.VARCHAR);
            } else {
                ps.setString(4, segApe);
            }
            ps.setString(5, fechaNac);
            ps.setString(6, sexo);
            ps.setInt(7, idPais);
            ps.setString(8, nacionalidad);
            ps.executeUpdate();

            //obtiene el idPersona recien generado para guardar sus telefonos e idiomas
            ResultSet rsId = ps.getGeneratedKeys();
            int idGenerado = -1;
            if (rsId.next()) {
                idGenerado = rsId.getInt(1);
            }
            rsId.close();
            ps.close();

            if (idGenerado != -1) {
                if (!tel1.equals("")) {
                    PreparedStatement psTel1 = conexion.prepareStatement(
                            "INSERT INTO persona_telefono (idPersona, telefono) VALUES (?, ?)");
                    psTel1.setInt(1, idGenerado);
                    psTel1.setString(2, tel1);
                    psTel1.executeUpdate();
                    psTel1.close();
                }
                if (!tel2.equals("") && !tel2.equals(tel1)) {
                    PreparedStatement psTel2 = conexion.prepareStatement(
                            "INSERT INTO persona_telefono (idPersona, telefono) VALUES (?, ?)");
                    psTel2.setInt(1, idGenerado);
                    psTel2.setString(2, tel2);
                    psTel2.executeUpdate();
                    psTel2.close();
                }
                if (!idioma1.equals("")) {
                    PreparedStatement psId1 = conexion.prepareStatement(
                            "INSERT INTO persona_idioma (idPersona, idioma) VALUES (?, ?)");
                    psId1.setInt(1, idGenerado);
                    psId1.setString(2, idioma1);
                    psId1.executeUpdate();
                    psId1.close();
                }
                if (!idioma2.equals("") && !idioma2.equals(idioma1)) {
                    PreparedStatement psId2 = conexion.prepareStatement(
                            "INSERT INTO persona_idioma (idPersona, idioma) VALUES (?, ?)");
                    psId2.setInt(1, idGenerado);
                    psId2.setString(2, idioma2);
                    psId2.executeUpdate();
                    psId2.close();
                }
            }

            JOptionPane.showMessageDialog(null, "Persona insertada correctamente.");

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al insertar persona: " + e.getMessage());
        } finally {
            desconectar();
        }
    }

    //metodo para actualizar persona
    public void actualizarPersona(int idPersona, String primNom, String segNom, String primApe, String segApe,
            String fechaNac, String sexo, int idPais, String nacionalidad,
            String tel1, String tel2, String idioma1, String idioma2) {
        String sql = "UPDATE persona SET primNom=?, segNom=?, primApe=?, segApe=?, fechaNac=?, sexo=?, idPais=?, nacionalidad=? WHERE idPersona=?";

        try {
            conectar();
            PreparedStatement ps = conexion.prepareStatement(sql);
            ps.setString(1, primNom);
            if (segNom.equals("")) {
                ps.setNull(2, java.sql.Types.VARCHAR);
            } else {
                ps.setString(2, segNom);
            }
            ps.setString(3, primApe);
            if (segApe.equals("")) {
                ps.setNull(4, java.sql.Types.VARCHAR);
            } else {
                ps.setString(4, segApe);
            }
            ps.setString(5, fechaNac);
            ps.setString(6, sexo);
            ps.setInt(7, idPais);
            ps.setString(8, nacionalidad);
            ps.setInt(9, idPersona);
            ps.executeUpdate();
            ps.close();

            //reemplaza telefonos
            PreparedStatement delTel = conexion.prepareStatement(
                    "DELETE FROM persona_telefono WHERE idPersona=?");
            delTel.setInt(1, idPersona);
            delTel.executeUpdate();
            delTel.close();

            if (!tel1.equals("")) {
                PreparedStatement psTel1 = conexion.prepareStatement(
                        "INSERT INTO persona_telefono (idPersona, telefono) VALUES (?, ?)");
                psTel1.setInt(1, idPersona);
                psTel1.setString(2, tel1);
                psTel1.executeUpdate();
                psTel1.close();
            }
            if (!tel2.equals("") && !tel2.equals(tel1)) {
                PreparedStatement psTel2 = conexion.prepareStatement(
                        "INSERT INTO persona_telefono (idPersona, telefono) VALUES (?, ?)");
                psTel2.setInt(1, idPersona);
                psTel2.setString(2, tel2);
                psTel2.executeUpdate();
                psTel2.close();
            }

            //reemplaza idiomas
            PreparedStatement delId = conexion.prepareStatement(
                    "DELETE FROM persona_idioma WHERE idPersona=?");
            delId.setInt(1, idPersona);
            delId.executeUpdate();
            delId.close();

            if (!idioma1.equals("")) {
                PreparedStatement psId1 = conexion.prepareStatement(
                        "INSERT INTO persona_idioma (idPersona, idioma) VALUES (?, ?)");
                psId1.setInt(1, idPersona);
                psId1.setString(2, idioma1);
                psId1.executeUpdate();
                psId1.close();
            }
            if (!idioma2.equals("") && !idioma2.equals(idioma1)) {
                PreparedStatement psId2 = conexion.prepareStatement(
                        "INSERT INTO persona_idioma (idPersona, idioma) VALUES (?, ?)");
                psId2.setInt(1, idPersona);
                psId2.setString(2, idioma2);
                psId2.executeUpdate();
                psId2.close();
            }

            JOptionPane.showMessageDialog(null, "Persona actualizada correctamente.");

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al actualizar persona: " + e.getMessage());
        } finally {
            desconectar();
        }
    }

    //metodo para eliminar persona
    public void eliminarPersona(int idPersona) {
        String sql = "DELETE FROM persona WHERE idPersona=?";
        try {
            conectar();
            PreparedStatement ps = conexion.prepareStatement(sql);
            ps.setInt(1, idPersona);
            ps.executeUpdate();
            JOptionPane.showMessageDialog(null, "Persona eliminada correctamente.");
            ps.close();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "No se puede eliminar la persona (tiene registros asociados): " + e.getMessage());
        } finally {
            desconectar();
        }
    }

    //metodo para mostrar personas
    public void mostrarPersonas(JTable tabla) {
        DefaultTableModel modelo = (DefaultTableModel) tabla.getModel();
        modelo.setRowCount(0);
        String sql = "SELECT p.idPersona,"
                + "CONCAT_WS(' ', p.primNom, p.segNom, p.primApe, p.segApe) AS nombreCompleto, "
                + " p.fechaNac, pa.nombre AS pais, p.sexo, p.nacionalidad, "
                + "GROUP_CONCAT(DISTINCT pt.telefono SEPARATOR ', ') AS telefonos, "
                + "GROUP_CONCAT(DISTINCT pi.idioma SEPARATOR ', ') AS idiomas "
                + "FROM persona p "
                + "INNER JOIN pais pa ON p.idPais = pa.idPais "
                + "LEFT JOIN persona_telefono pt ON p.idPersona = pt.idPersona "
                + "LEFT JOIN persona_idioma pi ON p.idPersona = pi.idPersona "
                + "GROUP BY p.idPersona ORDER BY p.idPersona";
        try {
            conectar();
            Statement st = conexion.createStatement();
            ResultSet rs = st.executeQuery(sql);
            Object[] arr = new Object[8];
            while (rs.next()) {
                arr[0] = rs.getInt("idPersona");
                arr[1] = rs.getString("nombreCompleto");
                arr[2] = rs.getDate("fechaNac");
                arr[3] = rs.getString("pais");
                arr[4] = rs.getString("sexo");
                arr[5] = rs.getString("nacionalidad");
                arr[6] = rs.getString("telefonos");
                arr[7] = rs.getString("idiomas");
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

    //metodo para mostrar 1 persona por su id
    public void mostrarPersonaPorId(JTable tabla, int idPersona) {
        DefaultTableModel modelo = (DefaultTableModel) tabla.getModel();
        modelo.setRowCount(0);
        String sql = "SELECT p.idPersona,"
                + "CONCAT_WS(' ', p.primNom, p.segNom, p.primApe, p.segApe) AS nombreCompleto, "
                + "p.fechaNac, pa.nombre AS pais, p.sexo, p.nacionalidad, "
                + "GROUP_CONCAT(DISTINCT pt.telefono SEPARATOR ', ') AS telefonos, "
                + "GROUP_CONCAT(DISTINCT pi.idioma SEPARATOR ', ') AS idiomas "
                + "FROM persona p "
                + "INNER JOIN pais pa ON p.idPais = pa.idPais "
                + "LEFT JOIN persona_telefono pt ON p.idPersona = pt.idPersona "
                + "LEFT JOIN persona_idioma pi ON p.idPersona = pi.idPersona "
                + "WHERE p.idPersona = ? "
                + "GROUP BY p.idPersona ORDER BY p.idPersona";
        try {
            conectar();
            PreparedStatement ps = conexion.prepareStatement(sql);
            ps.setInt(1, idPersona);
            ResultSet rs = ps.executeQuery();
            Object[] arr = new Object[8];
            while (rs.next()) {
                arr[0] = rs.getInt("idPersona");
                arr[1] = rs.getString("nombreCompleto");
                arr[2] = rs.getDate("fechaNac");
                arr[3] = rs.getString("pais");
                arr[4] = rs.getString("sexo");
                arr[5] = rs.getString("nacionalidad");
                arr[6] = rs.getString("telefonos");
                arr[7] = rs.getString("idiomas");
                modelo.addRow(arr);
            }
            rs.close();
            ps.close();
            tabla.setModel(modelo);
        } catch (SQLException e) {
            System.out.println("Error al mostrar persona por ID: " + e.getMessage());
        } finally {
            desconectar();
        }
    }

    //pasa los id's de las personas
    public void cargarIdsPersonas(JComboBox<String> combo) {
        String sql = "SELECT idPersona FROM persona ORDER BY idPersona";
        try {
            conectar();
            PreparedStatement ps = conexion.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            //limpia del indice 1 en adelante
            while (combo.getItemCount() > 1) {
                combo.removeItemAt(1);
            }
            while (rs.next()) {
                combo.addItem(rs.getInt("idPersona") + "");
            }
            rs.close();
            ps.close();
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Error al cargar los IDs de personas: " + ex.getMessage());
        } finally {
            desconectar();
        }
    }

    public String[] obtenerPersona(int idPersona) {
        String sql = "SELECT primNom, segNom, primApe, segApe, fechaNac, sexo,"
                + " idPais, nacionalidad FROM persona WHERE idPersona = ?";
        String[] datos = null;
        try {
            conectar();
            PreparedStatement ps = conexion.prepareStatement(sql);
            ps.setInt(1, idPersona);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                String segN = rs.getString("segNom");
                String segA = rs.getString("segApe");
                if (segN == null) {
                    segN = "";
                }
                if (segA == null) {
                    segA = "";
                }
                datos = new String[]{
                    rs.getString("primNom"),
                    segN,
                    rs.getString("primApe"),
                    segA,
                    rs.getString("fechaNac"),
                    rs.getString("sexo"),
                    rs.getInt("idPais") + "",
                    rs.getString("nacionalidad"),
                    "", "", "", ""
                };
            }
            rs.close();
            ps.close();

            if (datos != null) {
                PreparedStatement psTel = conexion.prepareStatement(
                        "SELECT telefono FROM persona_telefono WHERE idPersona = ? LIMIT 2");
                psTel.setInt(1, idPersona);
                ResultSet rsTel = psTel.executeQuery();
                int idxTel = 8;
                while (rsTel.next() && idxTel <= 9) {
                    datos[idxTel] = rsTel.getString("telefono");
                    idxTel++;
                }
                rsTel.close();
                psTel.close();

                PreparedStatement psId = conexion.prepareStatement(""
                        + "SELECT idioma FROM persona_idioma WHERE idPersona = ? LIMIT 2");
                psId.setInt(1, idPersona);
                ResultSet rsId = psId.executeQuery();
                int idxId = 10;
                while (rsId.next() && idxId <= 11) {
                    datos[idxId] = rsId.getString("idioma");
                    idxId++;
                }
                rsId.close();
                psId.close();
            }

        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Error al obtener la persona: " + ex.getMessage());
        } finally {
            desconectar();
        }
        return datos;
    }

    //llena el combo con las personas que aún no son atletas
    public void cargarPersonasSinAtleta(JComboBox<String> combo) {
        String sql = "select p.idPersona, "
                + "concat_ws(' ', p.primNom, nullif(p.segNom, ''), p.primApe, nullif(p.segApe, '')) as nombre "
                + "from persona p "
                + "where p.idPersona not in (select idPersona from atleta) "
                + "order by p.idPersona";

        try {
            conectar();
            PreparedStatement ps = conexion.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            combo.removeAllItems();
            combo.addItem("Seleccione aquí");
            while (rs.next()) {
                combo.addItem(rs.getInt("idPersona") + " - " + rs.getString("nombre"));
            }
            rs.close();
            ps.close();
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Error al cargar las personas: " + ex.getMessage());
        } finally {
            desconectar();
        }
    }

    //metodo para crear un atleta
    public void insertarAtleta(int idPersona, String estatura, String peso) {
        String sql = "insert into atleta(idPersona, estatura, peso) values (?, ?, ?)";

        try {
            conectar();
            PreparedStatement ps = conexion.prepareStatement(sql);
            ps.setInt(1, idPersona);
            ps.setBigDecimal(2, new java.math.BigDecimal(estatura));
            ps.setBigDecimal(3, new java.math.BigDecimal(peso));
            ps.executeUpdate();

            JOptionPane.showMessageDialog(null, "Atleta registrado exitosamente.");
            ps.close();

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(null, "La estatura y el peso deben ser números.");
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Error al registrar el atleta: " + ex.getMessage());
        } finally {
            desconectar();
        }
    }

    //llena el combo con los ids de los atletas registrados
    public void cargarIdsAtletas(JComboBox<String> combo) {
        String sql = "select idAtleta from atleta order by idAtleta";

        try {
            conectar();
            PreparedStatement ps = conexion.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            combo.removeAllItems();
            combo.addItem("Seleccione aquí");
            while (rs.next()) {
                combo.addItem(rs.getInt("idAtleta") + "");
            }
            rs.close();
            ps.close();
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Error al cargar los atletas: " + ex.getMessage());
        } finally {
            desconectar();
        }
    }

    //obtiene los datos de un atleta por su id: {nombre, estatura, peso}
    public String[] obtenerAtleta(int idAtleta) {
        String sql = "select concat_ws(' ', p.primNom, nullif(p.segNom, ''), p.primApe, nullif(p.segApe, '')) as nombre, a.estatura, a.peso from atleta a inner join persona p on a.idPersona = p.idPersona where a.idAtleta = ?";
        String[] datos = null;

        try {
            conectar();
            PreparedStatement ps = conexion.prepareStatement(sql);
            ps.setInt(1, idAtleta);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                datos = new String[]{rs.getString("nombre"), rs.getString("estatura"), rs.getString("peso")};
            }
            rs.close();
            ps.close();
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Error al obtener el atleta: " + ex.getMessage());
        } finally {
            desconectar();
        }
        return datos;
    }

    //actualizar un atleta 
    public void actualizarAtleta(int idAtleta, String estatura, String peso) {
        String sql = "update atleta set estatura = ?, peso = ? where idAtleta = ?";

        try {
            conectar();
            PreparedStatement ps = conexion.prepareStatement(sql);
            ps.setBigDecimal(1, new java.math.BigDecimal(estatura));
            ps.setBigDecimal(2, new java.math.BigDecimal(peso));
            ps.setInt(3, idAtleta);
            int filas = ps.executeUpdate();

            if (filas > 0) {
                JOptionPane.showMessageDialog(null, "Atleta actualizado exitosamente.");
            } else {
                JOptionPane.showMessageDialog(null, "No se encontró el atleta.");
            }
            ps.close();

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(null, "La estatura y el peso deben ser números.");
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Error al actualizar el atleta: " + ex.getMessage());
        } finally {
            desconectar();
        }
    }

    //metodo para mostrar todos los atletas con los datos de su persona
    public void mostrarAtletas(JTable tabla) {
        DefaultTableModel modelo = (DefaultTableModel) tabla.getModel();
        modelo.setRowCount(0);
        String sql = "select a.idAtleta, concat_ws(' ', p.primNom, nullif(p.segNom, ''), p.primApe, nullif(p.segApe, '')) as nombre, p.fechaNac, p.sexo, p.nacionalidad, pa.nombre as pais, a.estatura, a.peso from atleta a inner join persona p on a.idPersona = p.idPersona inner join pais pa on p.idPais = pa.idPais order by a.idAtleta";

        try {
            conectar();
            PreparedStatement ps = conexion.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                modelo.addRow(new Object[]{rs.getInt("idAtleta"), rs.getString("nombre"),
                    rs.getDate("fechaNac"), rs.getString("sexo"), rs.getString("nacionalidad"),
                    rs.getString("pais"), rs.getBigDecimal("estatura"), rs.getBigDecimal("peso")});
            }
            rs.close();
            ps.close();
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Error al mostrar los atletas: " + ex.getMessage());
        } finally {
            desconectar();
        }
    }

    //metodo para mostrar un atleta por su id
    public void mostrarAtletaPorId(JTable tabla, int idAtleta) {
        DefaultTableModel modelo = (DefaultTableModel) tabla.getModel();
        modelo.setRowCount(0);
        String sql = "select a.idAtleta, concat_ws(' ', p.primNom, nullif(p.segNom, ''), p.primApe, nullif(p.segApe, '')) as nombre, p.fechaNac, p.sexo, p.nacionalidad, pa.nombre as pais, a.estatura, a.peso from atleta a inner join persona p on a.idPersona = p.idPersona inner join pais pa on p.idPais = pa.idPais where a.idAtleta = ?";

        try {
            conectar();
            PreparedStatement ps = conexion.prepareStatement(sql);
            ps.setInt(1, idAtleta);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                modelo.addRow(new Object[]{rs.getInt("idAtleta"), rs.getString("nombre"),
                    rs.getDate("fechaNac"), rs.getString("sexo"), rs.getString("nacionalidad"),
                    rs.getString("pais"), rs.getBigDecimal("estatura"), rs.getBigDecimal("peso")});
            } else {
                JOptionPane.showMessageDialog(null, "No existe un atleta con ese ID.");
            }
            rs.close();
            ps.close();
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Error al buscar el atleta: " + ex.getMessage());
        } finally {
            desconectar();
        }
    }

    //metodo para eliminar un atleta 
    public void eliminarAtleta(int idAtleta) {
        String sql = "delete from atleta where idAtleta = ?";

        try {
            conectar();
            PreparedStatement ps = conexion.prepareStatement(sql);
            ps.setInt(1, idAtleta);
            int filas = ps.executeUpdate();

            if (filas > 0) {
                JOptionPane.showMessageDialog(null, "Atleta eliminado exitosamente.");
            } else {
                JOptionPane.showMessageDialog(null, "No se encontró el atleta.");
            }
            ps.close();

        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Error al eliminar el atleta: " + ex.getMessage());
        } finally {
            desconectar();
        }
    }

    //llena el combo con las personas que aún no son jueces
    public void cargarPersonasSinJuez(JComboBox<String> combo) {
        String sql = "select p.idPersona, concat_ws(' ', p.primNom, nullif(p.segNom, ''), p.primApe, nullif(p.segApe, '')) as nombre from persona p where p.idPersona not in (select idPersona from juez) order by p.idPersona";

        try {
            conectar();
            PreparedStatement ps = conexion.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            combo.removeAllItems();
            combo.addItem("Seleccione aquí");
            while (rs.next()) {
                combo.addItem(rs.getInt("idPersona") + " - " + rs.getString("nombre"));
            }
            rs.close();
            ps.close();
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Error al cargar las personas: " + ex.getMessage());
        } finally {
            desconectar();
        }
    }

    //metodo para crear un juez
    public void insertarJuez(int idPersona, int aniosExperiencia, String certificacion, int idDeporte) {
        String sql = "insert into juez(idPersona, aniosExperiencia, certificacion, idDeporte) values (?, ?, ?, ?)";

        try {
            conectar();
            PreparedStatement ps = conexion.prepareStatement(sql);
            ps.setInt(1, idPersona);
            ps.setInt(2, aniosExperiencia);
            ps.setString(3, certificacion);
            ps.setInt(4, idDeporte);
            ps.executeUpdate();

            JOptionPane.showMessageDialog(null, "Juez registrado exitosamente.");
            ps.close();

        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Error al registrar el juez: " + ex.getMessage());
        } finally {
            desconectar();
        }
    }

    //llena el combo con los ids de los jueces registrados
    public void cargarIdsJueces(JComboBox<String> combo) {
        String sql = "select idJuez from juez order by idJuez";

        try {
            conectar();
            PreparedStatement ps = conexion.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            combo.removeAllItems();
            combo.addItem("Seleccione aquí");
            while (rs.next()) {
                combo.addItem(rs.getInt("idJuez") + "");
            }
            rs.close();
            ps.close();
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Error al cargar los jueces: " + ex.getMessage());
        } finally {
            desconectar();
        }
    }

    //obtiene los datos de un juez por su id: {nombre, aniosExperiencia, certificacion, idDeporte}
    public String[] obtenerJuez(int idJuez) {
        String sql = "select concat_ws(' ', p.primNom, nullif(p.segNom, ''), p.primApe, nullif(p.segApe, '')) as nombre, "
                + "j.aniosExperiencia, j.certificacion, j.idDeporte "
                + "from juez j inner join persona p on j.idPersona = p.idPersona "
                + "where j.idJuez = ?";
        String[] datos = null;

        try {
            conectar();
            PreparedStatement ps = conexion.prepareStatement(sql);
            ps.setInt(1, idJuez);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                datos = new String[]{rs.getString("nombre"), rs.getString("aniosExperiencia"),
                    rs.getString("certificacion"), rs.getString("idDeporte")};
            }
            rs.close();
            ps.close();
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Error al obtener el juez: " + ex.getMessage());
        } finally {
            desconectar();
        }
        return datos;
    }

    //actualizar un juez
    public void actualizarJuez(int idJuez, int aniosExperiencia, String certificacion, int idDeporte) {
        String sql = "update juez set aniosExperiencia = ?, certificacion = ?, idDeporte = ? where idJuez = ?";

        try {
            conectar();
            PreparedStatement ps = conexion.prepareStatement(sql);
            ps.setInt(1, aniosExperiencia);
            ps.setString(2, certificacion);
            ps.setInt(3, idDeporte);
            ps.setInt(4, idJuez);
            int filas = ps.executeUpdate();

            if (filas > 0) {
                JOptionPane.showMessageDialog(null, "Juez actualizado exitosamente.");
            } else {
                JOptionPane.showMessageDialog(null, "No se encontró el juez.");
            }
            ps.close();

        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Error al actualizar el juez: " + ex.getMessage());
        } finally {
            desconectar();
        }
    }

    //metodo para mostrar todos los jueces con los datos de su persona
    public void mostrarJueces(JTable tabla) {
        DefaultTableModel modelo = (DefaultTableModel) tabla.getModel();
        modelo.setRowCount(0);
        String sql = "select j.idJuez, concat_ws(' ', p.primNom, nullif(p.segNom, ''), p.primApe, nullif(p.segApe, '')) as nombre, "
                + "p.fechaNac, p.sexo, p.nacionalidad, pa.nombre as pais, j.aniosExperiencia, j.certificacion, d.nombre as deporte "
                + "from juez j "
                + "inner join persona p on j.idPersona = p.idPersona "
                + "inner join pais pa on p.idPais = pa.idPais "
                + "inner join deporte d on j.idDeporte = d.idDeporte "
                + "order by j.idJuez";

        try {
            conectar();
            PreparedStatement ps = conexion.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                modelo.addRow(new Object[]{rs.getInt("idJuez"), rs.getString("nombre"),
                    rs.getDate("fechaNac"), rs.getString("sexo"), rs.getString("nacionalidad"),
                    rs.getString("pais"), rs.getInt("aniosExperiencia"), rs.getString("certificacion"),
                    rs.getString("deporte")});
            }
            rs.close();
            ps.close();
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Error al mostrar los jueces: " + ex.getMessage());
        } finally {
            desconectar();
        }
    }

    //metodo para mostrar un juez por su id
    public void mostrarJuezPorId(JTable tabla, int idJuez) {
        DefaultTableModel modelo = (DefaultTableModel) tabla.getModel();
        modelo.setRowCount(0);
        String sql = "select j.idJuez, concat_ws(' ', p.primNom, nullif(p.segNom, ''), p.primApe, nullif(p.segApe, '')) as nombre, "
                + "p.fechaNac, p.sexo, p.nacionalidad, pa.nombre as pais, j.aniosExperiencia, j.certificacion, d.nombre as deporte "
                + "from juez j "
                + "inner join persona p on j.idPersona = p.idPersona "
                + "inner join pais pa on p.idPais = pa.idPais "
                + "inner join deporte d on j.idDeporte = d.idDeporte "
                + "where j.idJuez = ?";

        try {
            conectar();
            PreparedStatement ps = conexion.prepareStatement(sql);
            ps.setInt(1, idJuez);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                modelo.addRow(new Object[]{rs.getInt("idJuez"), rs.getString("nombre"),
                    rs.getDate("fechaNac"), rs.getString("sexo"), rs.getString("nacionalidad"),
                    rs.getString("pais"), rs.getInt("aniosExperiencia"), rs.getString("certificacion"),
                    rs.getString("deporte")});
            } else {
                JOptionPane.showMessageDialog(null, "No existe un juez con ese ID.");
            }
            rs.close();
            ps.close();
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Error al buscar el juez: " + ex.getMessage());
        } finally {
            desconectar();
        }
    }

    //metodo para eliminar un juez
    public void eliminarJuez(int idJuez) {
        String sql = "delete from juez where idJuez = ?";

        try {
            conectar();
            PreparedStatement ps = conexion.prepareStatement(sql);
            ps.setInt(1, idJuez);
            int filas = ps.executeUpdate();

            if (filas > 0) {
                JOptionPane.showMessageDialog(null, "Juez eliminado exitosamente.");
            } else {
                JOptionPane.showMessageDialog(null, "No se encontró el juez.");
            }
            ps.close();

        } catch (SQLException ex) {
            if (ex.getErrorCode() == 1451) {
                JOptionPane.showMessageDialog(null, "No se puede eliminar: el juez está asignado a una o más competencias.");
            } else {
                JOptionPane.showMessageDialog(null, "Error al eliminar el juez: " + ex.getMessage());
            }
        } finally {
            desconectar();
        }
    }

    //llena el combo con las personas que aún no son entrenadores
    public void cargarPersonasSinEntrenador(JComboBox<String> combo) {
        String sql = "select p.idPersona, concat_ws(' ', p.primNom, nullif(p.segNom, ''), p.primApe, nullif(p.segApe, '')) as nombre from persona p where p.idPersona not in (select idPersona from entrenador) order by p.idPersona";

        try {
            conectar();
            PreparedStatement ps = conexion.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            combo.removeAllItems();
            combo.addItem("Seleccione aquí");
            while (rs.next()) {
                combo.addItem(rs.getInt("idPersona") + " - " + rs.getString("nombre"));
            }
            rs.close();
            ps.close();
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Error al cargar las personas: " + ex.getMessage());
        } finally {
            desconectar();
        }
    }

    //metodo para crear un entrenador (idJefe = -1 significa que no tiene jefe)
    public void insertarEntrenador(int idPersona, String nvlCertificacion, int idJefe) {
        String sql = "insert into entrenador(idPersona, nvlCertificacion, esEntrenadorJefe) values (?, ?, ?)";

        try {
            conectar();
            PreparedStatement ps = conexion.prepareStatement(sql);
            ps.setInt(1, idPersona);
            ps.setString(2, nvlCertificacion);
            if (idJefe == -1) {
                ps.setNull(3, java.sql.Types.INTEGER);
            } else {
                ps.setInt(3, idJefe);
            }
            ps.executeUpdate();

            JOptionPane.showMessageDialog(null, "Entrenador registrado exitosamente.");
            ps.close();

        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Error al registrar el entrenador: " + ex.getMessage());
        } finally {
            desconectar();
        }
    }

    //llena el combo con los ids de los entrenadores registrados
    public void cargarIdsEntrenadores(JComboBox<String> combo) {
        String sql = "select idEntrenador from entrenador order by idEntrenador";

        try {
            conectar();
            PreparedStatement ps = conexion.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            combo.removeAllItems();
            combo.addItem("Seleccione aquí");
            while (rs.next()) {
                combo.addItem(rs.getInt("idEntrenador") + "");
            }
            rs.close();
            ps.close();
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Error al cargar los entrenadores: " + ex.getMessage());
        } finally {
            desconectar();
        }
    }

    //llena el combo de jefes con "id - nombre"; idExcluir evita que un entrenador sea su propio jefe
    //(en crear se manda -1 para que salgan todos)
    public void cargarJefesCombo(JComboBox<String> combo, int idExcluir) {
        String sql = "select e.idEntrenador, concat_ws(' ', p.primNom, nullif(p.segNom, ''), p.primApe, nullif(p.segApe, '')) as nombre from entrenador e inner join persona p on e.idPersona = p.idPersona where e.idEntrenador <> ? order by e.idEntrenador";

        try {
            conectar();
            PreparedStatement ps = conexion.prepareStatement(sql);
            ps.setInt(1, idExcluir);
            ResultSet rs = ps.executeQuery();

            combo.removeAllItems();
            combo.addItem("Sin jefe");
            while (rs.next()) {
                combo.addItem(rs.getInt("idEntrenador") + " - " + rs.getString("nombre"));
            }
            rs.close();
            ps.close();
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Error al cargar los jefes: " + ex.getMessage());
        } finally {
            desconectar();
        }
    }

    //obtiene los datos de un entrenador el jefe viene como null cuando no tiene
    public String[] obtenerEntrenador(int idEntrenador) {
        String sql = "select concat_ws(' ', p.primNom, nullif(p.segNom, ''), p.primApe, nullif(p.segApe, '')) as nombre, e.nvlCertificacion, e.esEntrenadorJefe from entrenador e inner join persona p on e.idPersona = p.idPersona where e.idEntrenador = ?";
        String[] datos = null;

        try {
            conectar();
            PreparedStatement ps = conexion.prepareStatement(sql);
            ps.setInt(1, idEntrenador);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                //getString regresa null si el valor en la BD es NULL (getInt regresaría 0)
                datos = new String[]{rs.getString("nombre"), rs.getString("nvlCertificacion"),
                    rs.getString("esEntrenadorJefe")};
            }
            rs.close();
            ps.close();
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Error al obtener el entrenador: " + ex.getMessage());
        } finally {
            desconectar();
        }
        return datos;
    }

    //actualizar un entrenador (idJefe = -1 significa que no tiene jefe)
    public void actualizarEntrenador(int idEntrenador, String nvlCertificacion, int idJefe) {
        if (idJefe == idEntrenador) {
            JOptionPane.showMessageDialog(null, "Un entrenador no puede ser su propio jefe.");
            return;
        }
        String sql = "update entrenador set nvlCertificacion = ?, esEntrenadorJefe = ? where idEntrenador = ?";

        try {
            conectar();
            PreparedStatement ps = conexion.prepareStatement(sql);
            ps.setString(1, nvlCertificacion);
            if (idJefe == -1) {
                ps.setNull(2, java.sql.Types.INTEGER);
            } else {
                ps.setInt(2, idJefe);
            }
            ps.setInt(3, idEntrenador);
            int filas = ps.executeUpdate();

            if (filas > 0) {
                JOptionPane.showMessageDialog(null, "Entrenador actualizado exitosamente.");
            } else {
                JOptionPane.showMessageDialog(null, "No se encontró el entrenador.");
            }
            ps.close();

        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Error al actualizar el entrenador: " + ex.getMessage());
        } finally {
            desconectar();
        }
    }

    //metodo para mostrar todos los entrenadores con su persona y su jefe
    public void mostrarEntrenadores(JTable tabla) {
        DefaultTableModel modelo = (DefaultTableModel) tabla.getModel();
        modelo.setRowCount(0);
        String sql = "select e.idEntrenador, concat_ws(' ', p.primNom, nullif(p.segNom, ''), p.primApe, nullif(p.segApe, '')) as nombre, p.fechaNac, p.sexo, p.nacionalidad, pa.nombre as pais, e.nvlCertificacion, case when e.esEntrenadorJefe is null then 'Sin jefe' else concat(e.esEntrenadorJefe, ' - ', concat_ws(' ', pj.primNom, nullif(pj.segNom, ''), pj.primApe, nullif(pj.segApe, ''))) end as jefe from entrenador e inner join persona p on e.idPersona = p.idPersona inner join pais pa on p.idPais = pa.idPais left join entrenador ej on e.esEntrenadorJefe = ej.idEntrenador left join persona pj on ej.idPersona = pj.idPersona order by e.idEntrenador";

        try {
            conectar();
            PreparedStatement ps = conexion.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                modelo.addRow(new Object[]{rs.getInt("idEntrenador"), rs.getString("nombre"),
                    rs.getDate("fechaNac"), rs.getString("sexo"), rs.getString("nacionalidad"),
                    rs.getString("pais"), rs.getString("nvlCertificacion"), rs.getString("jefe")});
            }
            rs.close();
            ps.close();
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Error al mostrar los entrenadores: " + ex.getMessage());
        } finally {
            desconectar();
        }
    }

    //metodo para mostrar un entrenador por su id
    public void mostrarEntrenadorPorId(JTable tabla, int idEntrenador) {
        DefaultTableModel modelo = (DefaultTableModel) tabla.getModel();
        modelo.setRowCount(0);
        String sql = "select e.idEntrenador, concat_ws(' ', p.primNom, nullif(p.segNom, ''), p.primApe, nullif(p.segApe, '')) as nombre, p.fechaNac, p.sexo, p.nacionalidad, pa.nombre as pais, e.nvlCertificacion, case when e.esEntrenadorJefe is null then 'Sin jefe' else concat(e.esEntrenadorJefe, ' - ', concat_ws(' ', pj.primNom, nullif(pj.segNom, ''), pj.primApe, nullif(pj.segApe, ''))) end as jefe from entrenador e inner join persona p on e.idPersona = p.idPersona inner join pais pa on p.idPais = pa.idPais left join entrenador ej on e.esEntrenadorJefe = ej.idEntrenador left join persona pj on ej.idPersona = pj.idPersona where e.idEntrenador = ?";

        try {
            conectar();
            PreparedStatement ps = conexion.prepareStatement(sql);
            ps.setInt(1, idEntrenador);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                modelo.addRow(new Object[]{rs.getInt("idEntrenador"), rs.getString("nombre"),
                    rs.getDate("fechaNac"), rs.getString("sexo"), rs.getString("nacionalidad"),
                    rs.getString("pais"), rs.getString("nvlCertificacion"), rs.getString("jefe")});
            } else {
                JOptionPane.showMessageDialog(null, "No existe un entrenador con ese ID.");
            }
            rs.close();
            ps.close();
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Error al buscar el entrenador: " + ex.getMessage());
        } finally {
            desconectar();
        }
    }

    //metodo para eliminar un entrenador
    public void eliminarEntrenador(int idEntrenador) {
        String sql = "delete from entrenador where idEntrenador = ?";

        try {
            conectar();
            PreparedStatement ps = conexion.prepareStatement(sql);
            ps.setInt(1, idEntrenador);
            int filas = ps.executeUpdate();

            if (filas > 0) {
                JOptionPane.showMessageDialog(null, "Entrenador eliminado exitosamente.");
            } else {
                JOptionPane.showMessageDialog(null, "No se encontró el entrenador.");
            }
            ps.close();

        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Error al eliminar el entrenador: " + ex.getMessage());
        } finally {
            desconectar();
        }
    }

    //ACREDITACION
    public void insertarAcreditacion(int idPersona, String nivelAcceso, String fechaEmision, String fechaVencimiento) {
        String sql = "INSERT INTO acreditacion (idPersona, nivelAcceso, fechaEmision, fechaVencimiento) VALUES (?, ?, ?, ?)";
        try {
            conectar();
            PreparedStatement ps = conexion.prepareStatement(sql);
            ps.setInt(1, idPersona);
            ps.setString(2, nivelAcceso);
            ps.setString(3, fechaEmision);
            ps.setString(4, fechaVencimiento);
            ps.executeUpdate();
            JOptionPane.showMessageDialog(null, "Acreditación registrada correctamente.");
            ps.close();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al insertar acreditación: " + e.getMessage());
        } finally {
            desconectar();
        }
    }

    public void actualizarAcreditacion(int idAcreditacion, String nivelAcceso, String fechaEmision, String fechaVencimiento) {
        String sql = "UPDATE acreditacion SET nivelAcceso=?, fechaEmision=?, fechaVencimiento=? WHERE idAcreditacion=?";
        try {
            conectar();
            PreparedStatement ps = conexion.prepareStatement(sql);
            ps.setString(1, nivelAcceso);
            ps.setString(2, fechaEmision);
            ps.setString(3, fechaVencimiento);
            ps.setInt(4, idAcreditacion);
            ps.executeUpdate();
            JOptionPane.showMessageDialog(null, "Acreditación actualizada correctamente.");
            ps.close();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al actualizar acreditación: " + e.getMessage());
        } finally {
            desconectar();
        }
    }

    public void eliminarAcreditacion(int idAcreditacion) {
        String sql = "DELETE FROM acreditacion WHERE idAcreditacion=?";
        try {
            conectar();
            PreparedStatement ps = conexion.prepareStatement(sql);
            ps.setInt(1, idAcreditacion);
            ps.executeUpdate();
            JOptionPane.showMessageDialog(null, "Acreditación eliminada correctamente.");
            ps.close();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al eliminar acreditación: " + e.getMessage());
        } finally {
            desconectar();
        }
    }

    public void mostrarAcreditaciones(JTable tabla) {
        DefaultTableModel modelo = (DefaultTableModel) tabla.getModel();
        modelo.setRowCount(0);
        String sql = "SELECT a.idAcreditacion, p.idPersona, "
                + "CONCAT_WS(' ', p.primNom, p.segNom, p.primApe, p.segApe) AS nombreCompleto, "
                + "a.nivelAcceso, a.fechaEmision, a.fechaVencimiento "
                + "FROM acreditacion a "
                + "INNER JOIN persona p ON a.idPersona = p.idPersona "
                + "ORDER BY a.idAcreditacion";
        try {
            conectar();
            Statement st = conexion.createStatement();
            ResultSet rs = st.executeQuery(sql);
            Object[] arr = new Object[6];
            while (rs.next()) {
                arr[0] = rs.getInt("idAcreditacion");
                arr[1] = rs.getInt("idPersona");
                arr[2] = rs.getString("nombreCompleto");
                arr[3] = rs.getString("nivelAcceso");
                arr[4] = rs.getDate("fechaEmision");
                arr[5] = rs.getDate("fechaVencimiento");
                modelo.addRow(arr);
            }
            rs.close();
            st.close();
            tabla.setModel(modelo);
        } catch (SQLException e) {
            System.out.println("Error al mostrar acreditaciones: " + e.getMessage());
        } finally {
            desconectar();
        }
    }

    public void mostrarAcreditacionPorId(JTable tabla, int idAcreditacion) {
        DefaultTableModel modelo = (DefaultTableModel) tabla.getModel();
        modelo.setRowCount(0);
        String sql = "SELECT a.idAcreditacion, p.idPersona, "
                + "CONCAT_WS(' ', p.primNom, p.segNom, p.primApe, p.segApe) AS nombreCompleto, "
                + "a.nivelAcceso, a.fechaEmision, a.fechaVencimiento "
                + "FROM acreditacion a "
                + "INNER JOIN persona p ON a.idPersona = p.idPersona "
                + "WHERE a.idAcreditacion = ?";
        try {
            conectar();
            PreparedStatement ps = conexion.prepareStatement(sql);
            ps.setInt(1, idAcreditacion);
            ResultSet rs = ps.executeQuery();
            Object[] arr = new Object[6];
            while (rs.next()) {
                arr[0] = rs.getInt("idAcreditacion");
                arr[1] = rs.getInt("idPersona");
                arr[2] = rs.getString("nombreCompleto");
                arr[3] = rs.getString("nivelAcceso");
                arr[4] = rs.getDate("fechaEmision");
                arr[5] = rs.getDate("fechaVencimiento");
                modelo.addRow(arr);
            }
            rs.close();
            ps.close();
            tabla.setModel(modelo);
        } catch (SQLException e) {
            System.out.println("Error al mostrar acreditación por ID: " + e.getMessage());
        } finally {
            desconectar();
        }
    }

    //carga los IDs de acreditaciones existentes 
    public void cargarIdsAcreditaciones(JComboBox<String> combo) {
        String sql = "SELECT idAcreditacion FROM acreditacion ORDER BY idAcreditacion";
        try {
            conectar();
            Statement st = conexion.createStatement();
            ResultSet rs = st.executeQuery(sql);
            while (combo.getItemCount() > 1) {
                combo.removeItemAt(1);
            }
            while (rs.next()) {
                combo.addItem(rs.getInt("idAcreditacion") + "");
            }
            rs.close();
            st.close();
        } catch (SQLException e) {
            System.out.println("Error al cargar IDs de acreditación: " + e.getMessage());
        } finally {
            desconectar();
        }
    }

    //carga solo las personas que aun no tienen acreditación
    public void cargarPersonasSinAcreditacion(JComboBox<String> combo) {
        String sql = "SELECT idPersona, primNom, primApe FROM persona "
                + "WHERE idPersona NOT IN (SELECT idPersona FROM acreditacion) "
                + "ORDER BY idPersona";
        try {
            conectar();
            Statement st = conexion.createStatement();
            ResultSet rs = st.executeQuery(sql);
            while (combo.getItemCount() > 1) {
                combo.removeItemAt(1);
            }
            while (rs.next()) {
                combo.addItem(rs.getInt("idPersona") + " - " + rs.getString("primNom") + " " + rs.getString("primApe"));
            }
            rs.close();
            st.close();
        } catch (SQLException e) {
            System.out.println("Error al cargar personas sin acreditación: " + e.getMessage());
        } finally {
            desconectar();
        }
    }

    //obtiene los datos de una acreditacion especifica para rellenar los campos al actualizar/eliminar
    public String[] obtenerAcreditacion(int idAcreditacion) {
        String sql = "SELECT a.idPersona, p.primNom, p.primApe, a.nivelAcceso, a.fechaEmision, a.fechaVencimiento "
                + "FROM acreditacion a INNER JOIN persona p ON a.idPersona = p.idPersona "
                + "WHERE a.idAcreditacion = ?";
        String[] datos = null;
        try {
            conectar();
            PreparedStatement ps = conexion.prepareStatement(sql);
            ps.setInt(1, idAcreditacion);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                String personaTexto = rs.getInt("idPersona") + " - " + rs.getString("primNom") + " " + rs.getString("primApe");
                datos = new String[]{
                    personaTexto,
                    rs.getString("nivelAcceso"),
                    rs.getString("fechaEmision"),
                    rs.getString("fechaVencimiento")
                };
            }
            rs.close();
            ps.close();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al obtener acreditación: " + e.getMessage());
        } finally {
            desconectar();
        }
        return datos;
    }

    //PRUEBA
    public void cargarDeportesCombo(JComboBox<String> combo) {
        String sql = "SELECT idDeporte, nombre FROM deporte ORDER BY idDeporte";
        try {
            conectar();
            PreparedStatement ps = conexion.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (combo.getItemCount() > 1) {
                combo.removeItemAt(1);
            }

            while (rs.next()) {
                combo.addItem(rs.getInt("idDeporte") + " - " + rs.getString("nombre"));
            }
            rs.close();
            ps.close();
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Error al cargar deportes: " + ex.getMessage());
        } finally {
            desconectar();
        }
    }

    public void cargarNumsPrueba(JComboBox<String> combo) {
        String sql = "SELECT numPrueba FROM prueba ORDER BY numPrueba";
        try {
            conectar();
            PreparedStatement ps = conexion.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (combo.getItemCount() > 1) {
                combo.removeItemAt(1);
            }

            while (rs.next()) {
                combo.addItem(rs.getInt("numPrueba") + "");
            }
            rs.close();
            ps.close();
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Error al cargar números de prueba: " + ex.getMessage());
        } finally {
            desconectar();
        }
    }

    public void insertarPrueba(int idDeporte, String nombre, String categoria, String unidad) {
        String sql = "INSERT INTO prueba (idDeporte, nombre, categoria, unidad) VALUES (?, ?, ?, ?)";
        try {
            conectar();
            PreparedStatement ps = conexion.prepareStatement(sql);
            ps.setInt(1, idDeporte);
            ps.setString(2, nombre);
            ps.setString(3, categoria);
            ps.setString(4, unidad);
            ps.executeUpdate();
            ps.close();
            JOptionPane.showMessageDialog(null, "Prueba registrada correctamente.");
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Error al insertar prueba: " + ex.getMessage());
        } finally {
            desconectar();
        }
    }

    public void mostrarPruebas(JTable tabla) {
        DefaultTableModel modelo = (DefaultTableModel) tabla.getModel();
        modelo.setRowCount(0);
        String sql = "SELECT pr.numPrueba, pr.idDeporte, d.nombre AS deporte, pr.nombre, pr.categoria, pr.unidad "
                + "FROM prueba pr INNER JOIN deporte d ON pr.idDeporte = d.idDeporte "
                + "ORDER BY pr.numPrueba";
        try {
            conectar();
            Statement st = conexion.createStatement();
            ResultSet rs = st.executeQuery(sql);
            Object[] arr = new Object[6];
            while (rs.next()) {
                arr[0] = rs.getInt("numPrueba");
                arr[1] = rs.getInt("idDeporte");
                arr[2] = rs.getString("deporte");
                arr[3] = rs.getString("nombre");
                arr[4] = rs.getString("categoria");
                arr[5] = rs.getString("unidad");
                modelo.addRow(arr);
            }
            rs.close();
            st.close();
            tabla.setModel(modelo);
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Error al mostrar pruebas: " + ex.getMessage());
        } finally {
            desconectar();
        }
    }

    public void mostrarPruebaPorId(JTable tabla, int numPrueba) {
        DefaultTableModel modelo = (DefaultTableModel) tabla.getModel();
        modelo.setRowCount(0);
        String sql = "SELECT pr.numPrueba, pr.idDeporte, d.nombre AS deporte, pr.nombre, pr.categoria, pr.unidad "
                + "FROM prueba pr INNER JOIN deporte d ON pr.idDeporte = d.idDeporte "
                + "WHERE pr.numPrueba = ?";
        try {
            conectar();
            PreparedStatement ps = conexion.prepareStatement(sql);
            ps.setInt(1, numPrueba);
            ResultSet rs = ps.executeQuery();
            Object[] arr = new Object[6];
            if (rs.next()) {
                arr[0] = rs.getInt("numPrueba");
                arr[1] = rs.getInt("idDeporte");
                arr[2] = rs.getString("deporte");
                arr[3] = rs.getString("nombre");
                arr[4] = rs.getString("categoria");
                arr[5] = rs.getString("unidad");
                modelo.addRow(arr);
            }
            rs.close();
            ps.close();
            tabla.setModel(modelo);
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Error al buscar prueba: " + ex.getMessage());
        } finally {
            desconectar();
        }
    }

    //INSTALACION
    public void cargarSedesCombo(javax.swing.JComboBox<String> combo) {
        while (combo.getItemCount() > 1) {
            combo.removeItemAt(1);
        }
        String sql = "SELECT idSede, nombSede FROM sede ORDER BY idSede";
        try {
            conectar();
            Statement st = conexion.createStatement();
            ResultSet rs = st.executeQuery(sql);
            while (rs.next()) {
                combo.addItem(rs.getInt("idSede") + " - " + rs.getString("nombSede"));
            }
            rs.close();
            st.close();
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Error al cargar sedes: " + ex.getMessage());
        } finally {
            desconectar();
        }
    }

    public void cargarNumsInstalacion(javax.swing.JComboBox<String> combo) {
        while (combo.getItemCount() > 1) {
            combo.removeItemAt(1);
        }
        String sql = "SELECT numInstalacion FROM instalacion ORDER BY numInstalacion";
        try {
            conectar();
            Statement st = conexion.createStatement();
            ResultSet rs = st.executeQuery(sql);
            while (rs.next()) {
                combo.addItem(rs.getInt("numInstalacion") + "");
            }
            rs.close();
            st.close();
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Error al cargar números de instalación: " + ex.getMessage());
        } finally {
            desconectar();
        }
    }

    public void insertarInstalacion(int idSede, String nombre, String tipo, int capacidad,
            String cd, String calle, String cp, String col, String num,
            String serv1, String serv2) {
        String sql = "INSERT INTO instalacion (idSede, nombre, tipo, capacidad, cd, calle, cp, col, num) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
        try {
            conectar();
            PreparedStatement ps = conexion.prepareStatement(sql);
            ps.setInt(1, idSede);
            ps.setString(2, nombre);
            ps.setString(3, tipo);
            ps.setInt(4, capacidad);
            ps.setString(5, cd);
            ps.setString(6, calle);
            ps.setString(7, cp);
            ps.setString(8, col);
            ps.setString(9, num);
            ps.executeUpdate();
            ps.close();

            // Obtener el numInstalacion recién generado
            int numInstGenerado = -1;
            Statement st = conexion.createStatement();
            ResultSet rs = st.executeQuery("SELECT MAX(numInstalacion) AS ultimo FROM instalacion");
            if (rs.next()) {
                numInstGenerado = rs.getInt("ultimo");
            }
            rs.close();
            st.close();

            // Insertar servicios en instalacion_servicio (evitando vacíos y duplicados)
            if (numInstGenerado != -1) {
                String sqlServ = "INSERT INTO instalacion_servicio (idSede, numInstalacion, servicio) VALUES (?, ?, ?)";
                if (!serv1.equals("")) {
                    PreparedStatement psS1 = conexion.prepareStatement(sqlServ);
                    psS1.setInt(1, idSede);
                    psS1.setInt(2, numInstGenerado);
                    psS1.setString(3, serv1);
                    psS1.executeUpdate();
                    psS1.close();
                }
                if (!serv2.equals("") && !serv2.equals(serv1)) {
                    PreparedStatement psS2 = conexion.prepareStatement(sqlServ);
                    psS2.setInt(1, idSede);
                    psS2.setInt(2, numInstGenerado);
                    psS2.setString(3, serv2);
                    psS2.executeUpdate();
                    psS2.close();
                }
            }

            JOptionPane.showMessageDialog(null, "Instalación registrada correctamente.");
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Error al registrar instalación: " + ex.getMessage());
        } finally {
            desconectar();
        }
    }

    public void mostrarInstalaciones(JTable tabla) {
        DefaultTableModel modelo = (DefaultTableModel) tabla.getModel();
        modelo.setRowCount(0);
        String sql = "SELECT i.numInstalacion, s.nombSede, i.nombre, i.tipo, i.capacidad, "
                + "CONCAT(i.calle, ' #', i.num, ', Col. ', i.col, ', C.P. ', i.cp, ', ', i.cd) AS direccionCompleta, "
                + "IFNULL(GROUP_CONCAT(sv.servicio SEPARATOR ', '), '') AS servicios "
                + "FROM instalacion i "
                + "INNER JOIN sede s ON i.idSede = s.idSede "
                + "LEFT JOIN instalacion_servicio sv ON i.idSede = sv.idSede AND i.numInstalacion = sv.numInstalacion "
                + "GROUP BY i.numInstalacion, s.nombSede, i.nombre, i.tipo, i.capacidad, i.calle, i.num, i.col, i.cp, i.cd "
                + "ORDER BY i.numInstalacion";
        try {
            conectar();
            Statement st = conexion.createStatement();
            ResultSet rs = st.executeQuery(sql);
            Object[] arr = new Object[7];
            while (rs.next()) {
                arr[0] = rs.getInt("numInstalacion");
                arr[1] = rs.getString("nombSede");
                arr[2] = rs.getString("nombre");
                arr[3] = rs.getString("tipo");
                arr[4] = rs.getInt("capacidad");
                arr[5] = rs.getString("direccionCompleta");
                arr[6] = rs.getString("servicios");
                modelo.addRow(arr);
            }
            rs.close();
            st.close();
            tabla.setModel(modelo);
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Error al mostrar instalaciones: " + ex.getMessage());
        } finally {
            desconectar();
        }
    }

    public void mostrarInstalacionPorId(JTable tabla, int numInstalacion) {
        DefaultTableModel modelo = (DefaultTableModel) tabla.getModel();
        modelo.setRowCount(0);
        String sql = "SELECT i.numInstalacion, s.nombSede, i.nombre, i.tipo, i.capacidad, "
                + "CONCAT(i.calle, ' #', i.num, ', Col. ', i.col, ', C.P. ', i.cp, ', ', i.cd) AS direccionCompleta, "
                + "IFNULL(GROUP_CONCAT(sv.servicio SEPARATOR ', '), '') AS servicios "
                + "FROM instalacion i "
                + "INNER JOIN sede s ON i.idSede = s.idSede "
                + "LEFT JOIN instalacion_servicio sv ON i.idSede = sv.idSede AND i.numInstalacion = sv.numInstalacion "
                + "WHERE i.numInstalacion = ? "
                + "GROUP BY i.numInstalacion, s.nombSede, i.nombre, i.tipo, i.capacidad, i.calle, i.num, i.col, i.cp, i.cd";
        try {
            conectar();
            PreparedStatement ps = conexion.prepareStatement(sql);
            ps.setInt(1, numInstalacion);
            ResultSet rs = ps.executeQuery();
            Object[] arr = new Object[7];
            while (rs.next()) {
                arr[0] = rs.getInt("numInstalacion");
                arr[1] = rs.getString("nombSede");
                arr[2] = rs.getString("nombre");
                arr[3] = rs.getString("tipo");
                arr[4] = rs.getInt("capacidad");
                arr[5] = rs.getString("direccionCompleta");
                arr[6] = rs.getString("servicios");
                modelo.addRow(arr);
            }
            rs.close();
            ps.close();
            tabla.setModel(modelo);
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Error al consultar instalación: " + ex.getMessage());
        } finally {
            desconectar();
        }
    }

    //COMPETENCIA
    public void cargarIdsCompetencias(javax.swing.JComboBox<String> combo) {
        while (combo.getItemCount() > 1) {
            combo.removeItemAt(1);
        }
        String sql = "SELECT idCompetencia FROM competencia ORDER BY idCompetencia";
        try {
            conectar();
            Statement st = conexion.createStatement();
            ResultSet rs = st.executeQuery(sql);
            while (rs.next()) {
                combo.addItem(rs.getInt("idCompetencia") + "");
            }
            rs.close();
            st.close();
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Error al cargar competencias: " + ex.getMessage());
        } finally {
            desconectar();
        }
    }

    public void cargarPruebasCombo(javax.swing.JComboBox<String> combo) {
        while (combo.getItemCount() > 1) {
            combo.removeItemAt(1);
        }
        String sql = "SELECT idDeporte, numPrueba, nombre, categoria FROM prueba ORDER BY numPrueba";
        try {
            conectar();
            Statement st = conexion.createStatement();
            ResultSet rs = st.executeQuery(sql);
            // ???
            while (rs.next()) {
                combo.addItem(rs.getInt("idDeporte") + " - " + rs.getInt("numPrueba") + " - "
                        + rs.getString("nombre") + " (" + rs.getString("categoria") + ")");
            }
            rs.close();
            st.close();
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Error al cargar pruebas: " + ex.getMessage());
        } finally {
            desconectar();
        }
    }

    public void cargarInstalacionesCombo(javax.swing.JComboBox<String> combo) {
        while (combo.getItemCount() > 1) {
            combo.removeItemAt(1);
        }
        String sql = "SELECT idSede, numInstalacion, nombre FROM instalacion ORDER BY numInstalacion";
        try {
            conectar();
            Statement st = conexion.createStatement();
            ResultSet rs = st.executeQuery(sql);
            // ???
            while (rs.next()) {
                combo.addItem(rs.getInt("idSede") + " - " + rs.getInt("numInstalacion") + " - " + rs.getString("nombre"));
            }
            rs.close();
            st.close();
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Error al cargar instalaciones: " + ex.getMessage());
        } finally {
            desconectar();
        }
    }

    public void cargarJuecesCombo(javax.swing.JComboBox<String> combo) {
        while (combo.getItemCount() > 1) {
            combo.removeItemAt(1);
        }
        String sql = "SELECT j.idJuez, p.primNom, p.primApe "
                + "FROM juez j INNER JOIN persona p ON j.idPersona = p.idPersona "
                + "ORDER BY j.idJuez";
        try {
            conectar();
            Statement st = conexion.createStatement();
            ResultSet rs = st.executeQuery(sql);
            //???
            while (rs.next()) {
                combo.addItem(rs.getInt("idJuez") + " - " + rs.getString("primNom") + " " + rs.getString("primApe"));
            }
            rs.close();
            st.close();
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Error al cargar jueces: " + ex.getMessage());
        } finally {
            desconectar();
        }
    }

    public void insertarCompetencia(int idDeporte, int numPrueba, int idSede, int numInstalacion,
            int idJuez, String fase, String fecha) {
        String sql = "INSERT INTO competencia (idDeporte, numPrueba, idSede, numInstalacion, idJuez, fase, fecha) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?)";
        try {
            conectar();
            PreparedStatement ps = conexion.prepareStatement(sql);
            ps.setInt(1, idDeporte);
            ps.setInt(2, numPrueba);
            ps.setInt(3, idSede);
            ps.setInt(4, numInstalacion);
            ps.setInt(5, idJuez);
            ps.setString(6, fase);
            ps.setString(7, fecha);
            ps.executeUpdate();
            ps.close();
            JOptionPane.showMessageDialog(null, "Competencia registrada correctamente.");
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Error al registrar competencia: " + ex.getMessage());
        } finally {
            desconectar();
        }
    }

    public void actualizarCompetencia(int idCompetencia, int idDeporte, int numPrueba, int idSede,
            int numInstalacion, int idJuez, String fase, String fecha) {
        String sql = "UPDATE competencia SET idDeporte=?, numPrueba=?, idSede=?, numInstalacion=?, "
                + "idJuez=?, fase=?, fecha=? WHERE idCompetencia=?";
        try {
            conectar();
            PreparedStatement ps = conexion.prepareStatement(sql);
            ps.setInt(1, idDeporte);
            ps.setInt(2, numPrueba);
            ps.setInt(3, idSede);
            ps.setInt(4, numInstalacion);
            ps.setInt(5, idJuez);
            ps.setString(6, fase);
            ps.setString(7, fecha);
            ps.setInt(8, idCompetencia);
            ps.executeUpdate();
            ps.close();
            JOptionPane.showMessageDialog(null, "Competencia actualizada correctamente.");
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Error al actualizar competencia: " + ex.getMessage());
        } finally {
            desconectar();
        }
    }

    public void eliminarCompetencia(int idCompetencia) {
        String sql = "DELETE FROM competencia WHERE idCompetencia=?";
        try {
            conectar();
            PreparedStatement ps = conexion.prepareStatement(sql);
            ps.setInt(1, idCompetencia);
            ps.executeUpdate();
            ps.close();
            JOptionPane.showMessageDialog(null, "Competencia eliminada correctamente.");
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Error al eliminar competencia: " + ex.getMessage());
        } finally {
            desconectar();
        }
    }

    public void mostrarCompetencias(JTable tabla) {
        DefaultTableModel modelo = (DefaultTableModel) tabla.getModel();
        modelo.setRowCount(0);
        String sql = "SELECT c.idCompetencia, d.nombre AS deporte, "
                + "CONCAT(pr.nombre, ' (', pr.categoria, ')') AS prueba, "
                + "s.nombSede, i.nombre AS instalacion, "
                + "CONCAT(p.primNom, ' ', p.primApe) AS juez, "
                + "c.fase, c.fecha "
                + "FROM competencia c "
                + "INNER JOIN prueba pr ON c.idDeporte = pr.idDeporte AND c.numPrueba = pr.numPrueba "
                + "INNER JOIN deporte d ON pr.idDeporte = d.idDeporte "
                + "INNER JOIN instalacion i ON c.idSede = i.idSede AND c.numInstalacion = i.numInstalacion "
                + "INNER JOIN sede s ON i.idSede = s.idSede "
                + "INNER JOIN juez j ON c.idJuez = j.idJuez "
                + "INNER JOIN persona p ON j.idPersona = p.idPersona "
                + "ORDER BY c.idCompetencia";
        try {
            conectar();
            Statement st = conexion.createStatement();
            ResultSet rs = st.executeQuery(sql);
            Object[] arr = new Object[8];
            while (rs.next()) {
                arr[0] = rs.getInt("idCompetencia");
                arr[1] = rs.getString("deporte");
                arr[2] = rs.getString("prueba");
                arr[3] = rs.getString("nombSede");
                arr[4] = rs.getString("instalacion");
                arr[5] = rs.getString("juez");
                arr[6] = rs.getString("fase");
                arr[7] = rs.getDate("fecha");
                modelo.addRow(arr);
            }
            rs.close();
            st.close();
            tabla.setModel(modelo);
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Error al mostrar competencias: " + ex.getMessage());
        } finally {
            desconectar();
        }
    }

    public void mostrarCompetenciaPorId(JTable tabla, int idCompetencia) {
        DefaultTableModel modelo = (DefaultTableModel) tabla.getModel();
        modelo.setRowCount(0);
        String sql = "SELECT c.idCompetencia, d.nombre AS deporte, "
                + "CONCAT(pr.nombre, ' (', pr.categoria, ')') AS prueba, "
                + "s.nombSede, i.nombre AS instalacion, "
                + "CONCAT(p.primNom, ' ', p.primApe) AS juez, "
                + "c.fase, c.fecha "
                + "FROM competencia c "
                + "INNER JOIN prueba pr ON c.idDeporte = pr.idDeporte AND c.numPrueba = pr.numPrueba "
                + "INNER JOIN deporte d ON pr.idDeporte = d.idDeporte "
                + "INNER JOIN instalacion i ON c.idSede = i.idSede AND c.numInstalacion = i.numInstalacion "
                + "INNER JOIN sede s ON i.idSede = s.idSede "
                + "INNER JOIN juez j ON c.idJuez = j.idJuez "
                + "INNER JOIN persona p ON j.idPersona = p.idPersona "
                + "WHERE c.idCompetencia = ?";
        try {
            conectar();
            PreparedStatement ps = conexion.prepareStatement(sql);
            ps.setInt(1, idCompetencia);
            ResultSet rs = ps.executeQuery();
            Object[] arr = new Object[8];
            while (rs.next()) {
                arr[0] = rs.getInt("idCompetencia");
                arr[1] = rs.getString("deporte");
                arr[2] = rs.getString("prueba");
                arr[3] = rs.getString("nombSede");
                arr[4] = rs.getString("instalacion");
                arr[5] = rs.getString("juez");
                arr[6] = rs.getString("fase");
                arr[7] = rs.getDate("fecha");
                modelo.addRow(arr);
            }
            rs.close();
            ps.close();
            tabla.setModel(modelo);
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Error al consultar competencia: " + ex.getMessage());
        } finally {
            desconectar();
        }
    }

    public String[] obtenerCompetencia(int idCompetencia) {
        String sql = "SELECT c.idDeporte, c.numPrueba, pr.nombre AS nomPrueba, pr.categoria, "
                + "c.idSede, c.numInstalacion, i.nombre AS nomInst, "
                + "c.idJuez, p.primNom, p.primApe, c.fase, c.fecha "
                + "FROM competencia c "
                + "INNER JOIN prueba pr ON c.idDeporte = pr.idDeporte AND c.numPrueba = pr.numPrueba "
                + "INNER JOIN instalacion i ON c.idSede = i.idSede AND c.numInstalacion = i.numInstalacion "
                + "INNER JOIN juez j ON c.idJuez = j.idJuez "
                + "INNER JOIN persona p ON j.idPersona = p.idPersona "
                + "WHERE c.idCompetencia = ?";
        String[] datos = null;
        try {
            conectar();
            PreparedStatement ps = conexion.prepareStatement(sql);
            ps.setInt(1, idCompetencia);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                String pruebaTexto = rs.getInt("idDeporte") + " - " + rs.getInt("numPrueba") + " - "
                        + rs.getString("nomPrueba") + " (" + rs.getString("categoria") + ")";
                String instTexto = rs.getInt("idSede") + " - " + rs.getInt("numInstalacion") + " - " + rs.getString("nomInst");
                String juezTexto = rs.getInt("idJuez") + " - " + rs.getString("primNom") + " " + rs.getString("primApe");
                datos = new String[]{
                    pruebaTexto,
                    instTexto,
                    juezTexto,
                    rs.getString("fase"),
                    rs.getString("fecha")
                };
            }
            rs.close();
            ps.close();
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Error al obtener competencia: " + ex.getMessage());
        } finally {
            desconectar();
        }
        return datos;
    }

    //ATLETA_COMPETENCIA
    public void cargarCompetenciasCombo(javax.swing.JComboBox<String> combo) {
        while (combo.getItemCount() > 1) {
            combo.removeItemAt(1);
        }
        String sql = "SELECT c.idCompetencia, pr.nombre, pr.categoria, c.fase "
                + "FROM competencia c "
                + "INNER JOIN prueba pr ON c.idDeporte = pr.idDeporte AND c.numPrueba = pr.numPrueba "
                + "ORDER BY c.idCompetencia";
        try {
            conectar();
            Statement st = conexion.createStatement();
            ResultSet rs = st.executeQuery(sql);
            while (rs.next()) {
                combo.addItem(rs.getInt("idCompetencia") + " - " + rs.getString("nombre")
                        + " (" + rs.getString("categoria") + " - " + rs.getString("fase") + ")");
            }
            rs.close();
            st.close();
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Error al cargar competencias: " + ex.getMessage());
        } finally {
            desconectar();
        }
    }

    public void cargarAtletasCombo(javax.swing.JComboBox<String> combo) {
        while (combo.getItemCount() > 1) {
            combo.removeItemAt(1);
        }
        String sql = "SELECT a.idAtleta, p.primNom, p.primApe "
                + "FROM atleta a INNER JOIN persona p ON a.idPersona = p.idPersona "
                + "ORDER BY a.idAtleta";
        try {
            conectar();
            Statement st = conexion.createStatement();
            ResultSet rs = st.executeQuery(sql);
            while (rs.next()) {
                combo.addItem(rs.getInt("idAtleta") + " - " + rs.getString("primNom") + " " + rs.getString("primApe"));
            }
            rs.close();
            st.close();
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Error al cargar atletas: " + ex.getMessage());
        } finally {
            desconectar();
        }
    }

    public void insertarAtletaCompetencia(int idAtleta, int idCompetencia, String marca, String lugar, String medalla) {
        String sql = "INSERT INTO atleta_competencia (idAtleta, idCompetencia, marca, lugar, medalla) "
                + "VALUES (?, ?, ?, ?, ?)";
        try {
            conectar();
            PreparedStatement ps = conexion.prepareStatement(sql);
            ps.setInt(1, idAtleta);
            ps.setInt(2, idCompetencia);

            if (marca.equals("")) {
                ps.setNull(3, java.sql.Types.DECIMAL);
            } else {
                ps.setDouble(3, Double.parseDouble(marca));
            }

            if (lugar.equals("")) {
                ps.setNull(4, java.sql.Types.INTEGER);
            } else {
                ps.setInt(4, Integer.parseInt(lugar));
            }

            if (medalla.equals("") || medalla.equals("Seleccione aquí")) {
                ps.setNull(5, java.sql.Types.VARCHAR);
            } else {
                ps.setString(5, medalla);
            }

            ps.executeUpdate();
            ps.close();
            JOptionPane.showMessageDialog(null, "Participación registrada correctamente.");
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Error al registrar participación (verifica que el atleta no esté ya inscrito en esta competencia): " + ex.getMessage());
        } finally {
            desconectar();
        }
    }

    public void mostrarAtletaCompetencias(JTable tabla) {
        DefaultTableModel modelo = (DefaultTableModel) tabla.getModel();
        modelo.setRowCount(0);
        String sql = "SELECT ac.idCompetencia, CONCAT(pr.nombre, ' (', c.fase, ')') AS prueba, "
                + "ac.idAtleta, CONCAT(p.primNom, ' ', p.primApe) AS atleta, "
                + "ac.marca, ac.lugar, ac.medalla "
                + "FROM atleta_competencia ac "
                + "INNER JOIN competencia c ON ac.idCompetencia = c.idCompetencia "
                + "INNER JOIN prueba pr ON c.idDeporte = pr.idDeporte AND c.numPrueba = pr.numPrueba "
                + "INNER JOIN atleta a ON ac.idAtleta = a.idAtleta "
                + "INNER JOIN persona p ON a.idPersona = p.idPersona "
                + "ORDER BY ac.idCompetencia, ac.lugar";
        try {
            conectar();
            Statement st = conexion.createStatement();
            ResultSet rs = st.executeQuery(sql);
            Object[] arr = new Object[7];
            while (rs.next()) {
                arr[0] = rs.getInt("idCompetencia");
                arr[1] = rs.getString("prueba");
                arr[2] = rs.getInt("idAtleta");
                arr[3] = rs.getString("atleta");
                arr[4] = rs.getObject("marca");
                arr[5] = rs.getObject("lugar");
                arr[6] = rs.getString("medalla");
                modelo.addRow(arr);
            }
            rs.close();
            st.close();
            tabla.setModel(modelo);
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Error al mostrar participaciones: " + ex.getMessage());
        } finally {
            desconectar();
        }
    }

    public void mostrarParticipantesPorCompetencia(JTable tabla, int idCompetencia) {
        DefaultTableModel modelo = (DefaultTableModel) tabla.getModel();
        modelo.setRowCount(0);
        String sql = "SELECT ac.idCompetencia, CONCAT(pr.nombre, ' (', c.fase, ')') AS prueba, "
                + "ac.idAtleta, CONCAT(p.primNom, ' ', p.primApe) AS atleta, "
                + "ac.marca, ac.lugar, ac.medalla "
                + "FROM atleta_competencia ac "
                + "INNER JOIN competencia c ON ac.idCompetencia = c.idCompetencia "
                + "INNER JOIN prueba pr ON c.idDeporte = pr.idDeporte AND c.numPrueba = pr.numPrueba "
                + "INNER JOIN atleta a ON ac.idAtleta = a.idAtleta "
                + "INNER JOIN persona p ON a.idPersona = p.idPersona "
                + "WHERE ac.idCompetencia = ? "
                + "ORDER BY ac.lugar";
        try {
            conectar();
            PreparedStatement ps = conexion.prepareStatement(sql);
            ps.setInt(1, idCompetencia);
            ResultSet rs = ps.executeQuery();
            Object[] arr = new Object[7];
            while (rs.next()) {
                arr[0] = rs.getInt("idCompetencia");
                arr[1] = rs.getString("prueba");
                arr[2] = rs.getInt("idAtleta");
                arr[3] = rs.getString("atleta");
                arr[4] = rs.getObject("marca");
                arr[5] = rs.getObject("lugar");
                arr[6] = rs.getString("medalla");
                modelo.addRow(arr);
            }
            rs.close();
            ps.close();
            tabla.setModel(modelo);
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Error al consultar competencia: " + ex.getMessage());
        } finally {
            desconectar();
        }
    }

}
