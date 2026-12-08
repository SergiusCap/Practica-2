package es.izquierdofp.tourneymanager.vista;

import java.awt.Color;
import java.awt.Component;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import javax.swing.JLabel;
import javax.swing.JTable;
import javax.swing.table.DefaultTableCellRenderer;

public class TorneoRenderer extends DefaultTableCellRenderer {

    private final int columnaFecha;

    public TorneoRenderer(int columnaFecha) {
        this.columnaFecha = columnaFecha;
    }

    @Override
    public Component getTableCellRendererComponent(
            JTable table, Object value, boolean isSelected,
            boolean hasFocus, int row, int column) {
        JLabel label = (JLabel) super.getTableCellRendererComponent(
                table, value, isSelected, hasFocus, row, column);
        if (!isSelected) {
            int fila = table.convertRowIndexToModel(row);
            Object val = table.getModel().getValueAt(fila, columnaFecha);
            LocalDate fecha = LocalDate.parse(val.toString());
            long dias = ChronoUnit.DAYS.between(LocalDate.now(), fecha);

            Color bg;
            if (dias < 0) {
                bg = new Color(189, 189, 189);
            } else if (dias <= 7) {
                bg = new Color(255, 183, 77);
            } else {
                bg = new Color(129, 199, 132);
            }
            label.setBackground(bg);
            label.setForeground(Color.BLACK);
        }
        return label;
    }
}