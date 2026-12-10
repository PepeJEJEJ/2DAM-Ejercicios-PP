import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.Socket;

/**
 * LEGO NETWORK CITY · Developer Lab · PSP02 · Connect Brick
 * CLIENTE: Clío llama a la puerta HOST:PUERTO.
 * Ejecuta antes ConnectServidor (en otra terminal). Uso opcional: java ConnectCliente.java [host] [puerto]
 */
public class ConnectCliente {

    static final String HOST = "localhost";  // 1.3: prueba "127.0.0.1", tu IP privada (ipconfig) y la de tu compañero
    static final int PUERTO = 6000;          // E2: cámbialo a 6001. Antes de ejecutar, escribe qué crees que pasará
    static final int TIEMPO_MAX_MS = 3000;   // 1.3: tiempo máximo para conectar (lo usarás en el TODO 1.3)

    public static void main(String[] args) {
        String host = args.length > 0 ? args[0] : HOST;
        int puerto = args.length > 1 ? Integer.parseInt(args[1]) : PUERTO;
        System.out.println("[Clío] Conectando con " + host + ":" + puerto + " ...");
        long t0 = System.currentTimeMillis();

        try (Socket socket = new Socket()) {
            // Conexión explícita: evita esperas largas si el extremo no responde.
            socket.connect(new InetSocketAddress(host, puerto), TIEMPO_MAX_MS);
            System.out.println("[Clío] Conectada en " + (System.currentTimeMillis() - t0) + " ms");
            System.out.println("[Clío] Mi extremo:     " + socket.getLocalAddress().getHostAddress() + ":" + socket.getLocalPort());
            System.out.println("[Clío] Extremo remoto: " + socket.getInetAddress().getHostAddress() + ":" + socket.getPort());
        } catch (IOException e) {
            System.out.println("[Clío] ERROR tras " + (System.currentTimeMillis() - t0) + " ms: " + e);
        }
    }
}
