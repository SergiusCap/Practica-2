package es.izquierdofp.tourneymanager.vista;

import es.izquierdofp.tourneymanager.datos.EquipoDAO;
import es.izquierdofp.tourneymanager.datos.InscripcionDAO;
import es.izquierdofp.tourneymanager.datos.TorneoDAO;
import es.izquierdofp.tourneymanager.modelo.Equipo;
import es.izquierdofp.tourneymanager.modelo.Inscripcion;
import es.izquierdofp.tourneymanager.modelo.Torneo;
import java.text.ParseException;
import javax.swing.DefaultListCellRenderer;
import javax.swing.JFormattedTextField;
import javax.swing.JOptionPane;
import javax.swing.JSpinner;

public class DialogoInscripcion extends javax.swing.JDialog {

    private final InscripcionDAO inscripcionDAO = new InscripcionDAO();
    private final boolean edicion;
    private final int idOriginal;
    private boolean guardado;
    private Inscripcion inscripcionGuardada;

    public DialogoInscripcion(java.awt.Frame parent, boolean modal) {
        this(parent, modal, null);
    }

    public DialogoInscripcion(java.awt.Frame parent, boolean modal, Inscripcion inscripcion) {
        super(parent, modal);
        edicion = inscripcion != null;
        idOriginal = edicion ? inscripcion.getId() : 0;
        initComponents();
        cargarCatalogos();
        JFormattedTextField editor = ((JSpinner.NumberEditor) SpnPosicion.getEditor()).getTextField();
        editor.setFocusLostBehavior(JFormattedTextField.PERSIST);
        getRootPane().registerKeyboardAction(this::BtnCancelarActionPerformed,
                javax.swing.KeyStroke.getKeyStroke(java.awt.event.KeyEvent.VK_ESCAPE, 0),
                javax.swing.JComponent.WHEN_IN_FOCUSED_WINDOW);
        if (edicion) {
            for (int indice = 0; indice < CmbEquipo.getItemCount(); indice++) {
                if (CmbEquipo.getItemAt(indice).getId() == inscripcion.getEquipoId()) {
                    CmbEquipo.setSelectedIndex(indice);
                    break;
                }
            }
            for (int indice = 0; indice < CmbTorneo.getItemCount(); indice++) {
                if (CmbTorneo.getItemAt(indice).getId() == inscripcion.getTorneoId()) {
                    CmbTorneo.setSelectedIndex(indice);
                    break;
                }
            }
            ChkSinJugar.setSelected(inscripcion.getPosicion() == null);
            if (inscripcion.getPosicion() != null) {
                SpnPosicion.setValue(inscripcion.getPosicion());
            }
        }
        SpnPosicion.setEnabled(!ChkSinJugar.isSelected());
        setLocationRelativeTo(parent);
    }

    public boolean isGuardado() {
        return guardado;
    }

    public Inscripcion getInscripcionGuardada() {
        return inscripcionGuardada;
    }

    private void cargarCatalogos() {
        DefaultListCellRenderer renderer = new DefaultListCellRenderer() {
            @Override
            public java.awt.Component getListCellRendererComponent(javax.swing.JList<?> lista,
                    Object valor, int indice, boolean seleccionado, boolean tieneFoco) {
                super.getListCellRendererComponent(lista, valor, indice, seleccionado, tieneFoco);
                if (valor instanceof Equipo equipo) {
                    setText(equipo.getNombre());
                } else if (valor instanceof Torneo torneo) {
                    setText(torneo.getNombre());
                } else {
                    setText("");
                }
                return this;
            }
        };
        CmbEquipo.setRenderer(renderer);
        CmbTorneo.setRenderer(renderer);
        for (Equipo equipo : new EquipoDAO().listar()) {
            CmbEquipo.addItem(equipo);
        }
        for (Torneo torneo : new TorneoDAO().listar()) {
            CmbTorneo.addItem(torneo);
        }
        CmbEquipo.setSelectedIndex(-1);
        CmbTorneo.setSelectedIndex(-1);
    }

    private Integer leerPosicion() throws ParseException {
        JFormattedTextField editor = ((JSpinner.NumberEditor) SpnPosicion.getEditor()).getTextField();
        String texto = editor.getText().trim();
        if (!texto.matches("[0-9]+")) {
            throw new ParseException("La posición debe ser un número entero entre 1 y 16.", 0);
        }
        int posicion;
        try {
            posicion = Integer.parseInt(texto);
        } catch (NumberFormatException ex) {
            throw new ParseException("La posición debe ser un número entero entre 1 y 16.", 0);
        }
        if (posicion < 1 || posicion > 16) {
            throw new ParseException("La posición debe estar entre 1 y 16.", 0);
        }
        SpnPosicion.commitEdit();
        if (!(SpnPosicion.getValue() instanceof Integer valor) || valor != posicion) {
            throw new ParseException("La posición debe ser un número entero entre 1 y 16.", 0);
        }
        return posicion;
    }

    private Inscripcion crearInscripcionValidada() throws ParseException {
        if (!(CmbEquipo.getSelectedItem() instanceof Equipo equipo)) {
            throw new IllegalArgumentException("Selecciona un equipo.");
        }
        if (!(CmbTorneo.getSelectedItem() instanceof Torneo torneo)) {
            throw new IllegalArgumentException("Selecciona un torneo.");
        }
        Integer posicion = ChkSinJugar.isSelected() ? null : leerPosicion();
        int inscritos = 0;
        for (Inscripcion existente : inscripcionDAO.listarPorTorneo(torneo.getId())) {
            if (edicion && existente.getId() == idOriginal) {
                continue;
            }
            inscritos++;
            if (existente.getEquipoId() == equipo.getId()) {
                throw new IllegalArgumentException("El equipo ya está inscrito en este torneo.");
            }
            if (posicion != null && posicion.equals(existente.getPosicion())) {
                throw new IllegalArgumentException("Esa posición ya está ocupada en este torneo.");
            }
        }
        if (inscritos >= 16) {
            throw new IllegalArgumentException("El torneo ya tiene el máximo de 16 equipos inscritos.");
        }
        return new Inscripcion(idOriginal, equipo.getId(), torneo.getId(), posicion);
    }

    private void mostrarError(String mensaje) {
        JOptionPane.showMessageDialog(this, mensaje, "Gestión de inscripciones", JOptionPane.ERROR_MESSAGE);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        LblEquipo = new javax.swing.JLabel();
        CmbEquipo = new javax.swing.JComboBox<>();
        LblTorneo = new javax.swing.JLabel();
        CmbTorneo = new javax.swing.JComboBox<>();
        LblPosicion = new javax.swing.JLabel();
        SpnPosicion = new javax.swing.JSpinner();
        ChkSinJugar = new javax.swing.JCheckBox();
        SeparadorBotones = new javax.swing.JSeparator();
        BtnCancelar = new javax.swing.JButton();
        BtnGuardar = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Gestión de inscripciones");
        setModal(true);
        setResizable(false);

        LblEquipo.setLabelFor(CmbEquipo);
        LblEquipo.setText("Equipo:");
        LblTorneo.setLabelFor(CmbTorneo);
        LblTorneo.setText("Torneo:");
        LblPosicion.setLabelFor(SpnPosicion);
        LblPosicion.setText("Posición:");
        SpnPosicion.setModel(new javax.swing.SpinnerNumberModel(1, 1, 16, 1));
        SpnPosicion.setEditor(new javax.swing.JSpinner.NumberEditor(SpnPosicion, "0"));
        SpnPosicion.setEnabled(false);
        ChkSinJugar.setSelected(true);
        ChkSinJugar.setText("Sin jugar");
        ChkSinJugar.addActionListener(this::ChkSinJugarActionPerformed);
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
                    .addComponent(LblEquipo)
                    .addComponent(CmbEquipo, 0, 380, Short.MAX_VALUE)
                    .addComponent(LblTorneo)
                    .addComponent(CmbTorneo, 0, 380, Short.MAX_VALUE)
                    .addComponent(LblPosicion)
                    .addComponent(SpnPosicion, javax.swing.GroupLayout.DEFAULT_SIZE, 380, Short.MAX_VALUE)
                    .addComponent(ChkSinJugar)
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
                .addComponent(LblEquipo)
                .addGap(6, 6, 6)
                .addComponent(CmbEquipo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(14, 14, 14)
                .addComponent(LblTorneo)
                .addGap(6, 6, 6)
                .addComponent(CmbTorneo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(14, 14, 14)
                .addComponent(LblPosicion)
                .addGap(6, 6, 6)
                .addComponent(SpnPosicion, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(14, 14, 14)
                .addComponent(ChkSinJugar)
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

    private void ChkSinJugarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ChkSinJugarActionPerformed
        SpnPosicion.setEnabled(!ChkSinJugar.isSelected());
    }//GEN-LAST:event_ChkSinJugarActionPerformed

    private void BtnCancelarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnCancelarActionPerformed
        dispose();
    }//GEN-LAST:event_BtnCancelarActionPerformed

    private void BtnGuardarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnGuardarActionPerformed
        try {
            Inscripcion nueva = crearInscripcionValidada();
            if (edicion) {
                if (!inscripcionDAO.actualizar(nueva)) {
                    mostrarError("No se pudo actualizar la inscripción. Comprueba los datos e inténtalo de nuevo.");
                    return;
                }
            } else {
                int id = inscripcionDAO.insertar(nueva);
                if (id <= 0) {
                    mostrarError("No se pudo guardar la inscripción. Comprueba los datos e inténtalo de nuevo.");
                    return;
                }
                nueva.setId(id);
            }
            inscripcionGuardada = nueva;
            guardado = true;
            dispose();
        } catch (ParseException | IllegalArgumentException ex) {
            mostrarError(ex.getMessage());
        } catch (RuntimeException ex) {
            mostrarError("No se pudo guardar la inscripción. Comprueba la conexión e inténtalo de nuevo.");
        }
    }//GEN-LAST:event_BtnGuardarActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton BtnCancelar;
    private javax.swing.JButton BtnGuardar;
    private javax.swing.JComboBox<es.izquierdofp.tourneymanager.modelo.Equipo> CmbEquipo;
    private javax.swing.JComboBox<es.izquierdofp.tourneymanager.modelo.Torneo> CmbTorneo;
    private javax.swing.JCheckBox ChkSinJugar;
    private javax.swing.JLabel LblEquipo;
    private javax.swing.JLabel LblPosicion;
    private javax.swing.JLabel LblTorneo;
    private javax.swing.JSeparator SeparadorBotones;
    private javax.swing.JSpinner SpnPosicion;
    // End of variables declaration//GEN-END:variables
}
