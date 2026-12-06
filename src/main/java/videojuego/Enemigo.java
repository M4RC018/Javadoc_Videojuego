package videojuego;

/**
 * Enemigo que patrulla horizontalmente entre el límite de su recorrido y
 * el borde derecho del panel.
 */
public class Enemigo extends Personaje {

    /** Desplazamiento horizontal actual; el signo indica la dirección. */
    private int dx = 2;

    /**
     * Crea al enemigo en la posición indicada con sus dimensiones y recursos.
     *
     * @param x posición horizontal inicial en píxeles
     * @param y posición vertical inicial en píxeles
     */
    public Enemigo(int x, int y) {
        super(x, y, 40, 32, 2, "/imagenes/enemigo.png");
    }

    /**
     * Avanza al enemigo y cambia su dirección al alcanzar los extremos
     * de su recorrido.
     *
     * @param anchoPanel anchura actual del panel en píxeles
     */
    public void moverAutomaticamente(int anchoPanel) {
        int nuevaX = getX() + dx;

        if (nuevaX <= 420) {
            nuevaX = 420;
            dx = 2;
        } else if (nuevaX + getAncho() >= anchoPanel) {
            nuevaX = anchoPanel - getAncho();
            dx = -2;
        }

        mover(nuevaX - getX(), 0);
    }

    /**
     * Devuelve al enemigo a una posición inicial y restablece su dirección.
     *
     * @param x nueva posición horizontal en píxeles
     * @param y nueva posición vertical en píxeles
     */
    public void reiniciar(int x, int y) {
        setPosicion(x, y);
        dx = 2;
    }
}
