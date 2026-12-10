import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

/**
 * LEGO NETWORK CITY · Developer Lab · PSP02 · Connect Brick
 * SERVIDOR: Servo abre la «puerta» 6000 y espera a UN cliente.
 * Orden de ejecución: primero este programa; después ConnectCliente, en otra terminal.
 */
public class ConnectServidor {

    static final int PUERTO = 6000;

    public static void main(String[] args) {
        // 1. new ServerSocket(PUERTO): el sistema operativo reserva el puerto para este programa
        //    (enlazar + escuchar). Si otro programa ya lo tiene -> BindException.
        try (ServerSocket servidor = new ServerSocket(PUERTO)) {
            System.out.println("[Servo] Escuchando en el puerto " + PUERTO + "...");

            // 2. accept() BLOQUEA: el programa se queda en esta línea hasta que llega un cliente.
            try (Socket cliente = servidor.accept()) {
                // 3. accept() devuelve un Socket: el extremo de ESTA conversación con ESTE cliente.
                System.out.println("[Servo] Cliente conectado desde "
                        + cliente.getInetAddress().getHostAddress() + ":" + cliente.getPort());
                System.out.println("[Servo] Mi extremo de la conexión: "
                        + cliente.getLocalAddress().getHostAddress() + ":" + cliente.getLocalPort());
            } // 4. Al salir del try se cierra el Socket del cliente...
        } catch (IOException e) { // ...y al salir de este, el ServerSocket (el puerto queda libre).
            System.out.println("[Servo] ERROR: " + e);
        }
        System.out.println("[Servo] Fin. Este servidor atiende a un solo cliente y termina.");
    }
}
