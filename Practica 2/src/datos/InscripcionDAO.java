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
        String sql = "INSERT INTO inscripcion(equipo_id, torneo_id, posicion) VALUES(?,?,?)";
        // RETURN_GENERATED_KEYS: recuperar el id asignado por AUTOINCREMENT
        try (Connection c = DatabaseManager.getConnection(); PreparedStatement ps = c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setInt(1, i.getEquipoId());
            ps.setInt(2, i.getTorneoId());
            setPosicion(ps, 3, i.getPosicion());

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
        String sql = "UPDATE inscripcion SET equipo_id=?, torneo_id=?, posicion=? WHERE id=?";
        try (Connection c = DatabaseManager.getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, i.getEquipoId());
            ps.setInt(2, i.getTorneoId());
            setPosicion(ps, 3, i.getPosicion());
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

    /* List<Inscripcion> listarPorEquipo(int equipoId) — Inscripciones de un equipo */
    public List<Inscripcion> listarPorEquipo(int equipoId) {
        List<Inscripcion> lista = new ArrayList<>();
        // PreparedStatement: el ? se sustituye de forma segura por el valor
        String sql = "SELECT * FROM inscripcion WHERE equipo_id = ?";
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
        String sql = "SELECT * FROM inscripcion WHERE posicion = ?";
        try (Connection c = DatabaseManager.getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, posicion);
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

    /* List<Inscripcion> listarPorTorneo(int torneoId) — Inscripciones de un torneo,
       ordenadas por posición (las NULL al final) */
    public List<Inscripcion> listarPorTorneo(int torneoId) {
        List<Inscripcion> lista = new ArrayList<>();
        // "posicion IS NULL" vale 0 para las que tienen posición y 1 para las NULL → las NULL van al final
        String sql = "SELECT * FROM inscripcion WHERE torneo_id = ? ORDER BY posicion IS NULL, posicion";
        try (Connection c = DatabaseManager.getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, torneoId);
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

    // Guarda la posición o NULL si todavía no se ha jugado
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
        i.setPosicion(r.wasNull() ? null : pos); // getInt devuelve 0 si es NULL → lo convertimos a null
        return i;
    }
}