import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.Random;

/**
 * LEGO NETWORK CITY · Developer Lab · PSP02 · Quiz Brick (guía B3, ejercicio 4 · inicio)
 * SERVIDOR (se da hecho): atiende a los clientes UNO DETRÁS DE OTRO (sin hilos: eso llegará en PSP04).
 * Protocolo:  1) S->C pregunta (UTF)   2) C->S respuesta (UTF)   3) S->C veredicto (UTF)
 * Para pararlo: Ctrl+C en su terminal (o el botón de parar del IDE).
 */
public class QuizServidor {

    static final int PUERTO = 6200;
    static final int ESPERA_MAX_MS = 60000; // la persona del cliente tiene 1 minuto para responder

    // {pregunta, respuesta}. AÑADE AQUÍ tus dos preguntas (práctica 3.2).
    static final String[][] PREGUNTAS = {
        {"¿Qué clase de Java espera conexiones en un puerto?", "ServerSocket"},
        {"¿Qué método del servidor se queda esperando hasta que llega un cliente?", "accept"},
        {"¿Qué dirección IP significa «este mismo equipo»?", "127.0.0.1"},
        {"¿Qué clase de Java traduce un nombre (como example.com) a una IP?", "InetAddress"},
        {"¿TCP o UDP para enviar un fichero sin perder ni un byte?", "TCP"},
        {"¿Qué puerto usa HTTPS por convenio?", "443"},
        {"¿Qué clase representa una dirección IP en Java?", "InetAddress"},
        {"¿Qué puerto usa el protocolo HTTP por convenio?", "80"},
    };

    public static void main(String[] args) {
        Random azar = new Random();
        int atendidos = 0;
        try (ServerSocket servidor = new ServerSocket(PUERTO)) {
            System.out.println("[Servo] Quiz Brick en el puerto " + PUERTO + ". Esperando concursantes...");
            while (true) {
                try (Socket cliente = servidor.accept();
                     DataOutputStream salida = new DataOutputStream(cliente.getOutputStream());
                     DataInputStream entrada = new DataInputStream(cliente.getInputStream())) {
                    cliente.setSoTimeout(ESPERA_MAX_MS);
                    atendidos++;
                    int n = azar.nextInt(PREGUNTAS.length);
                    salida.writeUTF(PREGUNTAS[n][0]);                  // 1)
                    String respuesta = entrada.readUTF();               // 2)
                    boolean ok = normalizar(respuesta).equals(normalizar(PREGUNTAS[n][1]));
                    salida.writeUTF(ok ? "CORRECTO" : "INCORRECTO: era " + PREGUNTAS[n][1]); // 3)
                    System.out.println("[Servo] Concursante " + atendidos + " (" + cliente.getInetAddress().getHostAddress()
                            + ") pregunta " + (n + 1) + " -> " + (ok ? "acierto" : "fallo"));
                } catch (IOException e) {
                    // Un cliente que falla no tumba el servicio: se registra y se espera al siguiente
                    System.out.println("[Servo] Concursante con problemas: " + e);
                }
            }
        } catch (IOException e) {
            System.out.println("[Servo] ERROR: no se puede abrir el puerto " + PUERTO + ": " + e);
        }
    }

    /** Quita espacios, mayúsculas, paréntesis y el punto final: «accept()» y «Accept.» valen igual que «accept». */
    static String normalizar(String s) {
        return s.trim().toLowerCase().replace("()", "").replaceAll("\\.$", "");
    }
}
