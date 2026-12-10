import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.Socket;
import java.util.Scanner;

/**
 * LEGO NETWORK CITY · Developer Lab · PSP02 · Quiz Brick (guía B3, ejercicio 4 · inicio)
 * CLIENTE: ahora sin plantilla paso a paso. Lee el protocolo en QuizServidor y prográmalo tú.
 *   1) S->C pregunta   2) C->S respuesta (pídela por teclado)   3) S->C veredicto
 * El servidor ya está hecho y atiende a clientes uno detrás de otro: puedes ejecutar tu cliente varias veces.
 */
public class QuizCliente {

    static final String HOST = "localhost";
    static final int PUERTO = 6200;

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        try (Socket socket = new Socket(HOST, PUERTO);
             DataInputStream entrada = new DataInputStream(socket.getInputStream());
             DataOutputStream salida = new DataOutputStream(socket.getOutputStream())) {
            socket.setSoTimeout(10000);
            String pregunta = entrada.readUTF();
            System.out.println("[Servo pregunta] " + pregunta);
            System.out.print("Tu respuesta: ");
            String respuesta = teclado.nextLine();
            salida.writeUTF(respuesta);
            String veredicto = entrada.readUTF();
            System.out.println("[Servo responde] " + veredicto);
        } catch (IOException e) {
            System.out.println("[Clío] ERROR: " + e);
        }
    }
}
