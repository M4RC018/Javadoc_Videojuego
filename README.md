# Videojuego

Videojuego de plataformas sencillo desarrollado en Java con Swing. El jugador
puede moverse y saltar por el escenario, recoger una moneda, evitar al enemigo
y llegar a la puerta de salida.

## Controles

| Tecla | Acción |
| --- | --- |
| Flecha izquierda | Moverse a la izquierda |
| Flecha derecha | Moverse a la derecha |
| Espacio | Saltar |
| R | Reiniciar la partida |

El jugador comienza con tres vidas. Una colisión con el enemigo resta una vida;
la partida termina al perderlas todas. Si falta una imagen del personaje, el
juego dibuja una figura de reemplazo.

## Requisitos

- JDK 25
- Apache Maven

## Compilar y ejecutar

Desde la raíz del proyecto, compila con:

```shell
mvn package
```

Después, ejecuta el juego con:

```shell
java -cp target/VideoJuego-1.0-SNAPSHOT.jar videojuego.VideoJuego
```

También puedes abrir el proyecto como proyecto Maven en NetBeans y ejecutar la
clase `videojuego.VideoJuego`.

## Documentación Javadoc

La documentación HTML se genera en la carpeta `apidocs/`, en la raíz del
proyecto. Abre `apidocs/index.html` en un navegador para consultarla. El JAR de
Javadoc se genera junto al JAR del programa dentro de `target/`.

## Estructura

- `src/main/java/videojuego/`: clases del juego.
- `src/main/resources/imagenes/`: imágenes usadas como recursos.
- `pom.xml`: configuración de Maven y del plugin Javadoc.
- `apidocs/`: documentación HTML generada.
