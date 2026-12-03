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

import modelo.Rol;


/**
 *
 * @author 2DAM
 */
public class RolDAO {
    public List<Rol> listaPorId(int id) {
        List<Rol> lista = new ArrayList<>();
        // PreparedStatement: el ? se sustituye de forma segura por el valor  
        String sql = "SELECT * FROM Rol WHERE id = ? ";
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
   
    public List<Rol> obtenerTodos() {
        List<Rol> lista = new ArrayList<>();
        String sql = "SELECT * FROM Rol";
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

    public void insertar(Rol i) {
        String sql = "INSERT INTO Rol(nombre)  VALUES(?)";
        // RETURN_GENERATED_KEYS: recuperar el id asignado por AUTOINCREMENT  
        try (Connection c = DatabaseManager.getConnection(); PreparedStatement ps = c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, i.getNombre());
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

    public void actualizar(Rol i) {
        String sql = "UPDATE Rol SET nombre=? WHERE id=?";
        try (Connection c = DatabaseManager.getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, i.getNombre());
            ps.setInt(2, i.getId());
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void eliminar(int id) {
        String sql = "DELETE FROM Rol WHERE id = ?";
        try (Connection c = DatabaseManager.getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    private Rol mapear(ResultSet r) throws SQLException {
        Rol i = new Rol();
        i.setId(r.getInt("id"));
        i.setNombre(r.getString("nombre"));
        return i;
    }
}
