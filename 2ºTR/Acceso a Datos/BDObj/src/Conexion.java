import javax.persistence.*;

public class Conexion {

    private static EntityManagerFactory emf =
        Persistence.createEntityManagerFactory(
            "datos/academia.odb"
        );

    public static EntityManager conectar() {
        return emf.createEntityManager();
    }

    public static void cerrar() {
        emf.close();
    }
}