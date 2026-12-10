import java.net.InetAddress;
import java.net.UnknownHostException;

/**
 * LEGO NETWORK CITY · Developer Lab · PSP02 · DNS Brick (teoría B3 §5.1)
 * Dina traduce nombres a direcciones IP. Ejecútalo YA: verás «PENDIENTE». Después completa los TODO.
 * Antes de ejecutar cada versión, apunta en la guía qué crees que saldrá para cada nombre.
 */
public class DnsBrick {

    public static void main(String[] args) throws Exception {
        String[] nombres = {
            "localhost",                     // ¿necesitará un servidor DNS?
            "127.0.0.1",                     // ¿qué hay que traducir aquí?
            "example.com",                   // ¿qué pasa si no hay red?
            "example.com",                   // AVANZADO: compara el tiempo con el de la línea anterior
            "biblioteca.networkcity.test"    // .test está reservado para pruebas
        };
        for (String nombre : nombres) {
            resolver(nombre);
        }
        InetAddress local = InetAddress.getLocalHost();
        System.out.println("Equipo local: " + local.getHostName() + " -> " + local.getHostAddress());
    }

    static void resolver(String nombre) {
        long t0 = System.nanoTime();
        try {
            InetAddress dir = InetAddress.getByName(nombre);
            long ms = (System.nanoTime() - t0) / 1_000_000;
            String bucleInvertido = dir.isLoopbackAddress() ? " (bucle invertido)" : "";
            System.out.println(nombre + " -> " + dir.getHostAddress() + bucleInvertido + "   (" + ms + " ms)");
        } catch (UnknownHostException e) {
            long ms = (System.nanoTime() - t0) / 1_000_000;
            System.out.println(nombre + " -> NO SE PUEDE RESOLVER: " + e.getClass().getSimpleName() + "   (" + ms + " ms)");
        }
    }
}
