package es.izquierdofp.tourneymanager.datos;

import es.izquierdofp.tourneymanager.datos.DatabaseManager;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import es.izquierdofp.tourneymanager.modelo.Rol;

/**
 * DAO de la tabla rol (catálogo)
 *
 * @author 2DAM
 */
public class RolDAO {

   
    public List<Rol> listar() {
        List<Rol> lista = new ArrayList<>();
        String sql = "SELECT * FROM rol ORDER BY id";
        
        try (Connection c = DatabaseManager.getConnection();
             Statement s = c.createStatement();
             ResultSet r = s.executeQuery(sql)) {
            while (r.next()) lista.add(mapear(r));
        } catch (SQLException e) { e.printStackTrace(); }
        return lista;
    }

   
    public Rol obtener(int id) {
        String sql = "SELECT * FROM rol WHERE id = ?";
        try (Connection c = DatabaseManager.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, id); 
            try (ResultSet r = ps.executeQuery()) {
                if (r.next()) return mapear(r);
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return null; 
    }
public int contar() {
    String sql = "SELECT COUNT(*) FROM rol";
    try (Connection c = DatabaseManager.getConnection();
         Statement s = c.createStatement();
         ResultSet r = s.executeQuery(sql)) {
        if (r.next()) return r.getInt(1);
    } catch (SQLException e) { e.printStackTrace(); }
    return 0;
}
    
    public int insertar(Rol j) {
        String sql = "INSERT INTO rol(nombre) VALUES(?)";
        
        try (Connection c = DatabaseManager.getConnection();
             PreparedStatement ps = c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, j.getNombre());
            ps.executeUpdate();
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    j.setId(rs.getInt(1)); 
                    return j.getId();
                }
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return -1;
    }

    
    public boolean actualizar(Rol j) {
        String sql = "UPDATE rol SET nombre=? WHERE id=?";
        try (Connection c = DatabaseManager.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, j.getNombre());
            ps.setInt(2, j.getId());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) { e.printStackTrace(); }
        return false;
    }

   
    public boolean eliminar(int id) {
        String sql = "DELETE FROM rol WHERE id = ?";
        try (Connection c = DatabaseManager.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) { e.printStackTrace(); }
        return false;
    }

    
    private Rol mapear(ResultSet r) throws SQLException {
        Rol j = new Rol();
        j.setId(r.getInt("id"));
        j.setNombre(r.getString("nombre"));
        return j;
    }
}