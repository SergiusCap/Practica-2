package es.izquierdofp.tourneymanager.vista;

import es.izquierdofp.tourneymanager.datos.RolDAO;
import es.izquierdofp.tourneymanager.modelo.Equipo;
import es.izquierdofp.tourneymanager.modelo.Jugador;
import es.izquierdofp.tourneymanager.modelo.Rol;

public class DialogoJugador extends javax.swing.JDialog {

    private final boolean edicion;
    private final int idOriginal;
    private final int equipoId;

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
    }

    private void cargarRoles() {
        javax.swing.DefaultListCellRenderer renderizador = new javax.swing.DefaultListCellRenderer();
        CmbRol.setRenderer((lista, rol, indice, seleccionado, foco) -> {
            javax.swing.JLabel etiqueta = (javax.swing.JLabel) renderizador
                    .getListCellRendererComponent(lista, rol, indice, seleccionado, foco);
            etiqueta.setText(rol == null ? "" : rol.getNombre());
            return etiqueta;
        });
        CmbRol.removeAllItems();
        for (Rol rol : new RolDAO().listar()) {
            CmbRol.addItem(rol);
        }
        CmbRol.setSelectedIndex(-1);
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
        BtnGuardar.setText("Guardar");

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
