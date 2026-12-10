import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.EOFException;
import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.net.SocketTimeoutException;

/**
 * LEGO NETWORK CITY · Developer Lab · PSP02 · Service Brick: acceso (guía B3, ejercicio 3)
 * SERVIDOR. Protocolo acordado:
 *   1) C->S usuario (UTF)   2) C->S contraseña (UTF)   3) S->C resultado (UTF, empieza por "OK" o por "ERROR")
 * Quien decide si se entra es el SERVIDOR (PSP01: ESPERANDO_LOGIN -> SESION_USUARIO).
 * Cuentas y contraseñas FICTICIAS, solo para practicar. Nunca uses aquí contraseñas reales.
 */
public class LoginServidor {

    static final int PUERTO = 6100;
    static final int ESPERA_MAX_MS = 10000;

    // La posición i de un array corresponde a la posición i del otro (usuario 0 <-> contraseña 0...)
    static final String[] USUARIOS = {"ada", "clio", "servo", "dina", "teo"};
    static final String[] CONTRASENAS = {"brick-ada", "brick-clio", "brick-servo", "brick-dina", "brick-teo"};

    public static void main(String[] args) {
        try (ServerSocket servidor = new ServerSocket(PUERTO)) {
            System.out.println("[Servo] Servicio de acceso en el puerto " + PUERTO + "...");
            try (Socket cliente = servidor.accept();
                 DataInputStream entrada = new DataInputStream(cliente.getInputStream());
                 DataOutputStream salida = new DataOutputStream(cliente.getOutputStream())) {
                cliente.setSoTimeout(ESPERA_MAX_MS);
                String usuario = entrada.readUTF();      // 1)
                String contrasena = entrada.readUTF();   // 2)
                String resultado = comprobar(usuario, contrasena);
                salida.writeUTF(resultado);              // 3)
                // En el registro no se escribe nunca la contraseña
                System.out.println("[Servo] Intento de acceso de '" + usuario + "' -> " + resultado);
            }
        } catch (SocketTimeoutException e) {
            System.out.println("[Servo] ERROR: el cliente no ha enviado los datos a tiempo (" + e.getMessage() + ").");
        } catch (EOFException e) {
            System.out.println("[Servo] ERROR: el cliente cerró antes de enviar usuario y contraseña (EOFException).");
        } catch (IOException e) {
            System.out.println("[Servo] ERROR: " + e);
        }
    }

    /** Devuelve la posición del usuario en USUARIOS, o -1 si no existe. */
    static int buscar(String usuario) {
        for (int i = 0; i < USUARIOS.length; i++) {
            if (USUARIOS[i].equals(usuario)) {
                return i;
            }
        }
        return -1;
    }

    /** Aplica las reglas del servicio y devuelve el mensaje que se enviará al cliente. */
    static String comprobar(String usuario, String contrasena) {
        int pos = buscar(usuario);
        if (pos == -1) {
            return "ERROR: el usuario no existe";
        }
        if (!CONTRASENAS[pos].equals(contrasena)) {
            return "ERROR: contraseña incorrecta";
        }
        return "OK: acceso correcto. Bienvenida/o, " + usuario;
    }
}
