package es.izquierdofp.tourneymanager.datos;

import es.izquierdofp.tourneymanager.datos.DatabaseManager;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import es.izquierdofp.tourneymanager.modelo.Inscripcion;

/**
 * DAO de la tabla inscripcion 
 *
 * @author 2DAM
 */
public class InscripcionDAO {

    private static final int MAX_EQUIPOS = 16;

    
    public List<Inscripcion> listar() {
        List<Inscripcion> lista = new ArrayList<>();
       
        String sql = "SELECT * FROM inscripcion ORDER BY torneo_id, posicion IS NULL, posicion";
        try (Connection c = DatabaseManager.getConnection();
             Statement s = c.createStatement();
             ResultSet r = s.executeQuery(sql)) {
            while (r.next()) lista.add(mapear(r));
        } catch (SQLException e) { e.printStackTrace(); }
        return lista;
    }
public int contar() {
    String sql = "SELECT COUNT(*) FROM inscripcion";
    try (Connection c = DatabaseManager.getConnection();
         Statement s = c.createStatement();
         ResultSet r = s.executeQuery(sql)) {
        if (r.next()) return r.getInt(1);
    } catch (SQLException e) { e.printStackTrace(); }
    return 0;
}
    
    public Inscripcion obtener(int id) {
        String sql = "SELECT * FROM inscripcion WHERE id = ?";
        try (Connection c = DatabaseManager.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, id); 
            try (ResultSet r = ps.executeQuery()) {
                if (r.next()) return mapear(r);
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return null; 
    }

    
    
    public List<Inscripcion> listarPorEquipo(int equipoId) {
        List<Inscripcion> lista = new ArrayList<>();
        String sql = "SELECT * FROM inscripcion WHERE equipo_id = ? ORDER BY torneo_id";
        try (Connection c = DatabaseManager.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, equipoId);
            try (ResultSet r = ps.executeQuery()) {
                while (r.next()) lista.add(mapear(r));
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return lista;
    }

   
    public List<Inscripcion> listarPorTorneo(int torneoId) {
        List<Inscripcion> lista = new ArrayList<>();
        String sql = "SELECT * FROM inscripcion WHERE torneo_id = ? ORDER BY posicion IS NULL, posicion";
        try (Connection c = DatabaseManager.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, torneoId);
            try (ResultSet r = ps.executeQuery()) {
                while (r.next()) lista.add(mapear(r));
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return lista;
    }

    
    public int insertar(Inscripcion i) {
        String sql = "INSERT INTO inscripcion(equipo_id, torneo_id, posicion) VALUES(?,?,?)";
        try (Connection c = DatabaseManager.getConnection()) {
            
            if (contarInscritos(c, i.getTorneoId()) >= MAX_EQUIPOS) {
                return -1;
            }
           
            if (posicionOcupada(c, i.getTorneoId(), i.getPosicion(), 0)) {
                return -1;
            }
            
            try (PreparedStatement ps = c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
                ps.setInt(1, i.getEquipoId());
                ps.setInt(2, i.getTorneoId());
                setPosicion(ps, 3, i.getPosicion());
                ps.executeUpdate();
                try (ResultSet rs = ps.getGeneratedKeys()) {
                    if (rs.next()) {
                        i.setId(rs.getInt(1)); 
                        return i.getId();
                    }
                }
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return -1;
    }

    
    
    public boolean actualizar(Inscripcion i) {
        String sql = "UPDATE inscripcion SET equipo_id=?, torneo_id=?, posicion=? WHERE id=?";
        try (Connection c = DatabaseManager.getConnection()) {
           
            if (posicionOcupada(c, i.getTorneoId(), i.getPosicion(), i.getId())) {
                return false;
            }
            try (PreparedStatement ps = c.prepareStatement(sql)) {
                ps.setInt(1, i.getEquipoId());
                ps.setInt(2, i.getTorneoId());
                setPosicion(ps, 3, i.getPosicion());
                ps.setInt(4, i.getId());
                return ps.executeUpdate() > 0;
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return false;
    }

    
    public boolean eliminar(int id) {
        String sql = "DELETE FROM inscripcion WHERE id = ?";
        try (Connection c = DatabaseManager.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) { e.printStackTrace(); }
        return false;
    }

    
    
    private int contarInscritos(Connection c, int torneoId) throws SQLException {
        String sql = "SELECT COUNT(*) FROM inscripcion WHERE torneo_id = ?";
        try (PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, torneoId);
            try (ResultSet r = ps.executeQuery()) {
                return r.next() ? r.getInt(1) : 0;
            }
        }
    }

    
    private boolean posicionOcupada(Connection c, int torneoId, Integer posicion, int idExcluido) throws SQLException {
        if (posicion == null) {
            return false; 
        }
        String sql = "SELECT COUNT(*) FROM inscripcion WHERE torneo_id = ? AND posicion = ? AND id <> ?";
        try (PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, torneoId);
            ps.setInt(2, posicion);
            ps.setInt(3, idExcluido);
            try (ResultSet r = ps.executeQuery()) {
                return r.next() && r.getInt(1) > 0;
            }
        }
    }

    
    private void setPosicion(PreparedStatement ps, int indice, Integer posicion) throws SQLException {
        if (posicion == null) {
            ps.setNull(indice, Types.INTEGER);
        } else {
            ps.setInt(indice, posicion);
        }
    }

   
    private Inscripcion mapear(ResultSet r) throws SQLException {
        Inscripcion i = new Inscripcion();
        i.setId(r.getInt("id"));
        i.setEquipoId(r.getInt("equipo_id"));
        i.setTorneoId(r.getInt("torneo_id"));
        int pos = r.getInt("posicion");
        i.setPosicion(r.wasNull() ? null : pos);  
        return i;
    }
}