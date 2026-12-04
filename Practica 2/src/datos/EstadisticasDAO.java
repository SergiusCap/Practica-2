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
import java.util.LinkedHashMap;
import java.util.Map;


/**
 *
 * @author 2DAM
 */
public class EstadisticasDAO {
    /* int equiposInscritos(int torneoId) — Número de equipos inscritos en el torneo
double premioTotal() — Suma de los premios de todos los torneos
Map<String,Integer> ranking() — Nombre del equipo → puntos 
    (1.º = 10, 2.º = 6, 3.º = 4, resto con posición = 1), de mayor a menor (LinkedHashMap)
     */
    
    public int equiposInscritos(int torneoId) {
    // línea 29
String sql = "SELECT COUNT(DISTINCT equipo_id) FROM inscripcion WHERE torneo_id = ?";

    try (Connection c = DatabaseManager.getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
        ps.setInt(1, torneoId);
        try (ResultSet r = ps.executeQuery()) {
            if (r.next()) {
                return r.getInt(1); // primera columna del resultado
            }
        }
    } catch (SQLException e) {
        e.printStackTrace();
    }
    return 0;
}
    public double premioTotal() {
    String sql = "SELECT SUM(premio) FROM torneo";
    try (Connection c = DatabaseManager.getConnection(); Statement s = c.createStatement(); ResultSet r = s.executeQuery(sql)) {
        if (r.next()) {
            return r.getDouble(1); // si no hay torneos, SUM da NULL y getDouble devuelve 0
        }
    } catch (SQLException e) {
        e.printStackTrace();
    }
    return 0;
}
  public Map<String, Integer> ranking() {
    Map<String, Integer> mapa = new LinkedHashMap<>(); // LinkedHashMap mantiene el orden de inserción
    String sql = "SELECT e.nombre, "
            + "SUM(CASE "
            + "    WHEN i.posicion = 1 THEN 10 "
            + "    WHEN i.posicion = 2 THEN 6 "
            + "    WHEN i.posicion = 3 THEN 4 "
            + "    WHEN i.posicion IS NOT NULL THEN 1 "
            + "    ELSE 0 END) AS puntos "
            + "FROM equipo e "
            + "LEFT JOIN inscripcion i ON i.equipo_id  = e.id "
            + "GROUP BY e.id, e.nombre "
            + "ORDER BY puntos DESC";
    try (Connection c = DatabaseManager.getConnection(); Statement s = c.createStatement(); ResultSet r = s.executeQuery(sql)) {
        while (r.next()) {
            mapa.put(r.getString("nombre"), r.getInt("puntos"));
        }
    } catch (SQLException e) {
        e.printStackTrace();
    }
    return mapa;
}

}
