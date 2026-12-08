package es.izquierdofp.tourneymanager.vista;

import es.izquierdofp.tourneymanager.datos.JuegoDAO;
import es.izquierdofp.tourneymanager.datos.TorneoDAO;
import es.izquierdofp.tourneymanager.modelo.Juego;
import es.izquierdofp.tourneymanager.modelo.Torneo;
import java.text.NumberFormat;
import java.text.ParseException;
import java.text.ParsePosition;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import javax.swing.JFormattedTextField;
import javax.swing.JOptionPane;
import javax.swing.JSpinner;

public class DialogoTorneo extends javax.swing.JDialog {

    private final TorneoDAO torneoDAO = new TorneoDAO();
    private final boolean edicion;
    private final int idOriginal;
    private boolean guardado;
    private Torneo torneoGuardado;

    public DialogoTorneo(java.awt.Frame parent, boolean modal) {
        this(parent, modal, null);
    }

    public DialogoTorneo(java.awt.Frame parent, boolean modal, Torneo torneo) {
        super(parent, modal);
        edicion = torneo != null;
        idOriginal = edicion ? torneo.getId() : 0;
        initComponents();
        javax.swing.DefaultListCellRenderer renderizador = new javax.swing.DefaultListCellRenderer();
        CmbJuego.setRenderer((lista, juego, indice, seleccionado, foco) -> {
            javax.swing.JLabel etiqueta = (javax.swing.JLabel) renderizador
                    .getListCellRendererComponent(lista, juego, indice, seleccionado, foco);
            etiqueta.setText(juego == null ? "" : juego.getNombre());
            return etiqueta;
        });
        cargarJuegos();
        ((JSpinner.NumberEditor) SpnPremio.getEditor()).getTextField()
                .setFocusLostBehavior(JFormattedTextField.PERSIST);
        if (edicion) {
            TxtNombre.setText(torneo.getNombre());
            TxtFecha.setText(torneo.getFecha());
            SpnPremio.setValue(torneo.getPremio());
            ChkOnline.setSelected(torneo.isOnline());
            for (int indice = 0; indice < CmbJuego.getItemCount(); indice++) {
                if (CmbJuego.getItemAt(indice).getId() == torneo.getJuegoId()) {
                    CmbJuego.setSelectedIndex(indice);
                    break;
                }
            }
        }
        getRootPane().registerKeyboardAction(this::BtnCancelarActionPerformed,
                javax.swing.KeyStroke.getKeyStroke(java.awt.event.KeyEvent.VK_ESCAPE, 0),
                javax.swing.JComponent.WHEN_IN_FOCUSED_WINDOW);
        setLocationRelativeTo(parent);
        addWindowListener(new java.awt.event.WindowAdapter() {
            @Override
            public void windowActivated(java.awt.event.WindowEvent evt) {
                cargarJuegos();
            }
        });
    }

    public boolean isGuardado() {
        return guardado;
    }

    public Torneo getTorneoGuardado() {
        return torneoGuardado;
    }

    private void cargarJuegos() {
        Juego seleccionado = (Juego) CmbJuego.getSelectedItem();
        Integer idSeleccionado = seleccionado == null ? null : seleccionado.getId();
        CmbJuego.removeAllItems();
        int indiceSeleccionado = -1;
        for (Juego juego : new JuegoDAO().listar()) {
            CmbJuego.addItem(juego);
            if (idSeleccionado != null && juego.getId() == idSeleccionado) {
                indiceSeleccionado = CmbJuego.getItemCount() - 1;
            }
        }
        CmbJuego.setSelectedIndex(indiceSeleccionado);
    }

    private double leerPremio() throws ParseException {
        JSpinner.NumberEditor editor = (JSpinner.NumberEditor) SpnPremio.getEditor();
        String texto = editor.getTextField().getText().trim();
        NumberFormat formato = editor.getFormat();
        ParsePosition posicion = new ParsePosition(0);
        Number numero = formato.parse(texto, posicion);
        if (numero == null || posicion.getIndex() != texto.length()
                || !Double.isFinite(numero.doubleValue()) || numero.doubleValue() < 0) {
            throw new ParseException("El premio debe ser un número finito mayor o igual a 0.", 0);
        }
        double valorActual = ((Number) SpnPremio.getValue()).doubleValue();
        if (Double.isFinite(valorActual) && valorActual >= 0
                && texto.equals(formato.format(valorActual))) {
            return valorActual;
        }
        SpnPremio.commitEdit();
        double premio = ((Number) SpnPremio.getValue()).doubleValue();
        if (!Double.isFinite(premio) || premio < 0) {
            throw new ParseException("El premio debe ser un número finito mayor o igual a 0.", 0);
        }
        return premio;
    }

    private Torneo crearTorneoValidado() {
        String nombre = TxtNombre.getText().trim();
        if (nombre.isEmpty()) {
            throw new IllegalArgumentException("Introduce el nombre del torneo.");
        }
        Juego juego = (Juego) CmbJuego.getSelectedItem();
        if (juego == null) {
            throw new IllegalArgumentException("Selecciona un juego para el torneo.");
        }
        String fecha = TxtFecha.getText().trim();
        try {
            if (!fecha.matches("[0-9]{4}-[0-9]{2}-[0-9]{2}")) {
                throw new DateTimeParseException("Formato incorrecto", fecha, 0);
            }
            LocalDate.parse(fecha);
        } catch (DateTimeParseException ex) {
            throw new IllegalArgumentException("Introduce una fecha real con formato AAAA-MM-DD.");
        }
        double premio;
        try {
            premio = leerPremio();
        } catch (ParseException ex) {
            throw new IllegalArgumentException("El premio debe ser un número finito mayor o igual a 0.");
        }
        return new Torneo(idOriginal, nombre, juego.getId(), fecha, premio, ChkOnline.isSelected());
    }

    private void mostrarError(String mensaje) {
        JOptionPane.showMessageDialog(this, mensaje, "Gestión de torneos", JOptionPane.ERROR_MESSAGE);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        LblNombre = new javax.swing.JLabel();
        TxtNombre = new javax.swing.JTextField();
        LblJuego = new javax.swing.JLabel();
        CmbJuego = new javax.swing.JComboBox<>();
        LblFecha = new javax.swing.JLabel();
        TxtFecha = new javax.swing.JTextField();
        LblPremio = new javax.swing.JLabel();
        SpnPremio = new javax.swing.JSpinner();
        ChkOnline = new javax.swing.JCheckBox();
        SeparadorBotones = new javax.swing.JSeparator();
        BtnCancelar = new javax.swing.JButton();
        BtnGuardar = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Gestión de torneos");
        setModal(true);
        setResizable(false);

        LblNombre.setLabelFor(TxtNombre);
        LblNombre.setText("Nombre:");
        LblJuego.setLabelFor(CmbJuego);
        LblJuego.setText("Juego:");
        LblFecha.setLabelFor(TxtFecha);
        LblFecha.setText("Fecha (AAAA-MM-DD):");
        LblPremio.setLabelFor(SpnPremio);
        LblPremio.setText("Premio (€):");
        SpnPremio.setModel(new javax.swing.SpinnerNumberModel(0.0, 0.0, null, 1.0));
        SpnPremio.setEditor(new javax.swing.JSpinner.NumberEditor(SpnPremio, "0.00"));
        ChkOnline.setText("Torneo online");
        BtnCancelar.setText("Cancelar");
        BtnCancelar.addActionListener(this::BtnCancelarActionPerformed);
        BtnGuardar.setText("Guardar");
        BtnGuardar.addActionListener(this::BtnGuardarActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(LblNombre)
                    .addComponent(TxtNombre, javax.swing.GroupLayout.DEFAULT_SIZE, 380, Short.MAX_VALUE)
                    .addComponent(LblJuego)
                    .addComponent(CmbJuego, 0, 380, Short.MAX_VALUE)
                    .addComponent(LblFecha)
                    .addComponent(TxtFecha, javax.swing.GroupLayout.DEFAULT_SIZE, 380, Short.MAX_VALUE)
                    .addComponent(LblPremio)
                    .addComponent(SpnPremio, javax.swing.GroupLayout.DEFAULT_SIZE, 380, Short.MAX_VALUE)
                    .addComponent(ChkOnline)
                    .addComponent(SeparadorBotones)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addComponent(BtnCancelar)
                        .addGap(8, 8, 8)
                        .addComponent(BtnGuardar)))
                .addGap(20, 20, 20))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addComponent(LblNombre)
                .addGap(6, 6, 6)
                .addComponent(TxtNombre, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(14, 14, 14)
                .addComponent(LblJuego)
                .addGap(6, 6, 6)
                .addComponent(CmbJuego, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(14, 14, 14)
                .addComponent(LblFecha)
                .addGap(6, 6, 6)
                .addComponent(TxtFecha, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(14, 14, 14)
                .addComponent(LblPremio)
                .addGap(6, 6, 6)
                .addComponent(SpnPremio, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(14, 14, 14)
                .addComponent(ChkOnline)
                .addGap(16, 16, 16)
                .addComponent(SeparadorBotones, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(12, 12, 12)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(BtnCancelar)
                    .addComponent(BtnGuardar))
                .addGap(20, 20, 20))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void BtnGuardarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnGuardarActionPerformed
        Torneo nuevo;
        try {
            nuevo = crearTorneoValidado();
        } catch (IllegalArgumentException ex) {
            mostrarError(ex.getMessage());
            return;
        }
        try {
            if (edicion) {
                if (!torneoDAO.actualizar(nuevo)) {
                    mostrarError("No se pudo actualizar el torneo. Comprueba los datos e inténtalo de nuevo.");
                    return;
                }
            } else {
                int id = torneoDAO.insertar(nuevo);
                if (id <= 0) {
                    mostrarError("No se pudo guardar el torneo. Comprueba los datos e inténtalo de nuevo.");
                    return;
                }
                nuevo.setId(id);
            }
            torneoGuardado = nuevo;
            guardado = true;
            dispose();
        } catch (RuntimeException ex) {
            mostrarError("No se pudo guardar el torneo. Comprueba la conexión e inténtalo de nuevo.");
        }
    }//GEN-LAST:event_BtnGuardarActionPerformed

    private void BtnCancelarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnCancelarActionPerformed
        dispose();
    }//GEN-LAST:event_BtnCancelarActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton BtnCancelar;
    private javax.swing.JButton BtnGuardar;
    private javax.swing.JComboBox<es.izquierdofp.tourneymanager.modelo.Juego> CmbJuego;
    private javax.swing.JCheckBox ChkOnline;
    private javax.swing.JLabel LblFecha;
    private javax.swing.JLabel LblJuego;
    private javax.swing.JLabel LblNombre;
    private javax.swing.JLabel LblPremio;
    private javax.swing.JSeparator SeparadorBotones;
    private javax.swing.JSpinner SpnPremio;
    private javax.swing.JTextField TxtFecha;
    private javax.swing.JTextField TxtNombre;
    // End of variables declaration//GEN-END:variables
}
