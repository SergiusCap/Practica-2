package datos;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class DatabaseManager {

    // Base de datos por defecto: <home>/.tourneymanager/tourneymanager.db
    private static final Path CARPETA = Paths.get(System.getProperty("user.home"), ".tourneymanager");
    private static final String DB_URL = "jdbc:sqlite:" + CARPETA.resolve("tourneymanager.db");

    /**
     * Devuelve una nueva conexión a la BD con las claves foráneas activadas.
     * El caller es responsable de cerrarla (mejor con try-with-resources).
     */
    public static Connection getConnection() throws SQLException {
        try {
            Files.createDirectories(CARPETA); // si la carpeta no existe, SQLite no puede crear el .db
        } catch (IOException e) {
            throw new SQLException("No se pudo crear la carpeta " + CARPETA, e);
        }
        Connection conn = DriverManager.getConnection(DB_URL);
        try (Statement s = conn.createStatement()) {
            s.execute("PRAGMA foreign_keys = ON"); // se activa en CADA conexión
        }
        return conn;
    }

    /**
     * Crea las 6 tablas si todavía no existen. Se llama una sola vez al
     * arrancar la aplicación (desde el main).
     */
    public static void inicializar() {
        String sql = """
            CREATE TABLE IF NOT EXISTS juego (
              id      INTEGER PRIMARY KEY AUTOINCREMENT,
              nombre  TEXT    NOT NULL UNIQUE
            );

            CREATE TABLE IF NOT EXISTS rol (
              id      INTEGER PRIMARY KEY AUTOINCREMENT,
              nombre  TEXT    NOT NULL UNIQUE
            );

            CREATE TABLE IF NOT EXISTS equipo (
              id         INTEGER PRIMARY KEY AUTOINCREMENT,
              nombre     TEXT    NOT NULL UNIQUE,
              ciudad     TEXT    NOT NULL,
              fundacion  INTEGER NOT NULL CHECK (fundacion BETWEEN 1990 AND 2100),
              logo       TEXT
            );

            CREATE TABLE IF NOT EXISTS torneo (
              id        INTEGER PRIMARY KEY AUTOINCREMENT,
              nombre    TEXT    NOT NULL,
              juego_id  INTEGER NOT NULL REFERENCES juego(id) ON DELETE RESTRICT,
              fecha     TEXT    NOT NULL,                       -- AAAA-MM-DD
              premio    REAL    NOT NULL CHECK (premio >= 0),
              online    INTEGER NOT NULL DEFAULT 0 CHECK (online IN (0,1))
            );

            CREATE TABLE IF NOT EXISTS inscripcion (
              id         INTEGER PRIMARY KEY AUTOINCREMENT,
              equipo_id  INTEGER NOT NULL REFERENCES equipo(id) ON DELETE CASCADE,
              torneo_id  INTEGER NOT NULL REFERENCES torneo(id) ON DELETE CASCADE,
              posicion   INTEGER CHECK (posicion IS NULL OR posicion >= 1),   -- NULL = aún no se ha jugado
              UNIQUE (equipo_id, torneo_id)
            );

            CREATE TABLE IF NOT EXISTS jugador (
              id         INTEGER PRIMARY KEY AUTOINCREMENT,
              equipo_id  INTEGER NOT NULL REFERENCES equipo(id) ON DELETE CASCADE,
              rol_id     INTEGER NOT NULL REFERENCES rol(id) ON DELETE RESTRICT,
              nick       TEXT    NOT NULL UNIQUE,
              nombre     TEXT    NOT NULL,
              edad       INTEGER NOT NULL CHECK (edad BETWEEN 14 AND 60)
            );
            """;
        try (Connection conn = getConnection(); Statement stmt = conn.createStatement()) {
            // se ejecuta cada CREATE TABLE por separado para asegurar que se crean las 6
            for (String sentencia : sql.split(";")) {
                if (!sentencia.isBlank()) {
                    stmt.execute(sentencia);
                }
            }
        } catch (SQLException e) {
            System.err.println("Error al inicializar BD: " + e.getMessage());
        }
    }
}