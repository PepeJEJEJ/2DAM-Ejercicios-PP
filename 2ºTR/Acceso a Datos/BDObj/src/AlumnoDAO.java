import java.util.List;

public interface AlumnoDAO {
    long alta(Alumno alumno);
    Alumno buscar(long id);
    List<Alumno> listar();
    List<Alumno> filtrarPorEdadMinima(int edad);
    boolean actualizarNota(long id, double nota);
    boolean eliminar(long id);
}
