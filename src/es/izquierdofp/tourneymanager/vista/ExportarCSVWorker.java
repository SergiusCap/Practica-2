package es.izquierdofp.tourneymanager.vista;

import java.awt.Component;
import java.io.BufferedWriter;
import java.io.File;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.util.concurrent.ExecutionException;
import javax.swing.JOptionPane;
import javax.swing.SwingWorker;
import javax.swing.table.TableModel;

public class ExportarCSVWorker extends SwingWorker<Void, Void> {

    private final String texto;
    private final File archivo;
    private final Component padre;

    public ExportarCSVWorker(TableModel modelo, File archivo, Component padre) {
        this.archivo = archivo;
        this.padre = padre;

        StringBuilder sb = new StringBuilder();
        for (int c = 0; c < modelo.getColumnCount(); c++) {
            if (c > 0) {
                sb.append(";");
            }
            sb.append(escaparCSV(modelo.getColumnName(c)));
        }
        sb.append("\n");
        for (int f = 0; f < modelo.getRowCount(); f++) {
            for (int c = 0; c < modelo.getColumnCount(); c++) {
                if (c > 0) {
                    sb.append(";");
                }
                Object valor = modelo.getValueAt(f, c);
                sb.append(escaparCSV(valor));
            }
            sb.append("\n");
        }
        this.texto = sb.toString();
    }

    @Override
    protected Void doInBackground() throws Exception {
        try (BufferedWriter escritor = Files.newBufferedWriter(archivo.toPath(), StandardCharsets.UTF_8)) {
            escritor.write(texto);
        }
        return null;
    }

    private static String escaparCSV(Object valor) {
        String texto = valor == null ? "" : valor.toString();
        if (texto.contains(";") || texto.contains("\"")
                || texto.contains("\n") || texto.contains("\r")) {
            return "\"" + texto.replace("\"", "\"\"") + "\"";
        }
        return texto;
    }

    @Override
    protected void done() {
        try {
            get();
            JOptionPane.showMessageDialog(padre, "Exportado a " + archivo.getAbsolutePath(),
                    "Exportar CSV", JOptionPane.INFORMATION_MESSAGE);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            JOptionPane.showMessageDialog(padre, "Se ha interrumpido la exportación.",
                    "Exportar CSV", JOptionPane.ERROR_MESSAGE);
        } catch (ExecutionException e) {
            Throwable causa = e.getCause();
            String mensaje = causa == null ? e.getMessage() : causa.getMessage();
            JOptionPane.showMessageDialog(padre, "Error al exportar: " + mensaje,
                    "Exportar CSV", JOptionPane.ERROR_MESSAGE);
        }
    }
}
