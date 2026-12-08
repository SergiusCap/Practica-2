package es.izquierdofp.tourneymanager.vista;

public class DialogoTorneo extends javax.swing.JDialog {

    public DialogoTorneo(java.awt.Frame parent, boolean modal) {
        super(parent, modal);
        initComponents();
        javax.swing.DefaultListCellRenderer renderizador = new javax.swing.DefaultListCellRenderer();
        CmbJuego.setRenderer((lista, juego, indice, seleccionado, foco) -> {
            javax.swing.JLabel etiqueta = (javax.swing.JLabel) renderizador
                    .getListCellRendererComponent(lista, juego, indice, seleccionado, foco);
            etiqueta.setText(juego == null ? "" : juego.getNombre());
            return etiqueta;
        });
        setLocationRelativeTo(parent);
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
        BtnGuardar.setText("Guardar");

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
