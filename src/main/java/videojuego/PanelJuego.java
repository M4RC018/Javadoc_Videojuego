/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package videojuego;

import javax.swing.JPanel;
import java.awt.Color;
import java.awt.Graphics;
import javax.swing.AbstractAction;
import javax.swing.KeyStroke;
import javax.swing.Timer;
import java.awt.event.ActionEvent;
import java.awt.Rectangle;

/**
 * Panel que contiene el escenario, procesa los controles y actualiza el
 * estado de la partida.
 */
public class PanelJuego extends JPanel{
    /** Personaje controlado por el jugador. */
    private final Jugador jugador = new Jugador(80, 0);
    /** Enemigo que patrulla el escenario. */
    private final Enemigo enemigo = new Enemigo(430, 0);
    /** Indica si se mantiene pulsada la tecla de movimiento a la izquierda. */
    private boolean izquierdaPulsada;
    /** Indica si se mantiene pulsada la tecla de movimiento a la derecha. */
    private boolean derechaPulsada;
    /** Temporizador que actualiza periódicamente el estado del juego. */
    private final Timer timer;
    /** Altura actual del salto del jugador respecto al suelo. */
    private double alturaSalto = 0;
    /** Velocidad vertical actual del jugador durante un salto. */
    private double velocidadVertical = 0;
    /** Indica si el jugador está apoyado en el suelo o en una plataforma. */
    private boolean enSuelo = true;
    /** Coordenada horizontal fija de la moneda del escenario. */
    private final int monedaX = 620;
    /** Indica si el jugador ya ha recogido la moneda. */
    private boolean monedaRecogida = false;
    /** Número de monedas recogidas durante la partida. */
    private int monedas = 0;
    /** Evita iniciar varios saltos mientras se mantiene pulsada la tecla. */
    private boolean saltoPulsado;
    /** Número de vidas restantes del jugador. */
    private int vidas = 3;
    /** Indica que la partida ha terminado por perder todas las vidas. */
    private boolean partidaTerminada = false;
    /** Indica que el jugador ha llegado a la salida del nivel. */
    private boolean partidaGanada = false;

    /** Configura los controles y pone en marcha la actualización del juego. */
    public PanelJuego(){
        setBackground(new Color(135,206,235));
        configurarTecla("pressed LEFT", "izquierdaOn", () -> izquierdaPulsada = true);
        configurarTecla("released LEFT", "izquierdaOff", () -> izquierdaPulsada = false);
        configurarTecla("pressed RIGHT", "derechaOn", () -> derechaPulsada = true);
        configurarTecla("released RIGHT", "derechaOff", () -> derechaPulsada = false);

        configurarTecla("pressed SPACE", "saltar", () -> {
            if (!saltoPulsado && enSuelo) {
                velocidadVertical = 12;
                enSuelo = false;
            }
            saltoPulsado = true;
        });

        configurarTecla("released SPACE", "soltarSalto", () -> {
            saltoPulsado = false;
        });

        configurarTecla("pressed R", "reiniciar", () -> reiniciarJuego());

        timer = new Timer(16, e -> actualizarJuego());
        timer.start();
    }

    /**
     * Asocia una pulsación o liberación de tecla con una acción del juego.
     *
     * @param tecla descripción de la tecla y del evento de teclado
     * @param nombre identificador de la acción dentro de los mapas de Swing
     * @param accion operación que se ejecutará cuando ocurra el evento
     */
    private void configurarTecla(String tecla, String nombre, Runnable accion) {
        getInputMap(WHEN_IN_FOCUSED_WINDOW)
                .put(KeyStroke.getKeyStroke(tecla), nombre);

        getActionMap().put(nombre, new AbstractAction() {
            /**
             * Ejecuta la acción asociada a esta tecla.
             *
             * @param e evento de acción generado por Swing
             */
            @Override
            public void actionPerformed(ActionEvent e) {
                accion.run();
            }
        });
    }

    /** Restablece el estado de la partida y vuelve a iniciar el temporizador. */
    private void reiniciarJuego() {
        jugador.setPosicion(80, getHeight() - 90);
        izquierdaPulsada = false;
        derechaPulsada = false;

        alturaSalto = 0;
        velocidadVertical = 0;
        enSuelo = true;
        saltoPulsado = false;

        monedaRecogida = false;
        monedas = 0;
        enemigo.reiniciar(430, getHeight() - 82);
        vidas = 3;
        partidaTerminada = false;
        partidaGanada = false;

        timer.start();
        repaint();
    }

    /**
     * Actualiza movimientos, salto, colisiones, vidas y condiciones de fin
     * de partida en cada ciclo del temporizador.
     */
    private void actualizarJuego() {
        if (izquierdaPulsada) {
            jugador.moverIzquierda();
        }

        if (derechaPulsada) {
            jugador.moverDerecha(getWidth());
        }

        enemigo.moverAutomaticamente(getWidth());

        // Si está apoyado en la plataforma elevada, comprueba que siga encima.
        boolean estaSobrePrimera = jugador.getX() + jugador.getAncho() > 250
                && jugador.getX() < 400;
        boolean estaSobreSegunda = jugador.getX() + jugador.getAncho() > 500
                && jugador.getX() < 630;
        boolean sigueSobrePlataforma = estaSobrePrimera || estaSobreSegunda;
        if (enSuelo && alturaSalto > 0 && !sigueSobrePlataforma) {
            enSuelo = false;
        }

        if (!enSuelo) {
            alturaSalto += velocidadVertical;
            velocidadVertical -= 0.55;

            if (alturaSalto <= 0) {
                alturaSalto = 0;
                velocidadVertical = 0;
                enSuelo = true;
            }
        }

        // Al bajar, aterriza si cruza la parte superior de la plataforma.
        if (!enSuelo && velocidadVertical < 0) {
            int jugadorY = getHeight() - 90 - (int) alturaSalto;
            int plataformaY = getHeight() - 160;

            boolean solapaHorizontalmente = estaSobrePrimera || estaSobreSegunda;
            boolean cruzaLaPlataforma = jugadorY < plataformaY && jugadorY + 40 >= plataformaY;

            if (solapaHorizontalmente && cruzaLaPlataforma) {
                alturaSalto = (getHeight() - 50) - plataformaY;
                velocidadVertical = 0;
                enSuelo = true;
            }
        }

        // Actualiza las cajas de colisión después de resolver el salto y el aterrizaje.
        jugador.setPosicion(jugador.getX(), getHeight() - 90 - (int) alturaSalto);
        enemigo.setPosicion(enemigo.getX(), getHeight() - 82);
        
        if(!monedaRecogida){
             Rectangle moneda = new Rectangle(monedaX, getHeight() - 80, 18, 18);
             
             if (jugador.getBounds().intersects(moneda)) {
             monedaRecogida = true;
             monedas++;
    }
        }
        if (vidas > 0 && jugador.colisionaCon(enemigo)) {
            vidas--;
            jugador.setPosicion(80, getHeight() - 90);
            alturaSalto = 0;
            velocidadVertical = 0;
            enSuelo = true;
            izquierdaPulsada = false;
            derechaPulsada = false;
            if (vidas == 0) {
                partidaTerminada = true;
                timer.stop();
            }
        }

        if (!partidaTerminada) {
            Rectangle puertaBounds =
                    new Rectangle(getWidth() - 70, getHeight() - 110, 45, 60);

            if (jugador.getBounds().intersects(puertaBounds)) {
                partidaGanada = true;
                timer.stop();
            }
        }

        repaint();
    }
    
    /**
     * Dibuja el escenario, los personajes y el estado actual de la partida.
     *
     * @param g contexto gráfico donde se representa el panel
     */
    @Override
    protected void paintComponent(Graphics g) {
        
        super.paintComponent(g);

        g.setColor(new Color(80, 180, 70));
        g.fillRect(0, getHeight() - 50, getWidth(), 50);

        int puertaX = getWidth() - 70;
        g.setColor(new Color(125, 70, 30));
        g.fillRect(puertaX, getHeight() - 110, 45, 60);
        g.setColor(Color.YELLOW);
        g.fillOval(puertaX + 32, getHeight() - 82, 6, 6);
        
        g.setColor(Color.BLACK);
        g.drawString("Monedas: " + monedas, 10, 20);
        g.drawString("Vidas: " + vidas, getWidth() - 90, 20);
        if (!monedaRecogida) {
            g.setColor(new Color(255, 200, 0));
            g.fillOval(monedaX, getHeight() - 80, 18, 18);
        }
        
        int jugadorY = getHeight() - 90 - (int) alturaSalto;
        if (jugador.getImagen() != null) {
            g.drawImage(jugador.getImagen(), jugador.getX(), jugadorY,
                    jugador.getAncho(), jugador.getAlto(), this);
        } else {
            g.setColor(new Color(220, 60, 50));
            g.fillRect(jugador.getX(), jugadorY,
                    jugador.getAncho(), jugador.getAlto());
        }
        
        int plataformaY = getHeight() -160;
        g.setColor(new Color(135, 85, 45));
        g.fillRect(250, plataformaY, 150, 15);
        g.setColor(new Color(80, 180, 70));
        g.fillRect(250, plataformaY, 150, 5);
        
        if (enemigo.getImagen() != null) {
            g.drawImage(enemigo.getImagen(), enemigo.getX(), enemigo.getY(),
                    enemigo.getAncho(), enemigo.getAlto(), this);
        } else {
            g.setColor(new Color(90, 75, 60));
            g.fillRoundRect(enemigo.getX(), getHeight() - 82,
                    enemigo.getAncho(), enemigo.getAlto(), 8, 8);
        }
        
        g.setColor(new Color(135, 85, 45));
        g.fillRect(500, plataformaY, 130, 15);

        g.setColor(new Color(80, 180, 70));
        g.fillRect(500, plataformaY, 130, 5);

        if (partidaTerminada) {
            g.setColor(Color.BLACK);
            g.drawString("FIN DEL JUEGO", getWidth() / 2 - 45, getHeight() / 2);
            g.drawString("Pulsa R para reiniciar", getWidth() / 2 - 65, getHeight() / 2 + 20);
        } else if (partidaGanada) {
            g.setColor(Color.BLACK);
            g.drawString("NIVEL COMPLETADO", getWidth() / 2 - 55, getHeight() / 2);
            g.drawString("Pulsa R para reiniciar", getWidth() / 2 - 65, getHeight() / 2 + 20);
        }
    }

}
