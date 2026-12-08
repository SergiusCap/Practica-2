package es.izquierdofp.tourneymanager.datos;

import es.izquierdofp.tourneymanager.datos.DatabaseManager;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import es.izquierdofp.tourneymanager.modelo.Equipo;

/**
 * DAO de la tabla equipo.
 *
 * @author 2DAM
 */
public class EquipoDAO {


    public List<Equipo> listar() {
        List<Equipo> lista = new ArrayList<>();
        String sql = "SELECT * FROM equipo ORDER BY nombre";
       
        try (Connection c = DatabaseManager.getConnection();
             Statement s = c.createStatement();
             ResultSet r = s.executeQuery(sql)) {
            while (r.next()) lista.add(mapear(r));
        } catch (SQLException e) { e.printStackTrace(); }
        return lista;
    }

    
    public Equipo obtener(int id) {
        String sql = "SELECT * FROM equipo WHERE id = ?";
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
    String sql = "SELECT COUNT(*) FROM equipo";
    try (Connection c = DatabaseManager.getConnection();
         Statement s = c.createStatement();
         ResultSet r = s.executeQuery(sql)) {
        if (r.next()) return r.getInt(1);
    } catch (SQLException e) { e.printStackTrace(); }
    return 0;
}

    public List<Equipo> buscar(String texto) {
        List<Equipo> lista = new ArrayList<>();
        String sql = "SELECT * FROM equipo WHERE nombre LIKE ? OR ciudad LIKE ? ORDER BY nombre";
        try (Connection c = DatabaseManager.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            String patron = "%" + texto + "%"; // % = cualquier texto delante o detrás
            ps.setString(1, patron);
            ps.setString(2, patron);
            try (ResultSet r = ps.executeQuery()) {
                while (r.next()) lista.add(mapear(r));
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return lista;
    }

    
    public int insertar(Equipo e) {
        String sql = "INSERT INTO equipo(nombre, ciudad, fundacion, logo) VALUES(?,?,?,?)";
       
        try (Connection c = DatabaseManager.getConnection();
             PreparedStatement ps = c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, e.getNombre());
            ps.setString(2, e.getCiudad());
            ps.setInt(3, e.getFundacion());
            ps.setString(4, e.getLogo());
            ps.executeUpdate();
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    e.setId(rs.getInt(1)); 
                    return e.getId();
                }
            }
        } catch (SQLException ex) { ex.printStackTrace(); }
        return -1;
    }

    
    public boolean actualizar(Equipo e) {
        String sql = "UPDATE equipo SET nombre=?, ciudad=?, fundacion=?, logo=? WHERE id=?";
        try (Connection c = DatabaseManager.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, e.getNombre());
            ps.setString(2, e.getCiudad());
            ps.setInt(3, e.getFundacion());
            ps.setString(4, e.getLogo());
            ps.setInt(5, e.getId());
            return ps.executeUpdate() > 0;
        } catch (SQLException ex) { ex.printStackTrace(); }
        return false;
    }

   
    public boolean eliminar(int id) {
        String sql = "DELETE FROM equipo WHERE id = ?";
        try (Connection c = DatabaseManager.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException ex) { ex.printStackTrace(); }
        return false;
    }

    
    private Equipo mapear(ResultSet r) throws SQLException {
        Equipo e = new Equipo();
        e.setId(r.getInt("id"));
        e.setNombre(r.getString("nombre"));
        e.setCiudad(r.getString("ciudad"));
        e.setFundacion(r.getInt("fundacion"));
        e.setLogo(r.getString("logo"));
        return e;
    }
}