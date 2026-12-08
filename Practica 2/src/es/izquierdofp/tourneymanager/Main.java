/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package es.izquierdofp.tourneymanager;

/**
 *
 * @author 2DAM
 */
public class Main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        es.izquierdofp.tourneymanager.datos.DatabaseManager.inicializar();
        es.izquierdofp.tourneymanager.datos.DatosdePrueba.cargarSiVacia();
        es.izquierdofp.tourneymanager.vista.VentanaPrincipal.main(args);
    }

}
