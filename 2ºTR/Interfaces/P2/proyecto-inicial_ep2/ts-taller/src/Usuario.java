class Usuario {
    int id;
    String nombre;
    boolean esAdmin;

    Usuario(int id, String nombre, boolean esAdmin) {
        this.id = id;
        this.nombre = nombre;
        this.esAdmin = esAdmin;
    }

    public static void main(String[] args) {
        Usuario u = new Usuario(1, "Juan", true);
        System.out.println(u.nombre);
    }
}