import javax.persistence.Embeddable;

@Embeddable
public class Direccion {
    private String localidad;

    protected Direccion() {
    }

    public Direccion(String localidad) {
        this.localidad = localidad;
    }

    public String getLocalidad() {
        return localidad;
    }
}
