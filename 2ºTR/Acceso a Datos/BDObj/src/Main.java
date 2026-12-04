import javax.persistence.EntityManager;

public class Main {
    public static void main(String[] args) {
        EntityManager em = Conexion.conectar();
        try {
            MenuAcademia.ejecutar(new AlumnoDAOObjectDB(em));
        } finally {
            em.close();
            Conexion.cerrar();
        }
    }
}
