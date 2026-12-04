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
import modelo.Jugador;


/**
 *
 * @author 2DAM
 */
public class JugadorDAO {
     public List<Jugador> obtenerTodos() {
        List<Jugador> lista = new ArrayList<>();
        String sql = "SELECT * FROM jugador";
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

    public List<Jugador> listaPorNombre(String nick) {
        List<Jugador> lista = new ArrayList<>();
        // PreparedStatement: el ? se sustituye de forma segura por el valor  
        String sql = "SELECT * FROM jugador WHERE nick = ? ";
        try (Connection c = DatabaseManager.getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, nick); // posición 1 = primer ? 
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

    public List<Jugador> listaPorEquipo(int equipoId) {
        List<Jugador> lista = new ArrayList<>();
        // PreparedStatement: el ? se sustituye de forma segura por el valor  
        String sql = "SELECT * FROM jugador WHERE equipo_Id = ? ";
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

    public void insertar(Jugador i) {
        String sql = "INSERT INTO jugador(equipo_Id,rol_Id,nick,nombre,edad)  VALUES(?,?,?,?,?)";
        // RETURN_GENERATED_KEYS: recuperar el id asignado por AUTOINCREMENT  
        try (Connection c = DatabaseManager.getConnection(); PreparedStatement ps = c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setInt(1, i.getEquipoId());
            ps.setInt(2, i.getRolId());
            ps.setString(3, i.getNick());
            ps.setString(4, i.getNombre());
            ps.setInt(5, i.getEdad());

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

    public void actualizar(Jugador i) {
        String sql = "UPDATE jugador SET equipo_Id=?, rol_Id=?,nick=?,nombre=?,edad=? WHERE id=?";
        try (Connection c = DatabaseManager.getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, i.getEquipoId());
            ps.setInt(2, i.getRolId());
            ps.setString(3, i.getNick());
            ps.setString(4, i.getNombre());
            ps.setInt(5, i.getEdad());
            ps.setInt(6, i.getId());
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void eliminar(int id) {
        String sql = "DELETE FROM jugador WHERE id = ?";
        try (Connection c = DatabaseManager.getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    /*id (int), nombre (String), ciudad (String), fundacion (int), logo(String) */
    private Jugador mapear(ResultSet r) throws SQLException {
        Jugador i = new Jugador();
        i.setId(r.getInt("id"));
        i.setEquipoId(r.getInt("equipo_Id"));
        i.setRolId(r.getInt("rol_Id"));
        i.setNick(r.getString("nick"));
        i.setNombre(r.getString("nombre"));
        i.setEdad(r.getInt("edad"));
        return i;
    }
    
    
    
}
