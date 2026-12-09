/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package es.izquierdofp.tourneymanager.vista;

import com.formdev.flatlaf.FlatDarkLaf;
import com.formdev.flatlaf.FlatLaf;
import com.formdev.flatlaf.FlatLightLaf;
import es.izquierdofp.tourneymanager.vista.TorneosTableModel;
import es.izquierdofp.tourneymanager.vista.JugadoresTableModel;
import es.izquierdofp.tourneymanager.vista.InscripcionesTableModel;
import es.izquierdofp.tourneymanager.vista.ExportarCSVWorker;
import es.izquierdofp.tourneymanager.vista.EquiposTableModel;
import es.izquierdofp.tourneymanager.datos.EquipoDAO;
import es.izquierdofp.tourneymanager.datos.JuegoDAO;
import es.izquierdofp.tourneymanager.datos.RolDAO;
import es.izquierdofp.tourneymanager.datos.InscripcionDAO;
import es.izquierdofp.tourneymanager.datos.JugadorDAO;
import es.izquierdofp.tourneymanager.datos.TorneoDAO;
import es.izquierdofp.tourneymanager.modelo.Equipo;
import es.izquierdofp.tourneymanager.modelo.Inscripcion;
import es.izquierdofp.tourneymanager.modelo.Jugador;
import es.izquierdofp.tourneymanager.modelo.Torneo;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.io.File;
import java.util.ArrayList;
import java.util.Locale;
import java.util.List;
import java.util.function.BooleanSupplier;
import javax.swing.JFileChooser;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.JViewport;
import javax.swing.SwingUtilities;
import javax.swing.SwingWorker;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.filechooser.FileNameExtensionFilter;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableModel;

/**
 *
 * @author roter
 */
public class VentanaPrincipal extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(VentanaPrincipal.class.getName());

    private final EquipoDAO daoEquipos = new EquipoDAO();
    private final JugadorDAO daoJugadores = new JugadorDAO();
    private final TorneoDAO daoTorneos = new TorneoDAO();
    private final InscripcionDAO daoInscripciones = new InscripcionDAO();

    private EquiposTableModel modeloEquipos;
    private JugadoresTableModel modeloJugadores;
    private TorneosTableModel modeloTorneos;
    private InscripcionesTableModel modeloInscripciones;

    /**
     * Creates new form VentanaPrincipal
     */
    public VentanaPrincipal() {
        initComponents();
        configurarTablas();
        configurarMenuContextual();
        configurarBuscadores();
        configurarSelectorCSV();
        actualizarDatos();
        setLocationRelativeTo(null);
    }

    private void configurarTablas() {
        modeloEquipos = new EquiposTableModel(daoEquipos.listar());
        modeloJugadores = new JugadoresTableModel(new ArrayList<>());
        modeloTorneos = new TorneosTableModel(daoTorneos.listar());
        modeloInscripciones = new InscripcionesTableModel(daoInscripciones.listar());
        
        TablaEquipos.setModel(modeloEquipos);
        TablaJugadores.setModel(modeloJugadores);
        TablaTorneos.setModel(modeloTorneos);
        TablaInscripciones.setModel(modeloInscripciones);
        TorneoRenderer torneo = new TorneoRenderer(3);
        for (int i = 0; i < TablaTorneos.getColumnCount(); i++) {
            TablaTorneos.getColumnModel().getColumn(i).setCellRenderer(torneo);
        }
        PosicionRenderer posicion = new PosicionRenderer(3);
        for (int i = 0; i < TablaInscripciones.getColumnCount(); i++) {
            TablaInscripciones.getColumnModel().getColumn(i).setCellRenderer(posicion);
        }
        TablaEquipos.getSelectionModel().addListSelectionListener(evento -> {
            if (!evento.getValueIsAdjusting()) {
                cargarJugadoresDelEquipoSeleccionado();
                actualizarBotonesJugadores();
            }
        });
        TablaJugadores.getSelectionModel().addListSelectionListener(evento -> {
            if (!evento.getValueIsAdjusting()) {
                actualizarBotonesJugadores();
            }
        });
        actualizarBotonesJugadores();
        RelojLabel reloj = new RelojLabel();
        PanelEstadisticas.add(reloj);
    }

    private void actualizarBotonesJugadores() {
        boolean hayEquipo = TablaEquipos.getSelectedRow() >= 0;
        boolean hayJugador = hayEquipo && TablaJugadores.getSelectedRow() >= 0;
        BtnAñadirJugador.setEnabled(hayEquipo);
        BtnEditarJugador.setEnabled(hayJugador);
        BtnQuitarJugador.setEnabled(hayJugador);
    }

    private Equipo obtenerEquipoSeleccionado() {
        int filaVista = TablaEquipos.getSelectedRow();
        return filaVista < 0 ? null
                : modeloEquipos.getEquipo(TablaEquipos.convertRowIndexToModel(filaVista));
    }

    private int obtenerFilaSeleccionada(JTable tabla) {
        int filaVista = tabla == null ? -1 : tabla.getSelectedRow();
        if (filaVista < 0) {
            JOptionPane.showMessageDialog(this, "Selecciona una fila para realizar esta operación.",
                    "TourneyManager", JOptionPane.WARNING_MESSAGE);
            return -1;
        }
        return tabla.convertRowIndexToModel(filaVista);
    }

    private JTable obtenerTablaContextual() {
        if (PopupTablas.getInvoker() instanceof JTable tabla
                && (tabla == TablaEquipos || tabla == TablaTorneos
                || tabla == TablaInscripciones || tabla == TablaJugadores)
                && obtenerFilaModeloContextual() >= 0) {
            return tabla;
        }
        return null;
    }

    private void editarRegistro(JTable tabla) {
        int fila = obtenerFilaSeleccionada(tabla);
        if (fila < 0) {
            return;
        }
        boolean guardado = false;
        if (tabla == TablaEquipos) {
            DialogoEquipo dialogo = new DialogoEquipo(this, true, modeloEquipos.getEquipo(fila));
            dialogo.setVisible(true);
            guardado = dialogo.isGuardado();
        } else if (tabla == TablaTorneos) {
            DialogoTorneo dialogo = new DialogoTorneo(this, true, modeloTorneos.getTorneo(fila));
            dialogo.setVisible(true);
            guardado = dialogo.isGuardado();
        } else if (tabla == TablaInscripciones) {
            DialogoInscripcion dialogo = new DialogoInscripcion(this, true,
                    modeloInscripciones.getInscripcion(fila));
            dialogo.setVisible(true);
            guardado = dialogo.isGuardado();
        } else if (tabla == TablaJugadores) {
            Jugador jugador = modeloJugadores.getJugador(fila);
            Equipo equipo = daoEquipos.obtener(jugador.getEquipoId());
            if (equipo == null) {
                JOptionPane.showMessageDialog(this, "El equipo del jugador ya no existe.",
                        "Gestión de jugadores", JOptionPane.WARNING_MESSAGE);
                return;
            }
            DialogoJugador dialogo = new DialogoJugador(this, true, equipo, jugador);
            dialogo.setVisible(true);
            guardado = dialogo.isGuardado();
        }
        if (guardado) {
            actualizarDatos();
        }
    }

    private void eliminarRegistro(JTable tabla) {
        int fila = obtenerFilaSeleccionada(tabla);
        if (fila < 0) {
            return;
        }
        String mensaje;
        BooleanSupplier eliminar;
        if (tabla == TablaEquipos) {
            Equipo equipo = modeloEquipos.getEquipo(fila);
            mensaje = "¿Quieres eliminar el equipo «" + equipo.getNombre()
                    + "»?\n\nTambién se eliminarán sus jugadores e inscripciones asociados.";
            eliminar = () -> daoEquipos.eliminar(equipo.getId());
        } else if (tabla == TablaTorneos) {
            Torneo torneo = modeloTorneos.getTorneo(fila);
            mensaje = "¿Quieres eliminar el torneo «" + torneo.getNombre()
                    + "»?\n\nTambién se eliminarán sus inscripciones asociadas.";
            eliminar = () -> daoTorneos.eliminar(torneo.getId());
        } else if (tabla == TablaInscripciones) {
            Inscripcion inscripcion = modeloInscripciones.getInscripcion(fila);
            mensaje = "¿Quieres eliminar la inscripción del equipo «"
                    + modeloInscripciones.getValueAt(fila, 1) + "» en el torneo «"
                    + modeloInscripciones.getValueAt(fila, 2) + "»?";
            eliminar = () -> daoInscripciones.eliminar(inscripcion.getId());
        } else if (tabla == TablaJugadores) {
            Jugador jugador = modeloJugadores.getJugador(fila);
            mensaje = "¿Quieres eliminar el jugador «" + jugador.getNick() + "»?";
            eliminar = () -> daoJugadores.eliminar(jugador.getId());
        } else {
            return;
        }
        int respuesta = JOptionPane.showConfirmDialog(this, mensaje, "Confirmar eliminación",
                JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);
        if (respuesta != JOptionPane.YES_OPTION) {
            return;
        }
        try {
            if (eliminar.getAsBoolean()) {
                actualizarDatos();
            } else {
                JOptionPane.showMessageDialog(this, "No se pudo eliminar el registro. Puede que ya no exista o esté en uso.",
                        "TourneyManager", JOptionPane.ERROR_MESSAGE);
            }
        } catch (RuntimeException ex) {
            JOptionPane.showMessageDialog(this, "No se pudo eliminar el registro. Inténtalo de nuevo.",
                    "TourneyManager", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void anadirJugador() {
        Equipo equipo = obtenerEquipoSeleccionado();
        if (equipo == null) {
            JOptionPane.showMessageDialog(this, "Selecciona un equipo para añadir un jugador.",
                    "Gestión de jugadores", JOptionPane.WARNING_MESSAGE);
            return;
        }
        DialogoJugador dialogo = new DialogoJugador(this, true, equipo);
        dialogo.setVisible(true);
        if (dialogo.isGuardado()) {
            actualizarDatos();
        }
    }

    private void actualizarDatos() {
        Equipo seleccionado = obtenerEquipoSeleccionado();
        Integer idEquipo = seleccionado == null ? null : seleccionado.getId();
        List<Equipo> equipos = daoEquipos.listar();
        List<Torneo> torneos = daoTorneos.listar();

        buscarEquipos();
        buscarTorneos();
        modeloTorneos.setJuegos(new JuegoDAO().listar());
        modeloJugadores.setRoles(new RolDAO().listar());
        modeloInscripciones.setEquipos(equipos);
        modeloInscripciones.setTorneos(torneos);
        modeloInscripciones.setInscripciones(daoInscripciones.listar());

        if (idEquipo != null) {
            for (int filaModelo = 0; filaModelo < modeloEquipos.getRowCount(); filaModelo++) {
                if (modeloEquipos.getEquipo(filaModelo).getId() == idEquipo) {
                    int filaVista = TablaEquipos.convertRowIndexToView(filaModelo);
                    if (filaVista >= 0) {
                        TablaEquipos.setRowSelectionInterval(filaVista, filaVista);
                    }
                    break;
                }
            }
        }
        cargarJugadoresDelEquipoSeleccionado();
        actualizarBotonesJugadores();
        actualizarEstadisticas();
    }

    private void configurarMenuContextual() {
        MouseAdapter seleccionContextual = new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent evento) {
                seleccionarFilaContextual(evento);
            }

            @Override
            public void mouseReleased(MouseEvent evento) {
                seleccionarFilaContextual(evento);
            }
        };

        for (JTable tabla : new JTable[]{TablaEquipos, TablaJugadores, TablaTorneos, TablaInscripciones}) {
            tabla.addMouseListener(seleccionContextual);
            if (tabla.getParent() instanceof JViewport viewport) {
                viewport.addMouseListener(seleccionContextual);
            }
        }
        PopupEditar.setEnabled(false);
        PopupEliminar.setEnabled(false);
    }

    private void seleccionarFilaContextual(MouseEvent evento) {
        if (!evento.isPopupTrigger() && !SwingUtilities.isRightMouseButton(evento)) {
            return;
        }

        JTable tabla;
        if (evento.getSource() instanceof JTable tablaPulsada) {
            tabla = tablaPulsada;
        } else {
            tabla = (JTable) ((JViewport) evento.getSource()).getView();
        }
        int filaVista = tabla.rowAtPoint(SwingUtilities.convertPoint(
                evento.getComponent(), evento.getPoint(), tabla));
        if (filaVista >= 0) {
            tabla.setRowSelectionInterval(filaVista, filaVista);
        } else {
            tabla.clearSelection();
        }

        PopupTablas.setInvoker(tabla);
        boolean hayFila = obtenerFilaModeloContextual() >= 0;
        PopupEditar.setEnabled(hayFila);
        PopupEliminar.setEnabled(hayFila);
    }

    private int obtenerFilaModeloContextual() {
        if (!(PopupTablas.getInvoker() instanceof JTable tabla)) {
            return -1;
        }
        int filaVista = tabla.getSelectedRow();
        return filaVista < 0 ? -1 : tabla.convertRowIndexToModel(filaVista);
    }

    private void configurarBuscadores() {
        TxtBuscarEquipos.getDocument().addDocumentListener(new DocumentListener() {
            @Override
            public void insertUpdate(DocumentEvent evento) {
                buscarEquipos();
            }

            @Override
            public void removeUpdate(DocumentEvent evento) {
                buscarEquipos();
            }

            @Override
            public void changedUpdate(DocumentEvent evento) {
                buscarEquipos();
            }
        });

        TxtBuscarTorneos.getDocument().addDocumentListener(new DocumentListener() {
            @Override
            public void insertUpdate(DocumentEvent evento) {
                buscarTorneos();
            }

            @Override
            public void removeUpdate(DocumentEvent evento) {
                buscarTorneos();
            }

            @Override
            public void changedUpdate(DocumentEvent evento) {
                buscarTorneos();
            }
        });
    }

    private void buscarEquipos() {
        String texto = TxtBuscarEquipos.getText().trim();
        TablaEquipos.clearSelection();
        modeloEquipos.setEquipos(texto.isEmpty()
                ? daoEquipos.listar() : daoEquipos.buscar(texto));
    }

    private void buscarTorneos() {
        String texto = TxtBuscarTorneos.getText().trim();
        TablaTorneos.clearSelection();
        modeloTorneos.setTorneos(texto.isEmpty()
                ? daoTorneos.listar() : daoTorneos.buscar(texto));
    }

    private JTable obtenerTablaActiva() {
        return switch (jTabbedPane1.getSelectedIndex()) {
            case 0 ->
                TablaEquipos;
            case 1 ->
                TablaTorneos;
            case 2 ->
                TablaInscripciones;
            default ->
                throw new IllegalStateException("No hay ninguna pestaña seleccionada.");
        };
    }

    private TableModel obtenerDatosParaCSV() {
        JTable tabla = obtenerTablaActiva();
        String[] columnas = new String[tabla.getColumnCount()];
        Object[][] datos = new Object[tabla.getRowCount()][tabla.getColumnCount()];

        for (int columna = 0; columna < tabla.getColumnCount(); columna++) {
            columnas[columna] = tabla.getColumnName(columna);
        }
        for (int fila = 0; fila < tabla.getRowCount(); fila++) {
            for (int columna = 0; columna < tabla.getColumnCount(); columna++) {
                datos[fila][columna] = tabla.getValueAt(fila, columna);
            }
        }
        return new DefaultTableModel(datos, columnas);
    }

    private void configurarSelectorCSV() {
        SelectorCSV.setAcceptAllFileFilterUsed(false);
        SelectorCSV.setFileFilter(new FileNameExtensionFilter("Archivos CSV (*.csv)", "csv"));
    }

    private File seleccionarArchivoCSV() {
        if (SelectorCSV.showSaveDialog(this) != JFileChooser.APPROVE_OPTION) {
            return null;
        }

        File archivo = SelectorCSV.getSelectedFile();
        if (archivo == null) {
            return null;
        }
        if (archivo.isDirectory()) {
            JOptionPane.showMessageDialog(this, "Selecciona un archivo, no una carpeta.",
                    "Exportar CSV", JOptionPane.ERROR_MESSAGE);
            return null;
        }
        if (!archivo.getName().toLowerCase(Locale.ROOT).endsWith(".csv")) {
            archivo = new File(archivo.getParentFile(), archivo.getName() + ".csv");
        }
        SelectorCSV.setSelectedFile(archivo);

        if (archivo.exists() && JOptionPane.showConfirmDialog(this,
                "El archivo ya existe. ¿Quieres sobrescribirlo?\n" + archivo.getAbsolutePath(),
                "Exportar CSV", JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE) != JOptionPane.YES_OPTION) {
            return null;
        }
        return archivo;
    }

    private void exportarCSV() {
        try {
            TableModel datos = obtenerDatosParaCSV();
            File archivo = seleccionarArchivoCSV();
            if (archivo == null) {
                return;
            }

            ExportarCSVWorker tarea = new ExportarCSVWorker(datos, archivo, this);
            tarea.addPropertyChangeListener(evento -> {
                if ("state".equals(evento.getPropertyName())
                        && evento.getNewValue() == SwingWorker.StateValue.DONE) {
                    ItemExportarCSV.setEnabled(true);
                }
            });
            ItemExportarCSV.setEnabled(false);
            tarea.execute();
        } catch (RuntimeException e) {
            ItemExportarCSV.setEnabled(true);
            JOptionPane.showMessageDialog(this, "Error al exportar: " + e.getMessage(),
                    "Exportar CSV", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void actualizarEstadisticas() {
        LblTotalEquipos.setText("Equipos: " + daoEquipos.listar().size());
        LblTotalTorneos.setText("Torneos: " + daoTorneos.listar().size());
        LblTotalInscripciones.setText("Inscripciones: " + daoInscripciones.listar().size());
    }

    private void cargarJugadoresDelEquipoSeleccionado() {
        int filaVista = TablaEquipos.getSelectedRow();
        if (filaVista < 0) {
            modeloJugadores.setJugadores(new ArrayList<>());
            return;
        }

        int filaModelo = TablaEquipos.convertRowIndexToModel(filaVista);
        int equipoId = modeloEquipos.getEquipo(filaModelo).getId();
        modeloJugadores.setJugadores(daoJugadores.listarPorEquipo(equipoId));
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        PopupTablas = new javax.swing.JPopupMenu();
        PopupEditar = new javax.swing.JMenuItem();
        PopupEliminar = new javax.swing.JMenuItem();
        SelectorCSV = new javax.swing.JFileChooser();
        jTabbedPane1 = new javax.swing.JTabbedPane();
        Equipos = new javax.swing.JPanel();
        PanelBuscarEquipos = new javax.swing.JPanel();
        LblBuscarEquipos = new javax.swing.JLabel();
        TxtBuscarEquipos = new javax.swing.JTextField();
        DivideEquipos = new javax.swing.JSplitPane();
        jScrollPane1 = new javax.swing.JScrollPane();
        TablaEquipos = new javax.swing.JTable();
        jScrollPane2 = new javax.swing.JScrollPane();
        TablaJugadores = new javax.swing.JTable();
        PanelBotonesJugadores = new javax.swing.JPanel();
        BtnAñadirJugador = new javax.swing.JButton();
        BtnEditarJugador = new javax.swing.JButton();
        BtnQuitarJugador = new javax.swing.JButton();
        Torneos = new javax.swing.JPanel();
        PanelBuscarTorneos = new javax.swing.JPanel();
        LblBuscarTorneos = new javax.swing.JLabel();
        TxtBuscarTorneos = new javax.swing.JTextField();
        ScrollTorneos = new javax.swing.JScrollPane();
        TablaTorneos = new javax.swing.JTable();
        Inscripciones = new javax.swing.JPanel();
        ScrollInscripciones = new javax.swing.JScrollPane();
        TablaInscripciones = new javax.swing.JTable();
        PanelEstadisticas = new javax.swing.JPanel();
        LblTotalEquipos = new javax.swing.JLabel();
        LblTotalTorneos = new javax.swing.JLabel();
        LblTotalInscripciones = new javax.swing.JLabel();
        BarraMenu = new javax.swing.JMenuBar();
        MenuArchivo = new javax.swing.JMenu();
        ItemExportarCSV = new javax.swing.JMenuItem();
        ItemSalir = new javax.swing.JMenuItem();
        MenuEdicion = new javax.swing.JMenu();
        ItemNuevo = new javax.swing.JMenuItem();
        ItemEditar = new javax.swing.JMenuItem();
        ItemEliminar = new javax.swing.JMenuItem();
        ItemCatalogos = new javax.swing.JMenuItem();
        MenuVer = new javax.swing.JMenu();
        ItemTemaClaro = new javax.swing.JMenuItem();
        ItemTemaOscuro = new javax.swing.JMenuItem();
        ItemClasificacion = new javax.swing.JMenuItem();
        MenuAyuda = new javax.swing.JMenu();
        ItemAcercaDe = new javax.swing.JMenuItem();

        PopupEditar.setText("Editar");
        PopupEditar.addActionListener(this::PopupEditarActionPerformed);
        PopupTablas.add(PopupEditar);

        PopupEliminar.setText("Eliminar");
        PopupEliminar.addActionListener(this::PopupEliminarActionPerformed);
        PopupTablas.add(PopupEliminar);

        SelectorCSV.setDialogType(javax.swing.JFileChooser.SAVE_DIALOG);
        SelectorCSV.setDialogTitle("Exportar CSV");

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        Equipos.setLayout(new java.awt.BorderLayout());

        PanelBuscarEquipos.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT));

        LblBuscarEquipos.setText("Buscar:");
        PanelBuscarEquipos.add(LblBuscarEquipos);

        TxtBuscarEquipos.setColumns(20);
        TxtBuscarEquipos.addActionListener(this::TxtBuscarEquiposActionPerformed);
        PanelBuscarEquipos.add(TxtBuscarEquipos);

        Equipos.add(PanelBuscarEquipos, java.awt.BorderLayout.NORTH);

        DivideEquipos.setDividerSize(8);
        DivideEquipos.setOrientation(javax.swing.JSplitPane.VERTICAL_SPLIT);
        DivideEquipos.setResizeWeight(0.5);

        TablaEquipos.setAutoCreateRowSorter(true);
        TablaEquipos.setComponentPopupMenu(PopupTablas);
        TablaEquipos.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        TablaEquipos.setRowHeight(26);
        TablaEquipos.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        jScrollPane1.setViewportView(TablaEquipos);

        DivideEquipos.setTopComponent(jScrollPane1);

        TablaJugadores.setAutoCreateRowSorter(true);
        TablaJugadores.setComponentPopupMenu(PopupTablas);
        TablaJugadores.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        TablaJugadores.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        jScrollPane2.setViewportView(TablaJugadores);

        DivideEquipos.setBottomComponent(jScrollPane2);

        Equipos.add(DivideEquipos, java.awt.BorderLayout.CENTER);

        BtnAñadirJugador.setText("Añadir");
        BtnAñadirJugador.addActionListener(this::BtnAñadirJugadorActionPerformed);
        PanelBotonesJugadores.add(BtnAñadirJugador);

        BtnEditarJugador.setText("Editar");
        BtnEditarJugador.addActionListener(this::BtnEditarJugadorActionPerformed);
        PanelBotonesJugadores.add(BtnEditarJugador);

        BtnQuitarJugador.setText("Quitar");
        BtnQuitarJugador.addActionListener(this::BtnQuitarJugadorActionPerformed);
        PanelBotonesJugadores.add(BtnQuitarJugador);

        Equipos.add(PanelBotonesJugadores, java.awt.BorderLayout.SOUTH);

        jTabbedPane1.addTab("Equipos", Equipos);

        Torneos.setLayout(new java.awt.BorderLayout());

        PanelBuscarTorneos.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT));

        LblBuscarTorneos.setText("Buscar:");
        PanelBuscarTorneos.add(LblBuscarTorneos);

        TxtBuscarTorneos.setColumns(20);
        PanelBuscarTorneos.add(TxtBuscarTorneos);

        Torneos.add(PanelBuscarTorneos, java.awt.BorderLayout.NORTH);

        TablaTorneos.setAutoCreateRowSorter(true);
        TablaTorneos.setComponentPopupMenu(PopupTablas);
        TablaTorneos.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        TablaTorneos.setRowHeight(26);
        TablaTorneos.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        ScrollTorneos.setViewportView(TablaTorneos);

        Torneos.add(ScrollTorneos, java.awt.BorderLayout.CENTER);

        jTabbedPane1.addTab("Torneos", Torneos);

        Inscripciones.setLayout(new java.awt.BorderLayout());

        TablaInscripciones.setAutoCreateRowSorter(true);
        TablaInscripciones.setComponentPopupMenu(PopupTablas);
        TablaInscripciones.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        TablaInscripciones.setRowHeight(26);
        TablaInscripciones.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        ScrollInscripciones.setViewportView(TablaInscripciones);

        Inscripciones.add(ScrollInscripciones, java.awt.BorderLayout.CENTER);

        jTabbedPane1.addTab("Inscripciones", Inscripciones);

        getContentPane().add(jTabbedPane1, java.awt.BorderLayout.CENTER);

        LblTotalEquipos.setText("Equipos: 0");
        PanelEstadisticas.add(LblTotalEquipos);

        LblTotalTorneos.setText("Torneos: 0");
        PanelEstadisticas.add(LblTotalTorneos);

        LblTotalInscripciones.setText("Inscripciones: 0");
        PanelEstadisticas.add(LblTotalInscripciones);

        getContentPane().add(PanelEstadisticas, java.awt.BorderLayout.SOUTH);

        MenuArchivo.setText("Archivo");

        ItemExportarCSV.setText("Exportar CSV");
        ItemExportarCSV.addActionListener(this::ItemExportarCSVActionPerformed);
        MenuArchivo.add(ItemExportarCSV);

        ItemSalir.setAccelerator(javax.swing.KeyStroke.getKeyStroke(java.awt.event.KeyEvent.VK_Q, java.awt.event.InputEvent.CTRL_DOWN_MASK));
        ItemSalir.setText("Salir");
        ItemSalir.addActionListener(this::ItemSalirActionPerformed);
        MenuArchivo.add(ItemSalir);

        BarraMenu.add(MenuArchivo);

        MenuEdicion.setText("Edición");

        ItemNuevo.setAccelerator(javax.swing.KeyStroke.getKeyStroke(java.awt.event.KeyEvent.VK_N, java.awt.event.InputEvent.CTRL_DOWN_MASK));
        ItemNuevo.setText("Nuevo");
        ItemNuevo.addActionListener(this::ItemNuevoActionPerformed);
        MenuEdicion.add(ItemNuevo);

        ItemEditar.setAccelerator(javax.swing.KeyStroke.getKeyStroke(java.awt.event.KeyEvent.VK_E, java.awt.event.InputEvent.CTRL_DOWN_MASK));
        ItemEditar.setText("Editar");
        ItemEditar.addActionListener(this::ItemEditarActionPerformed);
        MenuEdicion.add(ItemEditar);

        ItemEliminar.setAccelerator(javax.swing.KeyStroke.getKeyStroke(java.awt.event.KeyEvent.VK_DELETE, 0));
        ItemEliminar.setText("Eliminar");
        ItemEliminar.addActionListener(this::ItemEliminarActionPerformed);
        MenuEdicion.add(ItemEliminar);

        ItemCatalogos.setText("Catálogos");
        ItemCatalogos.addActionListener(this::ItemCatalogosActionPerformed);
        MenuEdicion.add(ItemCatalogos);

        BarraMenu.add(MenuEdicion);

        MenuVer.setText("Ver");

        ItemTemaClaro.setText("Tema claro");
        ItemTemaClaro.addActionListener(this::ItemTemaClaroActionPerformed);
        MenuVer.add(ItemTemaClaro);

        ItemTemaOscuro.setText("Tema oscuro");
        ItemTemaOscuro.addActionListener(this::ItemTemaOscuroActionPerformed);
        MenuVer.add(ItemTemaOscuro);

        ItemClasificacion.setText("Clasificación");
        ItemClasificacion.addActionListener(this::ItemClasificacionActionPerformed);
        MenuVer.add(ItemClasificacion);

        BarraMenu.add(MenuVer);

        MenuAyuda.setText("Ayuda");

        ItemAcercaDe.setText("Acerca de");
        ItemAcercaDe.addActionListener(this::ItemAcercaDeActionPerformed);
        MenuAyuda.add(ItemAcercaDe);

        BarraMenu.add(MenuAyuda);

        setJMenuBar(BarraMenu);

        pack();
    }// </editor-fold>//GEN-END:initComponents
    

    private void TxtBuscarEquiposActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_TxtBuscarEquiposActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_TxtBuscarEquiposActionPerformed

    private void ItemExportarCSVActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ItemExportarCSVActionPerformed
        exportarCSV();
    }//GEN-LAST:event_ItemExportarCSVActionPerformed

    private void ItemTemaClaroActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ItemTemaClaroActionPerformed
        if (FlatLightLaf.setup()) {
            FlatLaf.updateUI();
            SelectorCSV.updateUI();
        } else {
            JOptionPane.showMessageDialog(this, "No se ha podido aplicar el tema claro.",
                    "Cambiar tema", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_ItemTemaClaroActionPerformed

    private void ItemTemaOscuroActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ItemTemaOscuroActionPerformed
        if (FlatDarkLaf.setup()) {
            FlatLaf.updateUI();
            SelectorCSV.updateUI();
        } else {
            JOptionPane.showMessageDialog(this, "No se ha podido aplicar el tema oscuro.",
                    "Cambiar tema", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_ItemTemaOscuroActionPerformed

    private void ItemSalirActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ItemSalirActionPerformed
        System.exit(0);
    }//GEN-LAST:event_ItemSalirActionPerformed

    private void ItemAcercaDeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ItemAcercaDeActionPerformed
        JOptionPane.showMessageDialog(this,
                "TourneyManager\nVersión 1.0\n\n"
                + "Gestor de torneos de eSports.\n\n"
                + "2º DAM — Izquierdo FP\nCurso 2026/2027",
                "Acerca de", JOptionPane.INFORMATION_MESSAGE);
    }//GEN-LAST:event_ItemAcercaDeActionPerformed

    private void ItemNuevoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ItemNuevoActionPerformed
        boolean guardado;
        switch (jTabbedPane1.getSelectedIndex()) {
            case 0 -> {
                DialogoEquipo dialogo = new DialogoEquipo(this, true);
                dialogo.setVisible(true);
                guardado = dialogo.isGuardado();
            }
            case 1 -> {
                DialogoTorneo dialogo = new DialogoTorneo(this, true);
                dialogo.setVisible(true);
                guardado = dialogo.isGuardado();
            }
            case 2 -> {
                DialogoInscripcion dialogo = new DialogoInscripcion(this, true);
                dialogo.setVisible(true);
                guardado = dialogo.isGuardado();
            }
            default -> {
                return;
            }
        }
        if (guardado) {
            actualizarDatos();
        }
    }//GEN-LAST:event_ItemNuevoActionPerformed

    private void ItemEditarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ItemEditarActionPerformed
        editarRegistro(obtenerTablaActiva());
    }//GEN-LAST:event_ItemEditarActionPerformed

    private void ItemEliminarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ItemEliminarActionPerformed
        eliminarRegistro(obtenerTablaActiva());
    }//GEN-LAST:event_ItemEliminarActionPerformed

    private void ItemCatalogosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ItemCatalogosActionPerformed
        DialogoCatalogos dialogo = new DialogoCatalogos(this, true);
        dialogo.setVisible(true);
        actualizarDatos();
    }//GEN-LAST:event_ItemCatalogosActionPerformed

    private void PopupEditarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_PopupEditarActionPerformed
        editarRegistro(obtenerTablaContextual());
    }//GEN-LAST:event_PopupEditarActionPerformed

    private void PopupEliminarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_PopupEliminarActionPerformed
        eliminarRegistro(obtenerTablaContextual());
    }//GEN-LAST:event_PopupEliminarActionPerformed

    private void BtnAñadirJugadorActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnAñadirJugadorActionPerformed
        anadirJugador();
    }//GEN-LAST:event_BtnAñadirJugadorActionPerformed

    private void BtnEditarJugadorActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnEditarJugadorActionPerformed
        editarRegistro(TablaJugadores);
    }//GEN-LAST:event_BtnEditarJugadorActionPerformed

    private void BtnQuitarJugadorActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnQuitarJugadorActionPerformed
        eliminarRegistro(TablaJugadores);
    }//GEN-LAST:event_BtnQuitarJugadorActionPerformed

    private void ItemClasificacionActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ItemClasificacionActionPerformed
        DialogoClasificacion clasificacion = new DialogoClasificacion(this);
    clasificacion.setVisible(true);
    }//GEN-LAST:event_ItemClasificacionActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        if (!FlatLightLaf.setup()) {
            logger.warning("No se ha podido aplicar el tema claro inicial.");
        }

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new VentanaPrincipal().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JMenuBar BarraMenu;
    private javax.swing.JButton BtnAñadirJugador;
    private javax.swing.JButton BtnEditarJugador;
    private javax.swing.JButton BtnQuitarJugador;
    private javax.swing.JSplitPane DivideEquipos;
    private javax.swing.JPanel Equipos;
    private javax.swing.JPanel Inscripciones;
    private javax.swing.JMenuItem ItemAcercaDe;
    private javax.swing.JMenuItem ItemCatalogos;
    private javax.swing.JMenuItem ItemClasificacion;
    private javax.swing.JMenuItem ItemEditar;
    private javax.swing.JMenuItem ItemEliminar;
    private javax.swing.JMenuItem ItemExportarCSV;
    private javax.swing.JMenuItem ItemNuevo;
    private javax.swing.JMenuItem ItemSalir;
    private javax.swing.JMenuItem ItemTemaClaro;
    private javax.swing.JMenuItem ItemTemaOscuro;
    private javax.swing.JLabel LblBuscarEquipos;
    private javax.swing.JLabel LblBuscarTorneos;
    private javax.swing.JLabel LblTotalEquipos;
    private javax.swing.JLabel LblTotalInscripciones;
    private javax.swing.JLabel LblTotalTorneos;
    private javax.swing.JMenu MenuArchivo;
    private javax.swing.JMenu MenuAyuda;
    private javax.swing.JMenu MenuEdicion;
    private javax.swing.JMenu MenuVer;
    private javax.swing.JPanel PanelBotonesJugadores;
    private javax.swing.JPanel PanelBuscarEquipos;
    private javax.swing.JPanel PanelBuscarTorneos;
    private javax.swing.JPanel PanelEstadisticas;
    private javax.swing.JMenuItem PopupEditar;
    private javax.swing.JMenuItem PopupEliminar;
    private javax.swing.JPopupMenu PopupTablas;
    private javax.swing.JScrollPane ScrollInscripciones;
    private javax.swing.JScrollPane ScrollTorneos;
    private javax.swing.JFileChooser SelectorCSV;
    private javax.swing.JTable TablaEquipos;
    private javax.swing.JTable TablaInscripciones;
    private javax.swing.JTable TablaJugadores;
    private javax.swing.JTable TablaTorneos;
    private javax.swing.JPanel Torneos;
    private javax.swing.JTextField TxtBuscarEquipos;
    private javax.swing.JTextField TxtBuscarTorneos;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTabbedPane jTabbedPane1;
    // End of variables declaration//GEN-END:variables
}
