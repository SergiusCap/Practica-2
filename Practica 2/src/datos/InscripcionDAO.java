/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package datos;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import modelo.Inscripcion;

/**
 *
 * @author 2DAM
 */
public class InscripcionDAO {

    public List<Inscripcion> obtenerTodos() {
        List<Inscripcion> lista = new ArrayList<>();
        String sql = "SELECT * FROM inscripcion";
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

    public void insertar(Inscripcion i) {
        String sql = "INSERT INTO inscripcion(equipo_Id,torneo_Id,posicion)  VALUES(?,?,?)";
        // RETURN_GENERATED_KEYS: recuperar el id asignado por AUTOINCREMENT  
        try (Connection c = DatabaseManager.getConnection(); PreparedStatement ps = c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setInt(1, i.getEquipoId());
            ps.setInt(2, i.getTorneoId());
            ps.setInt(3, i.getPosicion());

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

    public void actualizar(Inscripcion i) {
        String sql = "UPDATE inscripcion SET equipo_Id=?,torneo_Id=?,posicion=? WHERE id=?";
        try (Connection c = DatabaseManager.getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, i.getEquipoId());
            ps.setInt(2, i.getTorneoId());
            ps.setInt(3, i.getPosicion());
            ps.setInt(4, i.getId());
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void eliminar(int id) {
        String sql = "DELETE FROM inscripcion WHERE id = ?";
        try (Connection c = DatabaseManager.getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }


   
    public List<Inscripcion> listaPorEquipoId(int equipoId) {
        List<Inscripcion> lista = new ArrayList<>();
        // PreparedStatement: el ? se sustituye de forma segura por el valor  
        String sql = "SELECT * FROM inscripcion WHERE equipo_id = ? ";
        try (Connection c = DatabaseManager.getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, equipoId); // posición 1 = primer ? 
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

    public List<Inscripcion> listaPorPosicion(int posicion) {
        List<Inscripcion> lista = new ArrayList<>();
        // PreparedStatement: el ? se sustituye de forma segura por el valor  
        String sql = "SELECT * FROM inscripcion WHERE posicion = ? ";
        try (Connection c = DatabaseManager.getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, posicion); // posición 1 = primer ? 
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
 /*List<Inscripcion> listarPorEquipo(int equipoId) — Inscripciones de un equipo
    List<Inscripcion> listarPorTorneo(int torneoId) — Inscripciones de un torneo, ordenadas por posición (las NULL al final)
     */
    public List<Inscripcion> listarPorTorneo(int torneoId) {
        List<Inscripcion> lista = new ArrayList<>();
        // PreparedStatement: el ? se sustituye de forma segura por el valor  
        String sql = "SELECT * FROM inscripcion WHERE torneo_Id = ? order by posicion ";
        try (Connection c = DatabaseManager.getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, torneoId); // posición 1 = primer ? 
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
    
    private Inscripcion mapear(ResultSet r) throws SQLException {
        Inscripcion i = new Inscripcion();
        i.setId(r.getInt("id"));
        i.setEquipoId(r.getInt("equipo_Id"));
        i.setTorneoId(r.getInt("torneo_Id"));
        i.setPosicion(r.getInt("posicion"));
        return i;
    }

}
