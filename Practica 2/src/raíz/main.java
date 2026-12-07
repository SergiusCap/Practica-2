/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package raíz;

/**
 *
 * @author 2DAM
 */
public class main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        datos.DatabaseManager.inicializar();
        datos.DatosdePrueba.cargarSiVacia();
        vista.VentanaPrincipal.main(args);
    }

}
