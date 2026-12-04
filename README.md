# 4 en raya cliente-servidor en Java (TCP)

Juego de **4 en raya por consola** con arquitectura **cliente-servidor sobre sockets TCP**.
El jugador se conecta desde el cliente y juega contra el servidor, que controla toda la lógica de la partida.

> Proyecto del módulo de Programación de Servicios y Procesos (DAM).

## Cómo funciona

- **Servidor** ([`Servidor4EnRaya.java`](src/main/java/org/example/Servidor4EnRaya.java)): guarda el tablero (6 × 8), valida las jugadas, hace la jugada del servidor, detecta la victoria en horizontal, vertical y en las dos diagonales y lleva el marcador entre partidas.
- **Cliente** ([`Cliente4EnRaya.java`](src/main/java/org/example/Cliente4EnRaya.java)): muestra el tablero, pide la columna al jugador y pregunta si quiere jugar otra partida.
- **Protocolo de mensajes propio** sobre TCP:

| Mensaje del servidor | Significado |
|---|---|
| `NUEVA` | Empieza una partida nueva |
| `TURNO` | Le toca al jugador: el cliente responde con una columna (0-7) |
| `GANASTE` / `PERDISTE` | Fin de la partida |
| `MARCADOR v d` | Victorias y derrotas acumuladas |
| `OTRA` | Pregunta si se juega otra partida (`SI` / `NO`) |

Documentación completa en [`docs/Documentacion_4_en_raya.pdf`](docs/Documentacion_4_en_raya.pdf).

## Cómo ejecutarlo

Requisitos: JDK 21.

```bash
javac -d out src/main/java/org/example/*.java
# Terminal 1
java -cp out Servidor4EnRaya
# Terminal 2
java -cp out Cliente4EnRaya
```

También se puede abrir como proyecto Maven en IntelliJ IDEA y ejecutar primero el servidor y después el cliente.

## Mejoras posibles

- Que el servidor atienda varias partidas a la vez con un hilo por cliente.
- Una jugada del servidor más inteligente (ahora elige una columna libre al azar).
- Control de errores si el cliente envía una columna que no es un número.

## Tecnologías

Java 21 · Sockets TCP (`ServerSocket`, `Socket`) · Maven
