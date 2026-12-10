import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.EOFException;
import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.net.SocketTimeoutException;

/**
 * LEGO NETWORK CITY · Developer Lab · PSP02 · Chat Brick v0 (guía B3, ejercicio 2)
 * SERVIDOR: espera a un cliente, le envía un saludo, lee su respuesta y la escribe por consola.
 * Protocolo acordado:  1) Servo -> Clío: saludo (writeUTF)   2) Clío -> Servo: respuesta (writeUTF)
 * Lo completamos JUNTOS en directo (TODO 1 y 2). Después tú haces el cliente.
 */
public class ChatServidor {

    static final int PUERTO = 6000;
    static final int ESPERA_MAX_MS = 10000; // ninguna lectura espera más de 10 s: evita bloqueos indefinidos

    public static void main(String[] args) {
        try (ServerSocket servidor = new ServerSocket(PUERTO)) {
            System.out.println("[Servo] Esperando en el puerto " + PUERTO + "...");
            try (Socket cliente = servidor.accept();
                 DataOutputStream salida = new DataOutputStream(cliente.getOutputStream());
                 DataInputStream entrada = new DataInputStream(cliente.getInputStream())) {
                cliente.setSoTimeout(ESPERA_MAX_MS);
                System.out.println("[Servo] Conectado con " + cliente.getInetAddress().getHostAddress() + ":" + cliente.getPort());

                salida.writeUTF("Hola, soy Servo. ¿Quién eres?");
                String respuesta = entrada.readUTF();
                System.out.println("[Servo] Clío responde: " + respuesta);
            }
            System.out.println("[Servo] Conversación terminada. Socket y flujos cerrados.");
        } catch (SocketTimeoutException e) {
            System.out.println("[Servo] ERROR: nadie ha escrito en " + ESPERA_MAX_MS / 1000 + " s (" + e.getMessage() + "). ¿Estáis los dos leyendo?");
        } catch (EOFException e) {
            System.out.println("[Servo] ERROR: el cliente cerró la conexión sin enviar la respuesta (EOFException).");
        } catch (IOException e) {
            System.out.println("[Servo] ERROR: " + e);
        }
    }
}
