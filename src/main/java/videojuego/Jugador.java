package videojuego;

/**
 * Personaje controlado por el usuario, con movimiento horizontal limitado
 * por los bordes del panel.
 */
public class Jugador extends Personaje {

    /**
     * Crea al jugador en la posición indicada con sus dimensiones y recursos.
     *
     * @param x posición horizontal inicial en píxeles
     * @param y posición vertical inicial en píxeles
     */
    public Jugador(int x, int y) {
        super(x, y, 32, 40, 4, "/imagenes/jugador.png");
    }

    /** Desplaza al jugador hacia la izquierda sin salir del panel. */
    public void moverIzquierda() {
        int nuevaX = Math.max(0, getX() - velocidad);
        mover(nuevaX - getX(), 0);
    }

    /**
     * Desplaza al jugador hacia la derecha y lo mantiene dentro del panel.
     *
     * @param anchoPanel anchura actual del panel en píxeles
     */
    public void moverDerecha(int anchoPanel) {
        int nuevaX = Math.min(getX() + velocidad, anchoPanel - getAncho());
        mover(nuevaX - getX(), 0);
    }
}
