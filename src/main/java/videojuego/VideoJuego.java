/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package videojuego;

import javax.swing.JFrame;
import javax.swing.SwingUtilities;
import javax.swing.JPanel;
import java.awt.Color;

/**
 * Punto de entrada de la aplicación y responsable de crear la ventana
 * principal del videojuego.
 */
public class VideoJuego {

    /** Crea el punto de entrada de la aplicación del videojuego. */
    public VideoJuego() {
    }

    /**
     * Inicia la interfaz gráfica en el hilo de eventos de Swing.
     *
     * @param args argumentos recibidos al ejecutar el programa; no se utilizan
     */
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame ventana = new JFrame ("Mi juego");
            ventana.setSize(800,450);
            
            ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            ventana.setLocationRelativeTo(null);
            ventana.setVisible(true);
            
            JPanel panel = new JPanel();
            panel.setBackground(new Color(135, 206, 235));
            ventana.setContentPane(new PanelJuego());;
        });
    }
}
