package es.izquierdofp.tourneymanager.vista;

public class DialogoEquipo extends javax.swing.JDialog {

    public DialogoEquipo(java.awt.Frame parent, boolean modal) {
        super(parent, modal);
        initComponents();
        setLocationRelativeTo(parent);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        SelectorLogo = new javax.swing.JFileChooser();
        LblNombre = new javax.swing.JLabel();
        TxtNombre = new javax.swing.JTextField();
        LblCiudad = new javax.swing.JLabel();
        TxtCiudad = new javax.swing.JTextField();
        LblFundacion = new javax.swing.JLabel();
        SpnFundacion = new javax.swing.JSpinner();
        LblLogo = new javax.swing.JLabel();
        BtnSeleccionarLogo = new javax.swing.JButton();
        SeparadorBotones = new javax.swing.JSeparator();
        BtnCancelar = new javax.swing.JButton();
        BtnGuardar = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Gestión de equipos");
        setModal(true);
        setResizable(false);

        LblNombre.setLabelFor(TxtNombre);
        LblNombre.setText("Nombre:");

        LblCiudad.setLabelFor(TxtCiudad);
        LblCiudad.setText("Ciudad:");

        LblFundacion.setLabelFor(SpnFundacion);
        LblFundacion.setText("Año de fundación:");

        SpnFundacion.setModel(new javax.swing.SpinnerNumberModel(2026, 1990, 2100, 1));
        SpnFundacion.setEditor(new javax.swing.JSpinner.NumberEditor(SpnFundacion, "0"));

        LblLogo.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        LblLogo.setText("Sin logo");
        LblLogo.setBorder(javax.swing.BorderFactory.createEtchedBorder());

        BtnSeleccionarLogo.setText("Seleccionar logo");

        BtnCancelar.setText("Cancelar");

        BtnGuardar.setText("Guardar");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(LblNombre)
                            .addComponent(TxtNombre, javax.swing.GroupLayout.DEFAULT_SIZE, 300, Short.MAX_VALUE)
                            .addComponent(LblCiudad)
                            .addComponent(TxtCiudad, javax.swing.GroupLayout.DEFAULT_SIZE, 300, Short.MAX_VALUE)
                            .addComponent(LblFundacion)
                            .addComponent(SpnFundacion, javax.swing.GroupLayout.DEFAULT_SIZE, 300, Short.MAX_VALUE))
                        .addGap(24, 24, 24)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                            .addComponent(LblLogo, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(BtnSeleccionarLogo, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addComponent(SeparadorBotones)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addComponent(BtnCancelar)
                        .addGap(8, 8, 8)
                        .addComponent(BtnGuardar)))
                .addGap(16, 16, 16))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(LblNombre)
                        .addGap(6, 6, 6)
                        .addComponent(TxtNombre, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(16, 16, 16)
                        .addComponent(LblCiudad)
                        .addGap(6, 6, 6)
                        .addComponent(TxtCiudad, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(16, 16, 16)
                        .addComponent(LblFundacion)
                        .addGap(6, 6, 6)
                        .addComponent(SpnFundacion, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(LblLogo, javax.swing.GroupLayout.PREFERRED_SIZE, 190, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(8, 8, 8)
                        .addComponent(BtnSeleccionarLogo)))
                .addGap(16, 16, 16)
                .addComponent(SeparadorBotones, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(12, 12, 12)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(BtnCancelar)
                    .addComponent(BtnGuardar))
                .addGap(16, 16, 16))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton BtnCancelar;
    private javax.swing.JButton BtnGuardar;
    private javax.swing.JButton BtnSeleccionarLogo;
    private javax.swing.JLabel LblCiudad;
    private javax.swing.JLabel LblFundacion;
    private javax.swing.JLabel LblLogo;
    private javax.swing.JLabel LblNombre;
    private javax.swing.JFileChooser SelectorLogo;
    private javax.swing.JSeparator SeparadorBotones;
    private javax.swing.JSpinner SpnFundacion;
    private javax.swing.JTextField TxtCiudad;
    private javax.swing.JTextField TxtNombre;
    // End of variables declaration//GEN-END:variables
}
