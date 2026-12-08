package es.izquierdofp.tourneymanager.vista;

import es.izquierdofp.tourneymanager.datos.JuegoDAO;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.swing.table.AbstractTableModel;
import es.izquierdofp.tourneymanager.modelo.Juego;
import es.izquierdofp.tourneymanager.modelo.Torneo;

public class TorneosTableModel extends AbstractTableModel {

    private static final long serialVersionUID = 1L;
    private static final String[] COLS = {"ID", "Nombre", "Juego", "Fecha", "Premio", "Online"};

    private List<Torneo> torneos;
    private final Map<Integer, String> nombresJuegos = new HashMap<>();

    public TorneosTableModel(List<Torneo> torneos) {
        this(torneos, new JuegoDAO().listar());
    }

    public TorneosTableModel(List<Torneo> torneos, List<Juego> juegos) {
        this.torneos = torneos;
        setJuegos(juegos);
    }

    public void setTorneos(List<Torneo> torneos) {
        this.torneos = torneos;
        fireTableDataChanged();
    }

    public Torneo getTorneo(int fila) {
        return torneos.get(fila);
    }

    public void setJuegos(List<Juego> juegos) {
        nombresJuegos.clear();
        for (Juego juego : juegos) {
            nombresJuegos.put(juego.getId(), juego.getNombre());
        }
        fireTableDataChanged();
    }

    @Override
    public int getRowCount() {
        return torneos.size();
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
        return switch (columna) {
            case 0 -> Integer.class;
            case 4 -> Double.class;
            case 5 -> Boolean.class;
            default -> String.class;
        };
    }

    @Override
    public boolean isCellEditable(int fila, int columna) {
        return false;
    }

    @Override
    public Object getValueAt(int fila, int columna) {
        Torneo torneo = torneos.get(fila);
        return switch (columna) {
            case 0 -> torneo.getId();
            case 1 -> torneo.getNombre();
            case 2 -> nombresJuegos.getOrDefault(torneo.getJuegoId(), "Juego desconocido");
            case 3 -> torneo.getFecha();
            case 4 -> torneo.getPremio();
            case 5 -> torneo.isOnline();
            default -> "";
        };
    }
}
