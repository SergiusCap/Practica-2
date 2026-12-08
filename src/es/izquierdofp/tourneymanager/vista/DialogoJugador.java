package es.izquierdofp.tourneymanager.vista;

import es.izquierdofp.tourneymanager.datos.EquipoDAO;
import es.izquierdofp.tourneymanager.datos.JugadorDAO;
import es.izquierdofp.tourneymanager.datos.RolDAO;
import es.izquierdofp.tourneymanager.modelo.Equipo;
import es.izquierdofp.tourneymanager.modelo.Jugador;
import es.izquierdofp.tourneymanager.modelo.Rol;
import java.text.ParseException;
import javax.swing.JFormattedTextField;
import javax.swing.JOptionPane;
import javax.swing.JSpinner;

public class DialogoJugador extends javax.swing.JDialog {

    private final boolean edicion;
    private final int idOriginal;
    private final int equipoId;
    private final JugadorDAO jugadorDAO = new JugadorDAO();
    private boolean guardado;
    private Jugador jugadorGuardado;

    public DialogoJugador(java.awt.Frame parent, boolean modal) {
        this(parent, modal, null, null);
    }

    public DialogoJugador(java.awt.Frame parent, boolean modal, Equipo equipo) {
        this(parent, modal, equipo, null);
    }

    public DialogoJugador(java.awt.Frame parent, boolean modal, Equipo equipo, Jugador jugador) {
        super(parent, modal);
        if (jugador != null && (equipo == null || equipo.getId() != jugador.getEquipoId())) {
            dispose();
            throw new IllegalArgumentException("El jugador debe pertenecer al equipo seleccionado.");
        }
        edicion = jugador != null;
        idOriginal = edicion ? jugador.getId() : 0;
        equipoId = equipo == null ? 0 : equipo.getId();
        initComponents();
        cargarRoles();
        ((JSpinner.NumberEditor) SpnEdad.getEditor()).getTextField()
                .setFocusLostBehavior(JFormattedTextField.PERSIST);
        getRootPane().registerKeyboardAction(this::BtnCancelarActionPerformed,
                javax.swing.KeyStroke.getKeyStroke(java.awt.event.KeyEvent.VK_ESCAPE, 0),
                javax.swing.JComponent.WHEN_IN_FOCUSED_WINDOW);
        if (equipo != null) {
            LblNombreEquipo.setText(equipo.getNombre());
        }
        BtnGuardar.setEnabled(equipoId > 0);
        if (edicion) {
            TxtNick.setText(jugador.getNick());
            TxtNombre.setText(jugador.getNombre());
            SpnEdad.setValue(jugador.getEdad());
            for (int indice = 0; indice < CmbRol.getItemCount(); indice++) {
                if (CmbRol.getItemAt(indice).getId() == jugador.getRolId()) {
                    CmbRol.setSelectedIndex(indice);
                    break;
                }
            }
        }
        setLocationRelativeTo(parent);
        addWindowListener(new java.awt.event.WindowAdapter() {
            @Override
            public void windowActivated(java.awt.event.WindowEvent evt) {
                cargarRoles();
            }
        });
    }

    public boolean isGuardado() {
        return guardado;
    }

    public Jugador getJugadorGuardado() {
        return jugadorGuardado;
    }

    private int leerEdad() throws ParseException {
        JFormattedTextField editor = ((JSpinner.NumberEditor) SpnEdad.getEditor()).getTextField();
        String texto = editor.getText().trim();
        if (!texto.matches("[0-9]+")) {
            throw new ParseException("La edad debe ser un número entero entre 14 y 60 años.", 0);
        }
        int edad;
        try {
            edad = Integer.parseInt(texto);
        } catch (NumberFormatException ex) {
            throw new ParseException("La edad debe ser un número entero entre 14 y 60 años.", 0);
        }
        if (edad < 14 || edad > 60) {
            throw new ParseException("La edad debe estar entre 14 y 60 años.", 0);
        }
        SpnEdad.commitEdit();
        if (!(SpnEdad.getValue() instanceof Integer valor) || valor != edad) {
            throw new ParseException("La edad debe ser un número entero entre 14 y 60 años.", 0);
        }
        return edad;
    }

    private Jugador crearJugadorValidado() throws ParseException {
        if (equipoId <= 0 || new EquipoDAO().obtener(equipoId) == null) {
            throw new IllegalArgumentException("Selecciona un equipo válido antes de gestionar sus jugadores.");
        }
        String nick = TxtNick.getText().trim();
        String nombre = TxtNombre.getText().trim();
        if (nick.isEmpty()) {
            throw new IllegalArgumentException("Introduce el nick del jugador.");
        }
        if (nombre.isEmpty()) {
            throw new IllegalArgumentException("Introduce el nombre del jugador.");
        }
        if (!(CmbRol.getSelectedItem() instanceof Rol rol)) {
            throw new IllegalArgumentException("Selecciona un rol para el jugador.");
        }
        int edad = leerEdad();
        for (Jugador existente : jugadorDAO.listar()) {
            if ((!edicion || existente.getId() != idOriginal)
                    && existente.getNick() != null
                    && nick.equalsIgnoreCase(existente.getNick().trim())) {
                throw new IllegalArgumentException("Ya existe un jugador con ese nick.");
            }
        }
        int otrosJugadores = 0;
        for (Jugador existente : jugadorDAO.listarPorEquipo(equipoId)) {
            if (!edicion || existente.getId() != idOriginal) {
                otrosJugadores++;
            }
        }
        if (otrosJugadores >= 7) {
            throw new IllegalArgumentException("El equipo ya tiene el máximo de siete jugadores.");
        }
        return new Jugador(idOriginal, equipoId, rol.getId(), nick, nombre, edad);
    }

    private void mostrarError(String mensaje) {
        JOptionPane.showMessageDialog(this, mensaje, "Gestión de jugadores", JOptionPane.ERROR_MESSAGE);
    }

    private void cargarRoles() {
        javax.swing.DefaultListCellRenderer renderizador = new javax.swing.DefaultListCellRenderer();
        CmbRol.setRenderer((lista, rol, indice, seleccionado, foco) -> {
            javax.swing.JLabel etiqueta = (javax.swing.JLabel) renderizador
                    .getListCellRendererComponent(lista, rol, indice, seleccionado, foco);
            etiqueta.setText(rol == null ? "" : rol.getNombre());
            return etiqueta;
        });
        Rol seleccionado = (Rol) CmbRol.getSelectedItem();
        Integer idSeleccionado = seleccionado == null ? null : seleccionado.getId();
        CmbRol.removeAllItems();
        int indiceSeleccionado = -1;
        for (Rol rol : new RolDAO().listar()) {
            CmbRol.addItem(rol);
            if (idSeleccionado != null && rol.getId() == idSeleccionado) {
                indiceSeleccionado = CmbRol.getItemCount() - 1;
            }
        }
        CmbRol.setSelectedIndex(indiceSeleccionado);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        LblEquipo = new javax.swing.JLabel();
        LblNombreEquipo = new javax.swing.JLabel();
        LblNick = new javax.swing.JLabel();
        TxtNick = new javax.swing.JTextField();
        LblNombre = new javax.swing.JLabel();
        TxtNombre = new javax.swing.JTextField();
        LblRol = new javax.swing.JLabel();
        CmbRol = new javax.swing.JComboBox<>();
        LblEdad = new javax.swing.JLabel();
        SpnEdad = new javax.swing.JSpinner();

        SeparadorBotones = new javax.swing.JSeparator();
        BtnCancelar = new javax.swing.JButton();
        BtnGuardar = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Gestión de jugadores");
        setModal(true);
        setResizable(false);

        LblEquipo.setText("Equipo:");
        LblNombreEquipo.setText("Sin equipo");
        LblNick.setLabelFor(TxtNick);
        LblNick.setText("Nick:");
        LblNombre.setLabelFor(TxtNombre);
        LblNombre.setText("Nombre:");
        LblRol.setLabelFor(CmbRol);
        LblRol.setText("Rol:");
        LblEdad.setLabelFor(SpnEdad);
        LblEdad.setText("Edad:");

        SpnEdad.setModel(new javax.swing.SpinnerNumberModel(18, 14, 60, 1));
        SpnEdad.setEditor(new javax.swing.JSpinner.NumberEditor(SpnEdad, "0"));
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
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(LblEquipo)
                        .addGap(8, 8, 8)
                        .addComponent(LblNombreEquipo))
                    .addComponent(LblNick)
                    .addComponent(TxtNick, javax.swing.GroupLayout.DEFAULT_SIZE, 380, Short.MAX_VALUE)
                    .addComponent(LblNombre)
                    .addComponent(TxtNombre, javax.swing.GroupLayout.DEFAULT_SIZE, 380, Short.MAX_VALUE)
                    .addComponent(LblRol)
                    .addComponent(CmbRol, 0, 380, Short.MAX_VALUE)
                    .addComponent(LblEdad)
                    .addComponent(SpnEdad, javax.swing.GroupLayout.DEFAULT_SIZE, 380, Short.MAX_VALUE)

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
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(LblEquipo)
                    .addComponent(LblNombreEquipo))
                .addGap(20, 20, 20)
                .addComponent(LblNick)
                .addGap(6, 6, 6)
                .addComponent(TxtNick, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(14, 14, 14)
                .addComponent(LblNombre)
                .addGap(6, 6, 6)
                .addComponent(TxtNombre, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(14, 14, 14)
                .addComponent(LblRol)
                .addGap(6, 6, 6)
                .addComponent(CmbRol, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(14, 14, 14)
                .addComponent(LblEdad)
                .addGap(6, 6, 6)
                .addComponent(SpnEdad, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(14, 14, 14)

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
        try {
            Jugador nuevo = crearJugadorValidado();
            if (edicion) {
                if (!jugadorDAO.actualizar(nuevo)) {
                    mostrarError("No se pudo actualizar el jugador. Comprueba los datos e inténtalo de nuevo.");
                    return;
                }
            } else {
                int id = jugadorDAO.insertar(nuevo);
                if (id <= 0) {
                    mostrarError("No se pudo guardar el jugador. Comprueba los datos e inténtalo de nuevo.");
                    return;
                }
                nuevo.setId(id);
            }
            jugadorGuardado = nuevo;
            guardado = true;
            dispose();
        } catch (ParseException | IllegalArgumentException ex) {
            mostrarError(ex.getMessage());
        } catch (RuntimeException ex) {
            mostrarError("No se pudo guardar el jugador. Comprueba la conexión e inténtalo de nuevo.");
        }
    }//GEN-LAST:event_BtnGuardarActionPerformed

    private void BtnCancelarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnCancelarActionPerformed
        dispose();
    }//GEN-LAST:event_BtnCancelarActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel LblEquipo;
    private javax.swing.JLabel LblNombreEquipo;
    private javax.swing.JLabel LblNick;
    private javax.swing.JTextField TxtNick;
    private javax.swing.JLabel LblNombre;
    private javax.swing.JTextField TxtNombre;
    private javax.swing.JLabel LblRol;
    private javax.swing.JComboBox<es.izquierdofp.tourneymanager.modelo.Rol> CmbRol;
    private javax.swing.JLabel LblEdad;
    private javax.swing.JSpinner SpnEdad;

    private javax.swing.JSeparator SeparadorBotones;
    private javax.swing.JButton BtnCancelar;
    private javax.swing.JButton BtnGuardar;
    // End of variables declaration//GEN-END:variables
}
