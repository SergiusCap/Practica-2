package es.izquierdofp.tourneymanager.vista;

import es.izquierdofp.tourneymanager.datos.EquipoDAO;
import es.izquierdofp.tourneymanager.datos.EstadisticasDAO;
import es.izquierdofp.tourneymanager.datos.InscripcionDAO;
import es.izquierdofp.tourneymanager.datos.TorneoDAO;
import java.awt.BorderLayout;
import java.awt.Frame;
import java.util.Map;
import javax.swing.JComboBox;
import javax.swing.JDialog;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTabbedPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import es.izquierdofp.tourneymanager.modelo.Inscripcion;
import es.izquierdofp.tourneymanager.modelo.Torneo;

public class DialogoClasificacion extends JDialog {

    private final JComboBox<Torneo> cmbTorneo = new JComboBox<>();
    private final DefaultTableModel modeloClasificacion =
            new DefaultTableModel(new String[]{"Posición", "Equipo"}, 0);
    private final DefaultTableModel modeloRanking =
            new DefaultTableModel(new String[]{"Puesto", "Equipo", "Puntos"}, 0);

    public DialogoClasificacion(Frame padre) {
        super(padre, "Clasificación", true);

        for (Torneo t : new TorneoDAO().listar()) {
            cmbTorneo.addItem(t);
        }
        cmbTorneo.addActionListener(e -> cargarClasificacion());

        JTable tablaClasificacion = new JTable(modeloClasificacion);
        tablaClasificacion.setDefaultEditor(Object.class, null);
        tablaClasificacion.setDefaultRenderer(Object.class, new PosicionRenderer(0));

        JPanel panelTorneo = new JPanel(new BorderLayout());
        panelTorneo.add(cmbTorneo, BorderLayout.NORTH);
        panelTorneo.add(new JScrollPane(tablaClasificacion), BorderLayout.CENTER);

        int puesto = 1;
        for (Map.Entry<String, Integer> e : new EstadisticasDAO().ranking().entrySet()) {
            modeloRanking.addRow(new Object[]{puesto, e.getKey(), e.getValue()});
            puesto++;
        }
        JTable tablaRanking = new JTable(modeloRanking);
        tablaRanking.setDefaultEditor(Object.class, null);

        JTabbedPane pestanas = new JTabbedPane();
        pestanas.addTab("Clasificación del torneo", panelTorneo);
        pestanas.addTab("Ranking global", new JScrollPane(tablaRanking));
        add(pestanas);

        cargarClasificacion();
        setSize(450, 350);
        setLocationRelativeTo(padre);
    }

    private void cargarClasificacion() {
        modeloClasificacion.setRowCount(0);
        Torneo t = (Torneo) cmbTorneo.getSelectedItem();
        if (t == null) {
            return;
        }
        EquipoDAO equipoDAO = new EquipoDAO();
        for (Inscripcion i : new InscripcionDAO().listarPorTorneo(t.getId())) {
            String equipo = equipoDAO.obtenerPorId(i.getEquipoId()).getNombre();
            modeloClasificacion.addRow(new Object[]{i.getPosicion(), equipo});
        }
    }
}