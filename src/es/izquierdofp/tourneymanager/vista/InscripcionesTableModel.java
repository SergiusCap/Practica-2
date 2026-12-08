package es.izquierdofp.tourneymanager.vista;

import es.izquierdofp.tourneymanager.datos.EquipoDAO;
import es.izquierdofp.tourneymanager.datos.TorneoDAO;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.swing.table.AbstractTableModel;
import es.izquierdofp.tourneymanager.modelo.Equipo;
import es.izquierdofp.tourneymanager.modelo.Inscripcion;
import es.izquierdofp.tourneymanager.modelo.Torneo;

public class InscripcionesTableModel extends AbstractTableModel {

    private static final long serialVersionUID = 1L;
    private static final String[] COLS = {"ID", "Equipo", "Torneo", "Posición"};

    private List<Inscripcion> inscripciones;
    private final Map<Integer, String> nombresEquipos = new HashMap<>();
    private final Map<Integer, String> nombresTorneos = new HashMap<>();

    public InscripcionesTableModel(List<Inscripcion> inscripciones) {
        this(inscripciones, new EquipoDAO().listar(), new TorneoDAO().listar());
    }

    public InscripcionesTableModel(List<Inscripcion> inscripciones,
            List<Equipo> equipos, List<Torneo> torneos) {
        this.inscripciones = inscripciones;
        setEquipos(equipos);
        setTorneos(torneos);
    }

    public void setInscripciones(List<Inscripcion> inscripciones) {
        this.inscripciones = inscripciones;
        fireTableDataChanged();
    }

    public Inscripcion getInscripcion(int fila) {
        return inscripciones.get(fila);
    }

    public void setEquipos(List<Equipo> equipos) {
        nombresEquipos.clear();
        for (Equipo equipo : equipos) {
            nombresEquipos.put(equipo.getId(), equipo.getNombre());
        }
        fireTableDataChanged();
    }

    public void setTorneos(List<Torneo> torneos) {
        nombresTorneos.clear();
        for (Torneo torneo : torneos) {
            nombresTorneos.put(torneo.getId(), torneo.getNombre());
        }
        fireTableDataChanged();
    }

    @Override
    public int getRowCount() {
        return inscripciones.size();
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
            case 0, 3 -> Integer.class;
            default -> String.class;
        };
    }

    @Override
    public boolean isCellEditable(int fila, int columna) {
        return false;
    }

    @Override
    public Object getValueAt(int fila, int columna) {
        Inscripcion inscripcion = inscripciones.get(fila);
        return switch (columna) {
            case 0 -> inscripcion.getId();
            case 1 -> nombresEquipos.getOrDefault(inscripcion.getEquipoId(), "Equipo desconocido");
            case 2 -> nombresTorneos.getOrDefault(inscripcion.getTorneoId(), "Torneo desconocido");
            case 3 -> inscripcion.getPosicion();
            default -> "";
        };
    }
}
