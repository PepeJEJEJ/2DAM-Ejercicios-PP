import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.EOFException;
import java.io.IOException;
import java.net.Socket;
import java.net.SocketTimeoutException;

/**
 * LEGO NETWORK CITY · Developer Lab · PSP02 · Chat Brick v0 (guía B3, ejercicio 2)
 * CLIENTE: TU TURNO. Se conecta, lee el saludo, contesta y termina.
 * Pista: mira el protocolo del servidor. Lo que él escribe, tú lo lees, en el mismo orden y con el mismo método.
 */
public class ChatCliente {

    static final String HOST = "localhost"; // por parejas: la IP privada del compañero que hace de servidor
    static final int PUERTO = 6000;
    static final int ESPERA_MAX_MS = 10000;

    public static void main(String[] args) {
        try (Socket socket = new Socket(HOST, PUERTO);
             DataInputStream entrada = new DataInputStream(socket.getInputStream());
             DataOutputStream salida = new DataOutputStream(socket.getOutputStream())) {
            socket.setSoTimeout(ESPERA_MAX_MS);
            System.out.println("[Clío] Conectada con " + HOST + ":" + PUERTO);

            String saludo = entrada.readUTF();
            System.out.println("[Clío] Servo dice: " + saludo);
            salida.writeUTF("Soy Clío");
            System.out.println("[Clío] Respuesta enviada.");
        } catch (SocketTimeoutException e) {
            System.out.println("[Clío] ERROR: el servidor no ha escrito nada en " + ESPERA_MAX_MS / 1000 + " s (" + e.getMessage() + ").");
        } catch (EOFException e) {
            System.out.println("[Clío] ERROR: el servidor cerró la conexión antes de enviar el saludo (EOFException).");
        } catch (IOException e) {
            System.out.println("[Clío] ERROR: " + e);
        }
    }
}
