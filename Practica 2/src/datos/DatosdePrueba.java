package datos;

import java.time.LocalDate;
import modelo.*;

/**
 * Datos de prueba del anexo. Solo se cargan si la base de datos está vacía.
 *
 * @author 2DAM
 */
public class DatosdePrueba {

    public static void cargarSiVacia() {
        JuegoDAO juegoDAO = new JuegoDAO();
        if (!juegoDAO.listar().isEmpty()) {
            return; // ya hay datos
        }
        RolDAO rolDAO = new RolDAO();
        EquipoDAO equipoDAO = new EquipoDAO();
        JugadorDAO jugadorDAO = new JugadorDAO();
        TorneoDAO torneoDAO = new TorneoDAO();
        InscripcionDAO inscripcionDAO = new InscripcionDAO();

        // ── JUEGOS ────────────────────────────────────────────
        Juego lol = new Juego("League of Legends");
        Juego valorant = new Juego("Valorant");
        Juego rocket = new Juego("Rocket League");
        Juego fc = new Juego("EA Sports FC");
        Juego fortnite = new Juego("Fortnite");
        juegoDAO.insertar(lol);
        juegoDAO.insertar(valorant);
        juegoDAO.insertar(rocket);
        juegoDAO.insertar(fc);
        juegoDAO.insertar(fortnite);

        // ── ROLES ─────────────────────────────────────────────
        Rol capitan = new Rol("Capitán");
        Rol titular = new Rol("Titular");
        Rol suplente = new Rol("Suplente");
        Rol entrenador = new Rol("Entrenador");
        rolDAO.insertar(capitan);
        rolDAO.insertar(titular);
        rolDAO.insertar(suplente);
        rolDAO.insertar(entrenador);

        // ── EQUIPOS (8) ───────────────────────────────────────
        Equipo e1 = new Equipo("Izquierdo FP", "Zaragoza", 2018, null);
        Equipo e2 = new Equipo("Derecho FP", "Zaragoza", 2020, null);
        Equipo e3 = new Equipo("Medio FP", "Huesca", 2019, null);
        Equipo e4 = new Equipo("Al lado FP", "Teruel", 2021, null);
        Equipo e5 = new Equipo("Detrás de ti FP", "Zaragoza", 2016, null);
        Equipo e6 = new Equipo("Cuidado que te ven", "Tarazona", 2022, null);
        Equipo e7 = new Equipo("Tutututu", "Zaragoza", 2017, null);
        Equipo e8 = new Equipo("Albacete", "Albacete", 2023, null);
        equipoDAO.insertar(e1);
        equipoDAO.insertar(e2);
        equipoDAO.insertar(e3);
        equipoDAO.insertar(e4);
        equipoDAO.insertar(e5);
        equipoDAO.insertar(e6);
        equipoDAO.insertar(e7);
        equipoDAO.insertar(e8);

        // ── JUGADORES (3 por equipo) ──────────────────────────
        jugadorDAO.insertar(new Jugador(e1.getId(), capitan.getId(), "Messi", "Leo Mesi", 21));
        jugadorDAO.insertar(new Jugador(e1.getId(), titular.getId(), "Cristiano", "Cristi Ano", 19));
        jugadorDAO.insertar(new Jugador(e1.getId(), suplente.getId(), "PedroSanxe", "Ladron", 17));

        jugadorDAO.insertar(new Jugador(e2.getId(), capitan.getId(), "Anotop At", "Anatomia de un farsante", 23));
        jugadorDAO.insertar(new Jugador(e2.getId(), titular.getId(), "Irene", "Montero", 20));
        jugadorDAO.insertar(new Jugador(e2.getId(), entrenador.getId(), "Puigdemont", "Potedemonte", 31));

        jugadorDAO.insertar(new Jugador(e3.getId(), capitan.getId(), "Quevedo", "El linton", 22));
        jugadorDAO.insertar(new Jugador(e3.getId(), titular.getId(), "TostadoraDeluxe", "Octavian", 18));
        jugadorDAO.insertar(new Jugador(e3.getId(), suplente.getId(), "SergiusESP", "Sergio", 16));

        jugadorDAO.insertar(new Jugador(e4.getId(), capitan.getId(), "Xx_promax_xX", "Gil", 24));
        jugadorDAO.insertar(new Jugador(e4.getId(), titular.getId(), "Unpoe?", "Poe2", 19));
        jugadorDAO.insertar(new Jugador(e4.getId(), titular.getId(), "Marito", "Mario López", 21));

        jugadorDAO.insertar(new Jugador(e5.getId(), capitan.getId(), "Doritos", "Geoff Keighley", 25));
        jugadorDAO.insertar(new Jugador(e5.getId(), titular.getId(), "50_euro", "dani", 20));
        jugadorDAO.insertar(new Jugador(e5.getId(), suplente.getId(), "Mariano", "Rajoy", 17));

        jugadorDAO.insertar(new Jugador(e6.getId(), capitan.getId(), "Paco_Sanz", "Iván Moreno", 22));
        jugadorDAO.insertar(new Jugador(e6.getId(), titular.getId(), "Jordi_Wild", "Jorge el salvaje", 18));
        jugadorDAO.insertar(new Jugador(e6.getId(), entrenador.getId(), "Werlyb", "Yorch", 35));

        jugadorDAO.insertar(new Jugador(e7.getId(), capitan.getId(), "Yo2", "Yopers", 20));
        jugadorDAO.insertar(new Jugador(e7.getId(), titular.getId(), "Tavi", "Yopers Blasco", 23));
        jugadorDAO.insertar(new Jugador(e7.getId(), suplente.getId(), "Nachete", "Nacho Ibáñez", 16));

        jugadorDAO.insertar(new Jugador(e8.getId(), capitan.getId(), "Faker", "Rey Demonio Inmortal", 26));
        jugadorDAO.insertar(new Jugador(e8.getId(), titular.getId(), "XPeke", "Enrique Cedeño", 19));
        jugadorDAO.insertar(new Jugador(e8.getId(), titular.getId(), "Elbokeron", "Andrés Alguacil", 21));

        // ── TORNEOS (6) ───────────────────────────────────────
        // Fechas contadas desde hoy para que siempre haya pasados, uno en los
        // próximos 7 días y futuros, se ejecute el día que se ejecute
        LocalDate hoy = LocalDate.now();
        Torneo t1 = new Torneo("Copa Otoño", lol.getId(), hoy.minusDays(60).toString(), 500, false);
        Torneo t2 = new Torneo("Liga Cierzo", valorant.getId(), hoy.minusDays(20).toString(), 750, true);
        Torneo t3 = new Torneo("Torneo del Mes", rocket.getId(), hoy.plusDays(3).toString(), 300, false);
        Torneo t4 = new Torneo("Izquierdo Cup", fc.getId(), hoy.plusDays(30).toString(), 600, false);
        Torneo t5 = new Torneo("Fortnite Aragón", fortnite.getId(), hoy.plusDays(60).toString(), 1000, true);
        Torneo t6 = new Torneo("Valorant Winter", valorant.getId(), hoy.plusDays(90).toString(), 400, true);
        torneoDAO.insertar(t1); // pasado
        torneoDAO.insertar(t2); // pasado
        torneoDAO.insertar(t3); // próximos 7 días
        torneoDAO.insertar(t4); // futuro
        torneoDAO.insertar(t5); // futuro
        torneoDAO.insertar(t6); // futuro

        // ── INSCRIPCIONES (15 con posición en los torneos pasados) ──
        // Copa Otoño: 8 equipos, posiciones 1 a 8
        inscripcionDAO.insertar(new Inscripcion(e1.getId(), t1.getId(), 1));
        inscripcionDAO.insertar(new Inscripcion(e2.getId(), t1.getId(), 2));
        inscripcionDAO.insertar(new Inscripcion(e3.getId(), t1.getId(), 3));
        inscripcionDAO.insertar(new Inscripcion(e4.getId(), t1.getId(), 4));
        inscripcionDAO.insertar(new Inscripcion(e5.getId(), t1.getId(), 5));
        inscripcionDAO.insertar(new Inscripcion(e6.getId(), t1.getId(), 6));
        inscripcionDAO.insertar(new Inscripcion(e7.getId(), t1.getId(), 7));
        inscripcionDAO.insertar(new Inscripcion(e8.getId(), t1.getId(), 8));
        // Liga Cierzo: 7 equipos, posiciones 1 a 7
        inscripcionDAO.insertar(new Inscripcion(e5.getId(), t2.getId(), 1));
        inscripcionDAO.insertar(new Inscripcion(e1.getId(), t2.getId(), 2));
        inscripcionDAO.insertar(new Inscripcion(e3.getId(), t2.getId(), 3));
        inscripcionDAO.insertar(new Inscripcion(e7.getId(), t2.getId(), 4));
        inscripcionDAO.insertar(new Inscripcion(e2.getId(), t2.getId(), 5));
        inscripcionDAO.insertar(new Inscripcion(e8.getId(), t2.getId(), 6));
        inscripcionDAO.insertar(new Inscripcion(e4.getId(), t2.getId(), 7));
    }
}