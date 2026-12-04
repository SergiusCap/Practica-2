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

import modelo.Torneo;

/**
 *
 * @author 2DAM
 */
public class TorneoDAO {

    public List<Torneo> obtenerTodos() {
        List<Torneo> lista = new ArrayList<>();
        String sql = "SELECT * FROM Torneo";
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

    public List<Torneo> listaPorNombre(String nombre) {
        List<Torneo> lista = new ArrayList<>();
        // PreparedStatement: el ? se sustituye de forma segura por el valor  
        String sql = "SELECT * FROM torneo WHERE nombre = ? ";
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

    public List<Torneo> listaPorFecha(String fecha) {
        List<Torneo> lista = new ArrayList<>();
        // PreparedStatement: el ? se sustituye de forma segura por el valor  
        String sql = "SELECT * FROM torneo WHERE fecha = ? ";
        try (Connection c = DatabaseManager.getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, fecha); // posición 1 = primer ? 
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

    public void insertar(Torneo i) {
        String sql = "INSERT INTO torneo(nombre,juego_id,fecha,premio,online)  VALUES(?,?,?,?,?)";
        // RETURN_GENERATED_KEYS: recuperar el id asignado por AUTOINCREMENT  
        try (Connection c = DatabaseManager.getConnection(); PreparedStatement ps = c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, i.getNombre());
            ps.setInt(2, i.getJuegoId());
            ps.setString(3, i.getFecha());
            ps.setDouble(4, i.getPremio());
            ps.setBoolean(5, i.isOnline());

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

    public void actualizar(Torneo i) {
        String sql = "UPDATE torneo SET nombre=?, juego_id=?,fecha=?,premio=?,online=? WHERE id=?";
        try (Connection c = DatabaseManager.getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, i.getNombre());
            ps.setInt(2, i.getJuegoId());
            ps.setString(3, i.getFecha());
            ps.setDouble(4, i.getPremio());
            ps.setBoolean(5, i.isOnline());
            ps.setInt(6, i.getId());
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void eliminar(int id) {
        String sql = "DELETE FROM torneo WHERE id = ?";
        try (Connection c = DatabaseManager.getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    /*id (int), nombre (String), ciudad (String), fundacion (int), logo(String) */
    private Torneo mapear(ResultSet r) throws SQLException {
        Torneo i = new Torneo();
        i.setId(r.getInt("id"));
        i.setNombre(r.getString("nombre"));
        i.setJuegoId(r.getInt("juego_id"));
        i.setFecha(r.getString("fecha"));
        i.setPremio(r.getDouble("premio"));
        i.setOnline(r.getBoolean("online"));
        return i;
    }
}
