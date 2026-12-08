package es.izquierdofp.tourneymanager.vista;

import es.izquierdofp.tourneymanager.datos.RolDAO;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.swing.table.AbstractTableModel;
import es.izquierdofp.tourneymanager.modelo.Jugador;
import es.izquierdofp.tourneymanager.modelo.Rol;

/**
 *
 * @author roter
 */
public class JugadoresTableModel extends AbstractTableModel {

    private static final long serialVersionUID = 1L;
    private static final String[] COLS = {"Nick", "Nombre", "Rol", "Edad"};

    private List<Jugador> jugadores;
    private final Map<Integer, String> nombresRoles = new HashMap<>();

    public JugadoresTableModel(List<Jugador> jugadores) {
        this(jugadores, new RolDAO().listar());
    }

    public JugadoresTableModel(List<Jugador> jugadores, List<Rol> roles) {
        this.jugadores = jugadores;
        setRoles(roles);
    }

    public void setJugadores(List<Jugador> jugadores) {
        this.jugadores = jugadores;
        fireTableDataChanged();
    }

    public Jugador getJugador(int fila) {
        return jugadores.get(fila);
    }

    public void setRoles(List<Rol> roles) {
        nombresRoles.clear();
        for (Rol rol : roles) {
            nombresRoles.put(rol.getId(), rol.getNombre());
        }
        fireTableDataChanged();
    }

    @Override
    public int getRowCount() {
        return jugadores.size();
    }

    @Override
    public int getColumnCount() {
        return COLS.length;
    }

    @Override
    public String getColumnName(int columna) {
        return COLS[columna];
    }

    @Override
    public Class<?> getColumnClass(int columna) {
        return columna == 3 ? Integer.class : String.class;
    }

    @Override
    public boolean isCellEditable(int fila, int columna) {
        return false;
    }

    @Override
    public Object getValueAt(int fila, int columna) {
        Jugador jugador = jugadores.get(fila);
        return switch (columna) {
            case 0 -> jugador.getNick();
            case 1 -> jugador.getNombre();
            case 2 -> nombresRoles.getOrDefault(jugador.getRolId(), "Rol desconocido");
            case 3 -> jugador.getEdad();
            default -> "";
        };
    }
}
