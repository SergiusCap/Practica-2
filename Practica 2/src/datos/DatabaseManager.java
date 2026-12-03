package datos;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class DatabaseManager {
    // URL de conexión SQLite: "jdbc:sqlite:" + ruta del archivo .db 
    // Al usar solo el nombre, el archivo se crea en la raíz del proyecto.  

    private static final String DB_URL = "jdbc:sqlite:retrovault.db";

    /**
     * Devuelve una nueva conexión a la BD. El caller es responsable de cerrarla
     * (mejor con try-with-resources).
     */
    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(DB_URL);
    }

    /**
     * Crea la tabla "juegos" si todavía no existe. Se llama una sola vez al
     * arrancar la aplicación (desde Main).
     */
    public static void inicializar() {
        // IF NOT EXISTS → no falla si la tabla ya estaba creada 
        String sql = """ 
 PRAGMA foreign_keys = ON;  
                                       
CREATE TABLE IF NOT EXISTS juego (
id INTEGER PRIMARY KEY AUTOINCREMENT,
nombre TEXT NOT NULL UNIQUE
);
CREATE TABLE IF NOT EXISTS rol (
id INTEGER PRIMARY KEY AUTOINCREMENT,
nombre TEXT NOT NULL UNIQUE
);
CREATE TABLE IF NOT EXISTS equipo (
id INTEGER PRIMARY KEY AUTOINCREMENT,
nombre TEXT NOT NULL UNIQUE,
ciudad TEXT NOT NULL,
fundacion INTEGER NOT NULL CHECK (fundacion BETWEEN 1990 AND 2100),
logo TEXT
);
CREATE TABLE IF NOT EXISTS torneo (
id INTEGER PRIMARY KEY AUTOINCREMENT,
nombre TEXT NOT NULL,
juego_id INTEGER NOT NULL REFERENCES juego(id) ON DELETE RESTRICT,
fecha TEXT NOT NULL, -- AAAA-MM-DD
premio REAL NOT NULL CHECK (premio &gt;= 0),
online INTEGER NOT NULL DEFAULT 0 CHECK (online IN (0,1))
);
CREATE TABLE IF NOT EXISTS inscripcion (
id INTEGER PRIMARY KEY AUTOINCREMENT,
equipo_id INTEGER NOT NULL REFERENCES equipo(id) ON DELETE CASCADE,
torneo_id INTEGER NOT NULL REFERENCES torneo(id) ON DELETE CASCADE,
posicion INTEGER CHECK (posicion IS NULL OR posicion &gt;= 1), -- NULL = aún no se ha jugado
UNIQUE (equipo_id, torneo_id)
);
CREATE TABLE IF NOT EXISTS jugador (
id INTEGER PRIMARY KEY AUTOINCREMENT,
equipo_id INTEGER NOT NULL REFERENCES equipo(id) ON DELETE CASCADE,
rol_id INTEGER NOT NULL REFERENCES rol(id) ON DELETE RESTRICT,
nick TEXT NOT NULL UNIQUE,
nombre TEXT NOT NULL,
edad INTEGER NOT NULL CHECK (edad BETWEEN 14 AND 60)
);                              
""";
        try (Connection conn = getConnection(); Statement stmt = conn.createStatement()) {
            stmt.execute(sql);
        } catch (SQLException e) {
            System.err.println("Error al inicializar BD: " + e.getMessage());
        }
    }
}
