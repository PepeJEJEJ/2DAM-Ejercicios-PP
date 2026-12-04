import java.util.List;
import javax.persistence.EntityManager;

public class AlumnoDAOObjectDB implements AlumnoDAO {
    private final EntityManager em;

    public AlumnoDAOObjectDB(EntityManager em) {
        this.em = em;
    }

    @Override
    public long alta(Alumno alumno) {
        Academia.enTransaccion(em, gestor -> gestor.persist(alumno));
        return alumno.getId();
    }

    @Override
    public Alumno buscar(long id) {
        return em.find(Alumno.class, id);
    }

    @Override
    public List<Alumno> listar() {
        return em.createQuery(
            "SELECT a FROM Alumno a ORDER BY a.id",
            Alumno.class
        ).getResultList();
    }

    @Override
    public List<Alumno> filtrarPorEdadMinima(int edad) {
        return em.createQuery(
            "SELECT a FROM Alumno a WHERE a.edad >= :edad ORDER BY a.edad, a.id",
            Alumno.class
        ).setParameter("edad", edad).getResultList();
    }

    @Override
    public boolean actualizarNota(long id, double nota) {
        return Academia.cambiarNota(em, id, nota);
    }

    @Override
    public boolean eliminar(long id) {
        return Academia.eliminar(em, id);
    }
}
