package es.izquierdofp.tourneymanager.vista;

import es.izquierdofp.tourneymanager.datos.EquipoDAO;
import es.izquierdofp.tourneymanager.modelo.Equipo;
import java.awt.Graphics2D;
import java.awt.Insets;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.text.ParseException;
import javax.imageio.ImageIO;
import javax.swing.ImageIcon;
import javax.swing.JFileChooser;
import javax.swing.JFormattedTextField;
import javax.swing.JOptionPane;
import javax.swing.JSpinner;
import javax.swing.filechooser.FileNameExtensionFilter;

public class DialogoEquipo extends javax.swing.JDialog {

    private final EquipoDAO equipoDAO = new EquipoDAO();
    private final FileNameExtensionFilter filtroLogo =
            new FileNameExtensionFilter("Imágenes PNG o JPEG (*.png, *.jpg, *.jpeg)", "png", "jpg", "jpeg");
    private final boolean edicion;
    private final int idOriginal;
    private String rutaLogo;
    private boolean logoSeleccionado;
    private boolean guardado;
    private Equipo equipoGuardado;

    public DialogoEquipo(java.awt.Frame parent, boolean modal) {
        this(parent, modal, null);
    }

    public DialogoEquipo(java.awt.Frame parent, boolean modal, Equipo equipo) {
        super(parent, modal);
        edicion = equipo != null;
        idOriginal = edicion ? equipo.getId() : 0;
        initComponents();
        SelectorLogo.setFileFilter(filtroLogo);
        JFormattedTextField editor = ((JSpinner.NumberEditor) SpnFundacion.getEditor()).getTextField();
        editor.setFocusLostBehavior(JFormattedTextField.PERSIST);
        getRootPane().registerKeyboardAction(this::BtnCancelarActionPerformed,
                javax.swing.KeyStroke.getKeyStroke(java.awt.event.KeyEvent.VK_ESCAPE, 0),
                javax.swing.JComponent.WHEN_IN_FOCUSED_WINDOW);
        if (edicion) {
            TxtNombre.setText(equipo.getNombre());
            TxtCiudad.setText(equipo.getCiudad());
            SpnFundacion.setValue(equipo.getFundacion());
            rutaLogo = equipo.getLogo();
            if (rutaLogo != null && !rutaLogo.isBlank()) {
                try {
                    mostrarLogo(leerLogo(new File(rutaLogo)));
                } catch (IOException | SecurityException ex) {
                    LblLogo.setText("Logo no disponible");
                    LblLogo.setToolTipText("No se pudo cargar el logo guardado. Su ruta se conservará si no seleccionas otro.");
                }
            }
        }
        setLocationRelativeTo(parent);
    }

    public boolean isGuardado() {
        return guardado;
    }

    public Equipo getEquipoGuardado() {
        return equipoGuardado;
    }

    private int leerFundacion() throws ParseException {
        JFormattedTextField editor = ((JSpinner.NumberEditor) SpnFundacion.getEditor()).getTextField();
        String texto = editor.getText().trim();
        if (!texto.matches("[0-9]+")) {
            throw new ParseException("El año debe ser un número entero entre 1990 y 2100.", 0);
        }
        int fundacion;
        try {
            fundacion = Integer.parseInt(texto);
        } catch (NumberFormatException ex) {
            throw new ParseException("El año debe ser un número entero entre 1990 y 2100.", 0);
        }
        if (fundacion < 1990 || fundacion > 2100) {
            throw new ParseException("El año debe estar entre 1990 y 2100.", 0);
        }
        SpnFundacion.commitEdit();
        if (!(SpnFundacion.getValue() instanceof Integer valor) || valor != fundacion) {
            throw new ParseException("El año debe ser un número entero entre 1990 y 2100.", 0);
        }
        return fundacion;
    }

    private BufferedImage leerLogo(File archivo) throws IOException {
        if (archivo == null || !archivo.isFile() || !archivo.canRead() || !filtroLogo.accept(archivo)) {
            throw new IOException("Selecciona un archivo PNG, JPG o JPEG que se pueda leer.");
        }
        BufferedImage imagen = ImageIO.read(archivo);
        if (imagen == null) {
            throw new IOException("El archivo no contiene una imagen válida.");
        }
        return imagen;
    }

    private void mostrarLogo(BufferedImage imagen) {
        Insets borde = LblLogo.getInsets();
        int anchoDisponible = Math.max(1, LblLogo.getWidth() - borde.left - borde.right);
        int altoDisponible = Math.max(1, LblLogo.getHeight() - borde.top - borde.bottom);
        double proporcion = Math.min((double) anchoDisponible / imagen.getWidth(),
                (double) altoDisponible / imagen.getHeight());
        int ancho = Math.max(1, (int) Math.floor(imagen.getWidth() * proporcion));
        int alto = Math.max(1, (int) Math.floor(imagen.getHeight() * proporcion));
        BufferedImage escalada = new BufferedImage(ancho, alto, BufferedImage.TYPE_INT_ARGB);
        Graphics2D graficos = escalada.createGraphics();
        try {
            graficos.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BICUBIC);
            graficos.drawImage(imagen, 0, 0, ancho, alto, null);
        } finally {
            graficos.dispose();
        }
        LblLogo.setText("");
        LblLogo.setToolTipText(null);
        LblLogo.setIcon(new ImageIcon(escalada));
    }

    private void mostrarError(String mensaje) {
        JOptionPane.showMessageDialog(this, mensaje, "Gestión de equipos", JOptionPane.ERROR_MESSAGE);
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

        SelectorLogo.setAcceptAllFileFilterUsed(false);
        SelectorLogo.setDialogTitle("Seleccionar logo");
        SelectorLogo.setFileSelectionMode(javax.swing.JFileChooser.FILES_ONLY);
        SelectorLogo.setMultiSelectionEnabled(false);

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
        BtnSeleccionarLogo.addActionListener(this::BtnSeleccionarLogoActionPerformed);

        BtnCancelar.setText("Cancelar");
        BtnCancelar.addActionListener(this::BtnCancelarActionPerformed);

        BtnGuardar.setText("Guardar");
        BtnGuardar.addActionListener(this::BtnGuardarActionPerformed);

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

    private void BtnSeleccionarLogoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnSeleccionarLogoActionPerformed
        if (SelectorLogo.showOpenDialog(this) != JFileChooser.APPROVE_OPTION) {
            return;
        }
        File archivo = SelectorLogo.getSelectedFile();
        try {
            BufferedImage imagen = leerLogo(archivo);
            mostrarLogo(imagen);
            rutaLogo = archivo.getAbsolutePath();
            logoSeleccionado = true;
        } catch (IOException | SecurityException ex) {
            mostrarError("No se pudo cargar el logo. Selecciona una imagen PNG, JPG o JPEG válida y legible.");
        }
    }//GEN-LAST:event_BtnSeleccionarLogoActionPerformed

    private void BtnCancelarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnCancelarActionPerformed
        dispose();
    }//GEN-LAST:event_BtnCancelarActionPerformed

    private void BtnGuardarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnGuardarActionPerformed
        String nombre = TxtNombre.getText().trim();
        String ciudad = TxtCiudad.getText().trim();
        if (nombre.isEmpty()) {
            mostrarError("Introduce el nombre del equipo.");
            TxtNombre.requestFocusInWindow();
            return;
        }
        if (ciudad.isEmpty()) {
            mostrarError("Introduce la ciudad del equipo.");
            TxtCiudad.requestFocusInWindow();
            return;
        }
        int fundacion;
        try {
            fundacion = leerFundacion();
        } catch (ParseException ex) {
            mostrarError(ex.getMessage());
            SpnFundacion.requestFocusInWindow();
            return;
        }
        if (logoSeleccionado) {
            try {
                mostrarLogo(leerLogo(new File(rutaLogo)));
            } catch (IOException | SecurityException ex) {
                mostrarError("El logo seleccionado ya no es una imagen válida o no se puede leer. Selecciona otro logo.");
                return;
            }
        }
        try {
            for (Equipo existente : equipoDAO.listar()) {
                if ((!edicion || existente.getId() != idOriginal)
                        && existente.getNombre() != null
                        && nombre.equalsIgnoreCase(existente.getNombre().trim())) {
                    mostrarError("Ya existe un equipo con ese nombre.");
                    TxtNombre.requestFocusInWindow();
                    return;
                }
            }
            Equipo nuevo = new Equipo(idOriginal, nombre, ciudad, fundacion, rutaLogo);
            if (edicion) {
                if (!equipoDAO.actualizar(nuevo)) {
                    mostrarError("No se pudo actualizar el equipo. Comprueba los datos e inténtalo de nuevo.");
                    return;
                }
            } else {
                int id = equipoDAO.insertar(nuevo);
                if (id <= 0) {
                    mostrarError("No se pudo guardar el equipo. Comprueba los datos e inténtalo de nuevo.");
                    return;
                }
                nuevo.setId(id);
            }
            equipoGuardado = nuevo;
            guardado = true;
            dispose();
        } catch (RuntimeException ex) {
            mostrarError("No se pudo guardar el equipo. Comprueba la conexión e inténtalo de nuevo.");
        }
    }//GEN-LAST:event_BtnGuardarActionPerformed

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

