package es.izquierdofp.tourneymanager.vista;

import es.izquierdofp.tourneymanager.datos.JuegoDAO;
import es.izquierdofp.tourneymanager.datos.JugadorDAO;
import es.izquierdofp.tourneymanager.datos.RolDAO;
import es.izquierdofp.tourneymanager.datos.TorneoDAO;
import es.izquierdofp.tourneymanager.modelo.Juego;
import es.izquierdofp.tourneymanager.modelo.Rol;
import javax.swing.DefaultListCellRenderer;
import javax.swing.DefaultListModel;
import javax.swing.JOptionPane;

public class DialogoCatalogos extends javax.swing.JDialog {

    private final JuegoDAO juegoDAO = new JuegoDAO();
    private final RolDAO rolDAO = new RolDAO();
    private final DefaultListModel<Juego> modeloJuegos = new DefaultListModel<>();
    private final DefaultListModel<Rol> modeloRoles = new DefaultListModel<>();

    public DialogoCatalogos(java.awt.Frame parent, boolean modal) {
        super(parent, modal);
        initComponents();
        configurarListas();
        cargarJuegos();
        cargarRoles();
        getRootPane().registerKeyboardAction(this::BtnCerrarActionPerformed,
                javax.swing.KeyStroke.getKeyStroke(java.awt.event.KeyEvent.VK_ESCAPE, 0),
                javax.swing.JComponent.WHEN_IN_FOCUSED_WINDOW);
        setLocationRelativeTo(parent);
    }

    private void configurarListas() {
        ListaJuegos.setModel(modeloJuegos);
        ListaRoles.setModel(modeloRoles);
        DefaultListCellRenderer renderizador = new DefaultListCellRenderer() {
            @Override
            public java.awt.Component getListCellRendererComponent(javax.swing.JList<?> lista,
                    Object valor, int indice, boolean seleccionado, boolean foco) {
                super.getListCellRendererComponent(lista, valor, indice, seleccionado, foco);
                if (valor instanceof Juego juego) {
                    setText(juego.getNombre());
                } else if (valor instanceof Rol rol) {
                    setText(rol.getNombre());
                } else {
                    setText("");
                }
                return this;
            }
        };
        ListaJuegos.setCellRenderer(renderizador);
        ListaRoles.setCellRenderer(renderizador);
    }

    private void cargarJuegos() {
        modeloJuegos.clear();
        for (Juego juego : juegoDAO.listar()) {
            modeloJuegos.addElement(juego);
        }
    }

    private void cargarRoles() {
        modeloRoles.clear();
        for (Rol rol : rolDAO.listar()) {
            modeloRoles.addElement(rol);
        }
    }

    private String validarNombre(String nombre) {
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre no puede estar vacío.");
        }
        return nombre.trim();
    }

    private Juego guardarJuego(String nombre, int id) {
        nombre = validarNombre(nombre);
        for (Juego existente : juegoDAO.listar()) {
            if (existente.getId() != id && nombre.equalsIgnoreCase(existente.getNombre().trim())) {
                throw new IllegalArgumentException("Ya existe un juego con ese nombre.");
            }
        }
        Juego juego = new Juego(id, nombre);
        if (id == 0) {
            int nuevoId = juegoDAO.insertar(juego);
            if (nuevoId <= 0) {
                throw new IllegalStateException("No se pudo añadir el juego. Comprueba los datos e inténtalo de nuevo.");
            }
            juego.setId(nuevoId);
        } else if (!juegoDAO.actualizar(juego)) {
            throw new IllegalStateException("No se pudo renombrar el juego. Puede que ya no exista.");
        }
        cargarJuegos();
        for (int indice = 0; indice < modeloJuegos.size(); indice++) {
            if (modeloJuegos.get(indice).getId() == juego.getId()) {
                ListaJuegos.setSelectedIndex(indice);
                ListaJuegos.ensureIndexIsVisible(indice);
                break;
            }
        }
        return juego;
    }

    private Rol guardarRol(String nombre, int id) {
        nombre = validarNombre(nombre);
        for (Rol existente : rolDAO.listar()) {
            if (existente.getId() != id && nombre.equalsIgnoreCase(existente.getNombre().trim())) {
                throw new IllegalArgumentException("Ya existe un rol con ese nombre.");
            }
        }
        Rol rol = new Rol(id, nombre);
        if (id == 0) {
            int nuevoId = rolDAO.insertar(rol);
            if (nuevoId <= 0) {
                throw new IllegalStateException("No se pudo añadir el rol. Comprueba los datos e inténtalo de nuevo.");
            }
            rol.setId(nuevoId);
        } else if (!rolDAO.actualizar(rol)) {
            throw new IllegalStateException("No se pudo renombrar el rol. Puede que ya no exista.");
        }
        cargarRoles();
        for (int indice = 0; indice < modeloRoles.size(); indice++) {
            if (modeloRoles.get(indice).getId() == rol.getId()) {
                ListaRoles.setSelectedIndex(indice);
                ListaRoles.ensureIndexIsVisible(indice);
                break;
            }
        }
        return rol;
    }

    private void gestionarNombre(boolean esJuego, boolean editar) {
        Juego juego = ListaJuegos.getSelectedValue();
        Rol rol = ListaRoles.getSelectedValue();
        if (editar && (esJuego ? juego == null : rol == null)) {
            JOptionPane.showMessageDialog(this, esJuego ? "Selecciona un juego." : "Selecciona un rol.",
                    "Gestión de catálogos", JOptionPane.WARNING_MESSAGE);
            return;
        }
        String actual = editar ? (esJuego ? juego.getNombre() : rol.getNombre()) : "";
        String titulo = (editar ? "Renombrar " : "Añadir ") + (esJuego ? "juego" : "rol");
        String entrada = (String) JOptionPane.showInputDialog(this, "Nombre:", titulo,
                JOptionPane.QUESTION_MESSAGE, null, null, actual);
        if (entrada == null) {
            return;
        }
        try {
            if (esJuego) {
                guardarJuego(entrada, editar ? juego.getId() : 0);
            } else {
                guardarRol(entrada, editar ? rol.getId() : 0);
            }
        } catch (IllegalArgumentException | IllegalStateException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Gestión de catálogos", JOptionPane.ERROR_MESSAGE);
        } catch (RuntimeException ex) {
            JOptionPane.showMessageDialog(this, "No se pudo guardar el cambio. Inténtalo de nuevo.",
                    "Gestión de catálogos", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void eliminarJuego(int id) {
        for (es.izquierdofp.tourneymanager.modelo.Torneo torneo : new TorneoDAO().listar()) {
            if (torneo.getJuegoId() == id) {
                throw new IllegalArgumentException("No se puede eliminar el juego porque está utilizado por un torneo.");
            }
        }
        if (!juegoDAO.eliminar(id)) {
            throw new IllegalStateException("No se pudo eliminar el juego. Puede que ya no exista o esté en uso.");
        }
        cargarJuegos();
    }

    private void eliminarRol(int id) {
        for (es.izquierdofp.tourneymanager.modelo.Jugador jugador : new JugadorDAO().listar()) {
            if (jugador.getRolId() == id) {
                throw new IllegalArgumentException("No se puede eliminar el rol porque está utilizado por un jugador.");
            }
        }
        if (!rolDAO.eliminar(id)) {
            throw new IllegalStateException("No se pudo eliminar el rol. Puede que ya no exista o esté en uso.");
        }
        cargarRoles();
    }

    private void gestionarEliminacion(boolean esJuego) {
        Juego juego = ListaJuegos.getSelectedValue();
        Rol rol = ListaRoles.getSelectedValue();
        if (esJuego ? juego == null : rol == null) {
            JOptionPane.showMessageDialog(this, esJuego ? "Selecciona un juego." : "Selecciona un rol.",
                    "Gestión de catálogos", JOptionPane.WARNING_MESSAGE);
            return;
        }
        String nombre = esJuego ? juego.getNombre() : rol.getNombre();
        int respuesta = JOptionPane.showConfirmDialog(this,
                "¿Quieres eliminar " + (esJuego ? "el juego" : "el rol") + " «" + nombre + "»?",
                "Confirmar eliminación", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);
        if (respuesta != JOptionPane.YES_OPTION) {
            return;
        }
        try {
            if (esJuego) {
                eliminarJuego(juego.getId());
            } else {
                eliminarRol(rol.getId());
            }
        } catch (IllegalArgumentException | IllegalStateException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Gestión de catálogos", JOptionPane.ERROR_MESSAGE);
        } catch (RuntimeException ex) {
            JOptionPane.showMessageDialog(this, "No se pudo eliminar el valor. Inténtalo de nuevo.",
                    "Gestión de catálogos", JOptionPane.ERROR_MESSAGE);
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        PanelJuegos = new javax.swing.JPanel();
        LblJuegos = new javax.swing.JLabel();
        ScrollJuegos = new javax.swing.JScrollPane();
        ListaJuegos = new javax.swing.JList<>();
        BtnAnadirJuego = new javax.swing.JButton();
        BtnRenombrarJuego = new javax.swing.JButton();
        BtnEliminarJuego = new javax.swing.JButton();
        PanelRoles = new javax.swing.JPanel();
        LblRoles = new javax.swing.JLabel();
        ScrollRoles = new javax.swing.JScrollPane();
        ListaRoles = new javax.swing.JList<>();
        BtnAnadirRol = new javax.swing.JButton();
        BtnRenombrarRol = new javax.swing.JButton();
        BtnEliminarRol = new javax.swing.JButton();

        SeparadorBotones = new javax.swing.JSeparator();
        BtnCerrar = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Gestión de catálogos");
        setModal(true);
        setResizable(false);

        LblJuegos.setText("Juegos");
        LblJuegos.setLabelFor(ListaJuegos);
        ListaJuegos.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        ListaJuegos.setVisibleRowCount(8);
        ScrollJuegos.setViewportView(ListaJuegos);
        BtnAnadirJuego.setText("Añadir");
        BtnAnadirJuego.addActionListener(this::BtnAnadirJuegoActionPerformed);
        BtnRenombrarJuego.setText("Renombrar");
        BtnRenombrarJuego.addActionListener(this::BtnRenombrarJuegoActionPerformed);
        BtnEliminarJuego.setText("Eliminar");
        BtnEliminarJuego.addActionListener(this::BtnEliminarJuegoActionPerformed);

        javax.swing.GroupLayout layoutJuegos = new javax.swing.GroupLayout(PanelJuegos);
        PanelJuegos.setLayout(layoutJuegos);
        layoutJuegos.setHorizontalGroup(
            layoutJuegos.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layoutJuegos.createSequentialGroup()
                .addGap(10, 10, 10)
                .addGroup(layoutJuegos.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(LblJuegos)
                    .addComponent(ScrollJuegos, javax.swing.GroupLayout.DEFAULT_SIZE, 260, Short.MAX_VALUE)
                    .addComponent(BtnAnadirJuego, javax.swing.GroupLayout.DEFAULT_SIZE, 260, Short.MAX_VALUE)
                    .addComponent(BtnRenombrarJuego, javax.swing.GroupLayout.DEFAULT_SIZE, 260, Short.MAX_VALUE)
                    .addComponent(BtnEliminarJuego, javax.swing.GroupLayout.DEFAULT_SIZE, 260, Short.MAX_VALUE))
                .addGap(10, 10, 10))
        );
        layoutJuegos.setVerticalGroup(
            layoutJuegos.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layoutJuegos.createSequentialGroup()
                .addGap(10, 10, 10)
                .addComponent(LblJuegos)
                .addGap(8, 8, 8)
                .addComponent(ScrollJuegos, javax.swing.GroupLayout.PREFERRED_SIZE, 160, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(8, 8, 8)
                .addComponent(BtnAnadirJuego)
                .addGap(6, 6, 6)
                .addComponent(BtnRenombrarJuego)
                .addGap(6, 6, 6)
                .addComponent(BtnEliminarJuego)
                .addGap(10, 10, 10))
        );
        LblRoles.setText("Roles");
        LblRoles.setLabelFor(ListaRoles);
        ListaRoles.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        ListaRoles.setVisibleRowCount(8);
        ScrollRoles.setViewportView(ListaRoles);
        BtnAnadirRol.setText("Añadir");
        BtnAnadirRol.addActionListener(this::BtnAnadirRolActionPerformed);
        BtnRenombrarRol.setText("Renombrar");
        BtnRenombrarRol.addActionListener(this::BtnRenombrarRolActionPerformed);
        BtnEliminarRol.setText("Eliminar");
        BtnEliminarRol.addActionListener(this::BtnEliminarRolActionPerformed);

        javax.swing.GroupLayout layoutRoles = new javax.swing.GroupLayout(PanelRoles);
        PanelRoles.setLayout(layoutRoles);
        layoutRoles.setHorizontalGroup(
            layoutRoles.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layoutRoles.createSequentialGroup()
                .addGap(10, 10, 10)
                .addGroup(layoutRoles.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(LblRoles)
                    .addComponent(ScrollRoles, javax.swing.GroupLayout.DEFAULT_SIZE, 260, Short.MAX_VALUE)
                    .addComponent(BtnAnadirRol, javax.swing.GroupLayout.DEFAULT_SIZE, 260, Short.MAX_VALUE)
                    .addComponent(BtnRenombrarRol, javax.swing.GroupLayout.DEFAULT_SIZE, 260, Short.MAX_VALUE)
                    .addComponent(BtnEliminarRol, javax.swing.GroupLayout.DEFAULT_SIZE, 260, Short.MAX_VALUE))
                .addGap(10, 10, 10))
        );
        layoutRoles.setVerticalGroup(
            layoutRoles.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layoutRoles.createSequentialGroup()
                .addGap(10, 10, 10)
                .addComponent(LblRoles)
                .addGap(8, 8, 8)
                .addComponent(ScrollRoles, javax.swing.GroupLayout.PREFERRED_SIZE, 160, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(8, 8, 8)
                .addComponent(BtnAnadirRol)
                .addGap(6, 6, 6)
                .addComponent(BtnRenombrarRol)
                .addGap(6, 6, 6)
                .addComponent(BtnEliminarRol)
                .addGap(10, 10, 10))
        );

        BtnCerrar.setText("Cerrar");
        BtnCerrar.addActionListener(this::BtnCerrarActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(PanelJuegos, javax.swing.GroupLayout.DEFAULT_SIZE, 280, Short.MAX_VALUE)
                        .addGap(16, 16, 16)
                        .addComponent(PanelRoles, javax.swing.GroupLayout.DEFAULT_SIZE, 280, Short.MAX_VALUE))
                    .addComponent(SeparadorBotones)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addComponent(BtnCerrar)))
                .addGap(16, 16, 16))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(PanelJuegos, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(PanelRoles, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(16, 16, 16)
                .addComponent(SeparadorBotones, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(12, 12, 12)
                .addComponent(BtnCerrar)
                .addGap(16, 16, 16))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void BtnAnadirJuegoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnAnadirJuegoActionPerformed
        gestionarNombre(true, false);
    }//GEN-LAST:event_BtnAnadirJuegoActionPerformed

    private void BtnRenombrarJuegoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnRenombrarJuegoActionPerformed
        gestionarNombre(true, true);
    }//GEN-LAST:event_BtnRenombrarJuegoActionPerformed

    private void BtnAnadirRolActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnAnadirRolActionPerformed
        gestionarNombre(false, false);
    }//GEN-LAST:event_BtnAnadirRolActionPerformed

    private void BtnRenombrarRolActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnRenombrarRolActionPerformed
        gestionarNombre(false, true);
    }//GEN-LAST:event_BtnRenombrarRolActionPerformed

    private void BtnCerrarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnCerrarActionPerformed
        dispose();
    }//GEN-LAST:event_BtnCerrarActionPerformed

    private void BtnEliminarJuegoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnEliminarJuegoActionPerformed
        gestionarEliminacion(true);
    }//GEN-LAST:event_BtnEliminarJuegoActionPerformed

    private void BtnEliminarRolActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnEliminarRolActionPerformed
        gestionarEliminacion(false);
    }//GEN-LAST:event_BtnEliminarRolActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel PanelJuegos;
    private javax.swing.JLabel LblJuegos;
    private javax.swing.JScrollPane ScrollJuegos;
    private javax.swing.JList<es.izquierdofp.tourneymanager.modelo.Juego> ListaJuegos;
    private javax.swing.JButton BtnAnadirJuego;
    private javax.swing.JButton BtnRenombrarJuego;
    private javax.swing.JButton BtnEliminarJuego;
    private javax.swing.JPanel PanelRoles;
    private javax.swing.JLabel LblRoles;
    private javax.swing.JScrollPane ScrollRoles;
    private javax.swing.JList<es.izquierdofp.tourneymanager.modelo.Rol> ListaRoles;
    private javax.swing.JButton BtnAnadirRol;
    private javax.swing.JButton BtnRenombrarRol;
    private javax.swing.JButton BtnEliminarRol;

    private javax.swing.JSeparator SeparadorBotones;
    private javax.swing.JButton BtnCerrar;
    // End of variables declaration//GEN-END:variables
}
