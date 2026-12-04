package datos;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import modelo.Rol;

/**
 * DAO de la tabla rol (catálogo). Orden de listar(): id.
 *
 * @author 2DAM
 */
public class RolDAO {

   
    public List<Rol> listar() {
        List<Rol> lista = new ArrayList<>();
        String sql = "SELECT * FROM rol ORDER BY id";
        // try-with-resources cierra Connection, Statement y ResultSet automáticamente
        try (Connection c = DatabaseManager.getConnection();
             Statement s = c.createStatement();
             ResultSet r = s.executeQuery(sql)) {
            while (r.next()) lista.add(mapear(r));
        } catch (SQLException e) { e.printStackTrace(); }
        return lista;
    }

   
    public Rol obtenerPorId(int id) {
        String sql = "SELECT * FROM rol WHERE id = ?";
        try (Connection c = DatabaseManager.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, id); // posición 1 = primer ?
            try (ResultSet r = ps.executeQuery()) {
                if (r.next()) return mapear(r);
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return null; // no existe
    }

    
    public int insertar(Rol j) {
        String sql = "INSERT INTO rol(nombre) VALUES(?)";
        // RETURN_GENERATED_KEYS: recuperar el id asignado por AUTOINCREMENT
        try (Connection c = DatabaseManager.getConnection();
             PreparedStatement ps = c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, j.getNombre());
            ps.executeUpdate();
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    j.setId(rs.getInt(1)); // guardamos el id en el objeto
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