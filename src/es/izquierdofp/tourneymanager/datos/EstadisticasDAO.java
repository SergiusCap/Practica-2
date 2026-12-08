package es.izquierdofp.tourneymanager.datos;

import es.izquierdofp.tourneymanager.datos.DatabaseManager;
import java.sql.*;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Estadísticas del anexo (TourneyManager).
 *
 * @author 2DAM
 */
public class EstadisticasDAO {

    
    public int equiposInscritos(int torneoId) {
        String sql = "SELECT COUNT(*) FROM inscripcion WHERE torneo_id = ?";
        try (Connection c = DatabaseManager.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, torneoId);
            try (ResultSet r = ps.executeQuery()) {
                if (r.next()) return r.getInt(1); 
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return 0;
    }

    
    public double premioTotal() {
        String sql = "SELECT COALESCE(SUM(premio), 0) FROM torneo";
        try (Connection c = DatabaseManager.getConnection();
             Statement s = c.createStatement();
             ResultSet r = s.executeQuery(sql)) {
            if (r.next()) return r.getDouble(1);
        } catch (SQLException e) { e.printStackTrace(); }
        return 0.0;
    }

    
    public Map<String, Integer> ranking() {
        Map<String, Integer> mapa = new LinkedHashMap<>();
        String sql = "SELECT e.nombre, "
                + "SUM(CASE "
                + "    WHEN i.posicion = 1 THEN 10 "
                + "    WHEN i.posicion = 2 THEN 6 "
                + "    WHEN i.posicion = 3 THEN 4 "
                + "    WHEN i.posicion IS NOT NULL THEN 1 "
                + "    ELSE 0 END) AS puntos "
                + "FROM equipo e "
                + "LEFT JOIN inscripcion i ON i.equipo_id = e.id "
                + "GROUP BY e.id, e.nombre "
                + "ORDER BY puntos DESC, e.nombre";
        try (Connection c = DatabaseManager.getConnection();
             Statement s = c.createStatement();
             ResultSet r = s.executeQuery(sql)) {
            while (r.next()) mapa.put(r.getString("nombre"), r.getInt("puntos"));
        } catch (SQLException e) { e.printStackTrace(); }
        return mapa;
    }
}