package es.izquierdofp.tourneymanager.datos;

import es.izquierdofp.tourneymanager.datos.DatabaseManager;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import es.izquierdofp.tourneymanager.modelo.Torneo;

/**
 * DAO de la tabla torneo
 *
 * @author 2DAM
 */
public class TorneoDAO {

    
    public List<Torneo> listar() {
        List<Torneo> lista = new ArrayList<>();
        String sql = "SELECT * FROM torneo ORDER BY fecha";
        
        try (Connection c = DatabaseManager.getConnection();
             Statement s = c.createStatement();
             ResultSet r = s.executeQuery(sql)) {
            while (r.next()) lista.add(mapear(r));
        } catch (SQLException e) { e.printStackTrace(); }
        return lista;
    }
public int contar() {
    String sql = "SELECT COUNT(*) FROM torneo";
    try (Connection c = DatabaseManager.getConnection();
         Statement s = c.createStatement();
         ResultSet r = s.executeQuery(sql)) {
        if (r.next()) return r.getInt(1);
    } catch (SQLException e) { e.printStackTrace(); }
    return 0;
}
    
    public Torneo obtener(int id) {
        String sql = "SELECT * FROM torneo WHERE id = ?";
        try (Connection c = DatabaseManager.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet r = ps.executeQuery()) {
                if (r.next()) return mapear(r);
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return null; 
    }

    
    public List<Torneo> buscar(String texto) {
        List<Torneo> lista = new ArrayList<>();
        String sql = "SELECT * FROM torneo WHERE nombre LIKE ? ORDER BY fecha";
        try (Connection c = DatabaseManager.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, "%" + texto + "%");
            try (ResultSet r = ps.executeQuery()) {
                while (r.next()) lista.add(mapear(r));
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return lista;
    }

   
    public int insertar(Torneo t) {
        String sql = "INSERT INTO torneo(nombre, juego_id, fecha, premio, online) VALUES(?,?,?,?,?)";
       
        try (Connection c = DatabaseManager.getConnection();
             PreparedStatement ps = c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, t.getNombre());
            ps.setInt(2, t.getJuegoId());
            ps.setString(3, t.getFecha());
            ps.setDouble(4, t.getPremio());
            ps.setBoolean(5, t.isOnline()); 
            ps.executeUpdate();
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    t.setId(rs.getInt(1)); 
                    return t.getId();
                }
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return -1;
    }

    
    public boolean actualizar(Torneo t) {
        String sql = "UPDATE torneo SET nombre=?, juego_id=?, fecha=?, premio=?, online=? WHERE id=?";
        try (Connection c = DatabaseManager.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, t.getNombre());
            ps.setInt(2, t.getJuegoId());
            ps.setString(3, t.getFecha());
            ps.setDouble(4, t.getPremio());
            ps.setBoolean(5, t.isOnline());
            ps.setInt(6, t.getId());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) { e.printStackTrace(); }
        return false;
    }

    
    
    public boolean eliminar(int id) {
        String sql = "DELETE FROM torneo WHERE id = ?";
        try (Connection c = DatabaseManager.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) { e.printStackTrace(); }
        return false;
    }

   
    private Torneo mapear(ResultSet r) throws SQLException {
        Torneo t = new Torneo();
        t.setId(r.getInt("id"));
        t.setNombre(r.getString("nombre"));
        t.setJuegoId(r.getInt("juego_id"));
        t.setFecha(r.getString("fecha"));
        t.setPremio(r.getDouble("premio"));
        t.setOnline(r.getBoolean("online"));
        return t;
        
    }
}