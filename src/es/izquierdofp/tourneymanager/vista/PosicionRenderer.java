package es.izquierdofp.tourneymanager.vista;

import java.awt.Color;
import java.awt.Component;
import javax.swing.JLabel;
import javax.swing.JTable;
import javax.swing.table.DefaultTableCellRenderer;

public class PosicionRenderer extends DefaultTableCellRenderer {

    private final int columnaPosicion;

    public PosicionRenderer(int columnaPosicion) {
        this.columnaPosicion = columnaPosicion;
    }

    @Override
    public Component getTableCellRendererComponent(
            JTable table, Object value, boolean isSelected,
            boolean hasFocus, int row, int column) {
        JLabel label = (JLabel) super.getTableCellRendererComponent(
                table, value, isSelected, hasFocus, row, column);
        if (!isSelected) {
            int fila = table.convertRowIndexToModel(row);
            Object val = table.getModel().getValueAt(fila, columnaPosicion);
            int posicion = (val instanceof Integer) ? (Integer) val : 0;

            Color bg = switch (posicion) {
                case 1 -> new Color(255, 215, 0);
                case 2 -> new Color(192, 192, 192);
                case 3 -> new Color(205, 127, 50);
                default -> null;
            };
            if (bg != null) {
                label.setBackground(bg);
                label.setForeground(Color.BLACK);
            } else {
                label.setBackground(table.getBackground());
                label.setForeground(table.getForeground());
            }
        }
        return label;
    }
}