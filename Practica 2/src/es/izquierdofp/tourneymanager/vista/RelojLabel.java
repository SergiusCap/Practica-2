package es.izquierdofp.tourneymanager.vista;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import javax.swing.JLabel;
import javax.swing.Timer;

public class RelojLabel extends JLabel {

    public RelojLabel() {
        DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
        Timer timer = new Timer(1000, e -> setText(LocalDateTime.now().format(formato)));
        timer.setInitialDelay(0);
        timer.start();
    }
}