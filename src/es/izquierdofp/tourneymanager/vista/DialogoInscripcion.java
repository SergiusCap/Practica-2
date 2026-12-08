package es.izquierdofp.tourneymanager.vista;

public class DialogoInscripcion extends javax.swing.JDialog {

    public DialogoInscripcion(java.awt.Frame parent, boolean modal) {
        super(parent, modal);
        initComponents();
        setLocationRelativeTo(parent);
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
        SpnPosicion.setModel(new javax.swing.SpinnerNumberModel(1, 1, null, 1));
        SpnPosicion.setEditor(new javax.swing.JSpinner.NumberEditor(SpnPosicion, "0"));
        ChkSinJugar.setSelected(true);
        ChkSinJugar.setText("Sin jugar");
        BtnCancelar.setText("Cancelar");
        BtnGuardar.setText("Guardar");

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
