import javax.persistence.Entity;

@Entity
public class AlumnoBecado extends Alumno {

    private double importeBeca;

    protected AlumnoBecado() {
    }

    public AlumnoBecado(String nombre, int edad, double nota, double importeBeca) {
        super(nombre, edad, nota);
        this.importeBeca = importeBeca;
    }

    public double getImporteBeca() {
        return importeBeca;
    }

    public void setImporteBeca(double importeBeca) {
        this.importeBeca = importeBeca;
    }

    @Override
    public String toString() {
        return super.toString() + " - Beca: " + importeBeca + " EUR";
    }
}
