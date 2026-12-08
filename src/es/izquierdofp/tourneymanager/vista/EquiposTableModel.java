package es.izquierdofp.tourneymanager.vista;

import java.util.List;
import javax.swing.table.AbstractTableModel;
import es.izquierdofp.tourneymanager.modelo.Equipo;

public class EquiposTableModel extends AbstractTableModel {

    private static final long serialVersionUID = 1L;
    private static final String[] COLS = {"ID", "Nombre", "Ciudad", "Fundación"};

    private List<Equipo> equipos;

    public EquiposTableModel(List<Equipo> equipos) {
        this.equipos = equipos;
    }

    public void setEquipos(List<Equipo> equipos) {
        this.equipos = equipos;
        fireTableDataChanged();
    }

    public Equipo getEquipo(int fila) {
        return equipos.get(fila);
    }

    @Override
    public int getRowCount() {
        return equipos.size();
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
        Equipo equipo = equipos.get(fila);
        return switch (columna) {
            case 0 -> equipo.getId();
            case 1 -> equipo.getNombre();
            case 2 -> equipo.getCiudad();
            case 3 -> equipo.getFundacion();
            default -> "";
        };
    }
}
