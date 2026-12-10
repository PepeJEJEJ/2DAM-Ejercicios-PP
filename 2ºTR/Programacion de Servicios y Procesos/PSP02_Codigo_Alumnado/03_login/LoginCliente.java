import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.Socket;
import java.util.Scanner;

/**
 * LEGO NETWORK CITY · Developer Lab · PSP02 · Service Brick: acceso (guía B3, ejercicio 3)
 * CLIENTE: pide usuario y contraseña por teclado (sin tildes), los envía y muestra la respuesta.
 * Los datos se piden ANTES de conectar: así la conexión no queda abierta esperando al teclado.
 */
public class LoginCliente {

    static final String HOST = "localhost";
    static final int PUERTO = 6100;
    static final int ESPERA_MAX_MS = 10000;

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        System.out.print("Usuario: ");
        String usuario = teclado.nextLine().trim();
        System.out.print("Contraseña: ");
        String contrasena = teclado.nextLine();

        try (Socket socket = new Socket(HOST, PUERTO);
             DataOutputStream salida = new DataOutputStream(socket.getOutputStream());
             DataInputStream entrada = new DataInputStream(socket.getInputStream())) {
            socket.setSoTimeout(ESPERA_MAX_MS);
            salida.writeUTF(usuario);
            salida.writeUTF(contrasena);
            String resultado = entrada.readUTF();
            System.out.println("[Servo responde] " + resultado);
            if (resultado.startsWith("OK")) {
                System.out.println("Estado: SESION_USUARIO");
            } else {
                System.out.println("Estado: ESPERANDO_LOGIN (acceso denegado)");
            }
        } catch (IOException e) {
            System.out.println("[Clío] ERROR: " + e);
        }
    }
}
