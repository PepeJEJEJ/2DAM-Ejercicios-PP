import java.util.Scanner;

public class MenuAcademia {
    public static void ejecutar(AlumnoDAO dao) {
        try (Scanner entrada = new Scanner(System.in)) {
            while (true) {
                System.out.println("\n1 Alta | 2 Listar | 3 Buscar | 4 Filtrar"
                        + " | 5 Cambiar nota | 6 Eliminar | 0 Salir");
                try {
                    switch (leer(entrada, "Opcion")) {
                        case "0":
                            return;
                        case "1":
                            String nombre = leer(entrada, "Nombre");
                            if (nombre.isEmpty()) {
                                throw new IllegalArgumentException("Escribe un nombre.");
                            }
                            int edad = leerEdad(entrada);
                            double nota = leerNota(entrada);
                            System.out.println("ID: " + dao.alta(new Alumno(nombre, edad, nota)));
                            break;
                        case "2":
                            dao.listar().forEach(System.out::println);
                            break;
                        case "3":
                            Alumno alumno = dao.buscar(leerId(entrada));
                            System.out.println(alumno == null ? "Alumno inexistente." : alumno);
                            break;
                        case "4":
                            dao.filtrarPorEdadMinima(leerEdad(entrada))
                               .forEach(System.out::println);
                            break;
                        case "5":
                            boolean actualizado = dao.actualizarNota(leerId(entrada), leerNota(entrada));
                            System.out.println(actualizado ? "Nota actualizada." : "Alumno inexistente.");
                            break;
                        case "6":
                            boolean eliminado = dao.eliminar(leerId(entrada));
                            System.out.println(eliminado ? "Alumno eliminado." : "Alumno inexistente.");
                            break;
                        default:
                            System.out.println("Opcion desconocida.");
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Escribe un numero valido.");
                } catch (IllegalArgumentException e) {
                    System.out.println(e.getMessage());
                } catch (java.util.NoSuchElementException e) {
                    return;
                }
            }
        }
    }

    private static String leer(Scanner entrada, String mensaje) {
        System.out.print(mensaje + ": ");
        return entrada.nextLine().trim();
    }

    private static long leerId(Scanner entrada) {
        return Long.parseLong(leer(entrada, "ID"));
    }

    private static int leerEdad(Scanner entrada) {
        int edad = Integer.parseInt(leer(entrada, "Edad"));
        if (edad < 0) {
            throw new IllegalArgumentException("La edad debe ser positiva o cero.");
        }
        return edad;
    }

    private static double leerNota(Scanner entrada) {
        double nota = Double.parseDouble(leer(entrada, "Nota").replace(',', '.'));
        if (!Double.isFinite(nota) || nota < 0 || nota > 10) {
            throw new IllegalArgumentException("La nota debe estar entre 0 y 10.");
        }
        return nota;
    }
}
