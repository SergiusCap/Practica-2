/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package datos;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import modelo.Equipo;


/**
 *
 * @author 2DAM
 */
public class EquipoDAO {
    public List<Equipo> listaPorId(int id) {
        List<Equipo> lista = new ArrayList<>();
        // PreparedStatement: el ? se sustituye de forma segura por el valor  
        String sql = "SELECT * FROM equipo WHERE id = ? ";
        try (Connection c = DatabaseManager.getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, id); // posición 1 = primer ? 
            try (ResultSet r = ps.executeQuery()) {
                while (r.next()) {
                    lista.add(mapear(r));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lista;
    }
     public List<Equipo> listaPorNombre(String nombre) {
        List<Equipo> lista = new ArrayList<>();
        // PreparedStatement: el ? se sustituye de forma segura por el valor  
        String sql = "SELECT * FROM equipo WHERE nombre = ? ";
        try (Connection c = DatabaseManager.getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, nombre); // posición 1 = primer ? 
            try (ResultSet r = ps.executeQuery()) {
                while (r.next()) {
                    lista.add(mapear(r));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lista;
    }
     public List<Equipo> listaPorCiudad(String ciudad) {
        List<Equipo> lista = new ArrayList<>();
        // PreparedStatement: el ? se sustituye de forma segura por el valor  
        String sql = "SELECT * FROM equipo WHERE ciudad = ? ";
        try (Connection c = DatabaseManager.getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, ciudad); // posición 1 = primer ? 
            try (ResultSet r = ps.executeQuery()) {
                while (r.next()) {
                    lista.add(mapear(r));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lista;
    }
    public List<Equipo> obtenerTodos() {
        List<Equipo> lista = new ArrayList<>();
        String sql = "SELECT * FROM equipo";
        // try-with-resources cierra Connection, Statement y ResultSet automáticamente  
        try (Connection c = DatabaseManager.getConnection(); Statement s = c.createStatement(); ResultSet r = s.executeQuery(sql)) {
            while (r.next()) {
                lista.add(mapear(r));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lista;
    }

    public void insertar(Equipo i) {
        String sql = "INSERT INTO equipo(nombre,ciudad,fundacion,logo)  VALUES(?,?,?,?)";
        // RETURN_GENERATED_KEYS: recuperar el id asignado por AUTOINCREMENT  
        try (Connection c = DatabaseManager.getConnection(); PreparedStatement ps = c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, i.getNombre());
            ps.setString(2, i.getCiudad());
            ps.setInt(3, i.getFundacion());
            ps.setString(4, i.getLogo());
            
            ps.executeUpdate();
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    i.setId(rs.getInt(1)); // guardamos el id en el objeto  
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void actualizar(Equipo i) {
        String sql = "UPDATE equipo SET nombre=?, ciudad=?,fundacion=?,logo=? WHERE id=?";
        try (Connection c = DatabaseManager.getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, i.getNombre());
            ps.setString(2, i.getCiudad());
            ps.setInt(3, i.getFundacion());
            ps.setString(4, i.getLogo());
            ps.setInt(5, i.getId());
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void eliminar(int id) {
        String sql = "DELETE FROM equipo WHERE id = ?";
        try (Connection c = DatabaseManager.getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    /*id (int), nombre (String), ciudad (String), fundacion (int), logo(String) */
    private Equipo mapear(ResultSet r) throws SQLException {
        Equipo i = new Equipo();
        i.setId(r.getInt("id"));
        i.setNombre(r.getString("nombre"));
        i.setCiudad(r.getString("ciudad"));
        i.setFundacion(r.getInt("fundacion"));
        i.setLogo(r.getString("logo"));
        return i;
    }
}
