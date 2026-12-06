package videojuego;

import java.awt.Rectangle;
import java.awt.Image;
import java.net.URL;
import javax.swing.ImageIcon;

/**
 * Datos y operaciones comunes de los personajes del juego.
 * PanelJuego conserva el dibujo de los personajes.
 */
public abstract class Personaje {

    /** Coordenada horizontal de la esquina superior izquierda del personaje. */
    private int x;
    /** Coordenada vertical de la esquina superior izquierda del personaje. */
    private int y;
    /** Anchura del personaje en píxeles. */
    private final int ancho;
    /** Altura del personaje en píxeles. */
    private final int alto;
    /** Número de píxeles que avanza el personaje en cada movimiento. */
    protected final int velocidad;
    /** Imagen del personaje ya escalada a sus dimensiones; puede ser nula. */
    private final Image imagen;

    /**
     * Crea un personaje y carga su imagen desde los recursos de la aplicación.
     *
     * @param x posición horizontal inicial en píxeles
     * @param y posición vertical inicial en píxeles
     * @param ancho anchura del personaje en píxeles
     * @param alto altura del personaje en píxeles
     * @param velocidad desplazamiento aplicado en cada movimiento
     * @param rutaImagen ruta del recurso de imagen dentro del classpath
     */
    protected Personaje(int x, int y, int ancho, int alto,
            int velocidad, String rutaImagen) {
        this.x = x;
        this.y = y;
        this.ancho = ancho;
        this.alto = alto;
        this.velocidad = velocidad;

        URL recurso = Personaje.class.getResource(rutaImagen);
        if (recurso == null) {
            imagen = null;
        } else {
            ImageIcon icono = new ImageIcon(recurso);
            imagen = icono.getImage().getScaledInstance(
                    ancho, alto, Image.SCALE_SMOOTH);
        }
    }

    /**
     * Obtiene la coordenada horizontal del personaje.
     *
     * @return posición horizontal en píxeles
     */
    public int getX() {
        return x;
    }

    /**
     * Obtiene la coordenada vertical del personaje.
     *
     * @return posición vertical en píxeles
     */
    public int getY() {
        return y;
    }

    /**
     * Obtiene la anchura del personaje.
     *
     * @return anchura en píxeles
     */
    public int getAncho() {
        return ancho;
    }

    /**
     * Obtiene la altura del personaje.
     *
     * @return altura en píxeles
     */
    public int getAlto() {
        return alto;
    }

    /**
     * Obtiene la imagen escalada del personaje.
     *
     * @return imagen del personaje, o {@code null} si no se encontró el recurso
     */
    public Image getImagen() {
        return imagen;
    }

    /**
     * Sitúa el personaje en las coordenadas indicadas.
     *
     * @param x nueva posición horizontal en píxeles
     * @param y nueva posición vertical en píxeles
     */
    public void setPosicion(int x, int y) {
        this.x = x;
        this.y = y;
    }

    /**
     * Desplaza el personaje respecto a su posición actual.
     *
     * @param dx desplazamiento horizontal en píxeles
     * @param dy desplazamiento vertical en píxeles
     */
    public void mover(int dx, int dy) {
        x += dx;
        y += dy;
    }

    /**
     * Crea el rectángulo que delimita al personaje para comprobar colisiones.
     *
     * @return límites del personaje en su posición actual
     */
    public Rectangle getBounds() {
        return new Rectangle(x, y, ancho, alto);
    }

    /**
     * Comprueba si los límites de este personaje se cruzan con los de otro.
     *
     * @param otro personaje con el que se comprueba la colisión
     * @return {@code true} si los rectángulos se intersecan
     */
    public boolean colisionaCon(Personaje otro) {
        return getBounds().intersects(otro.getBounds());
    }
}
