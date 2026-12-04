import java.util.function.Consumer;
import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

public class Academia {
    public static void main(String[] args) {
        String ruta = args.length >= 2 ? args[1] : "datos/academia.odb";
        EntityManagerFactory fabrica = Persistence.createEntityManagerFactory(ruta);
        try {
            EntityManager em = fabrica.createEntityManager();
            try {
                if (args.length > 0 && args[0].equals("cargar")) {
                    cargar(em);
                } else if (args.length > 0 && args[0].equals("menu")) {
                    MenuAcademia.ejecutar(new AlumnoDAOObjectDB(em));
                    return;
                } else if (args.length > 0 && args[0].equals("consultas")) {
                    consultas(em, args.length >= 3 ? Integer.parseInt(args[2]) : 20);
                    return;
                } else if (args.length > 0 && args[0].equals("listado") || args.length > 0 && args[0].equals("listar")) {
                    listar(em);
                    return;
                }

                em.createQuery("SELECT a FROM Alumno a ORDER BY a.id", Alumno.class)
                  .getResultList().forEach(System.out::println);
            } finally {
                em.close();
            }
        } finally {
            fabrica.close();
        }
    }

    static void enTransaccion(EntityManager em, Consumer<EntityManager> escritura) {
        EntityTransaction tx = em.getTransaction();
        tx.begin();
        try {
            escritura.accept(em);
            tx.commit();
        } finally {
            if (tx.isActive()) {
                tx.rollback();
            }
        }
    }

    static void cargar(EntityManager em) {
        enTransaccion(em, gestor -> {
            long total = gestor.createQuery(
                    "SELECT COUNT(a) FROM Alumno a", Long.class).getSingleResult();
            if (total != 0) {
                System.out.println("La base ya contiene alumnos. Se omite la carga.");
                return;
            }

            Alumno[] alumnos = {
                new Alumno("Ana", 19, 7.5),
                new Alumno("Bruno", 20, 4.0),
                new Alumno("Celia", 21, 5.0),
                new Alumno("David", 22, 8.0),
                new Alumno("Elena", 23, 8.0),
                new Alumno("Fabio", 18, 6.0),
                new Alumno("Gloria", 20, 9.0),
                new Alumno("Hugo", 24, 4.5),
                new Alumno("Ines", 21, 6.5),
                new Alumno("Joel", 19, 7.0)
            };
            for (Alumno alumno : alumnos) {
                gestor.persist(alumno);
            }
        });
    }

    static void listar(EntityManager em) {
        em.createQuery("SELECT a FROM Alumno a ORDER BY a.id", Alumno.class)
          .getResultList().forEach(System.out::println);
    }

    static void consultas(EntityManager em, int edad) {
        System.out.println("\n5. Alumnos");
        em.createQuery("SELECT a FROM Alumno a", Alumno.class)
          .getResultList().forEach(System.out::println);

        System.out.println("\n6. Edades");
        em.createQuery("SELECT a.edad FROM Alumno a", Integer.class)
          .getResultList().forEach(System.out::println);

        for (Object[] fila : em.createQuery(
                "SELECT a.nombre, a.edad FROM Alumno a", Object[].class).getResultList()) {
            System.out.printf("%s tiene %d anos%n", fila[0], fila[1]);
        }

        System.out.println("\n7. Mayores de 20");
        em.createQuery("SELECT a FROM Alumno a WHERE a.edad > 20", Alumno.class)
          .getResultList().forEach(System.out::println);

        System.out.println("\n7. Mayores de " + edad);
        em.createQuery("SELECT a FROM Alumno a WHERE a.edad > :edad", Alumno.class)
          .setParameter("edad", edad)
          .getResultList().forEach(System.out::println);

        System.out.println("\n8. Mayores de 20 con nota de aprobado");
        em.createQuery(
                "SELECT a FROM Alumno a WHERE a.edad > :edad AND a.nota >= :nota",
                Alumno.class)
          .setParameter("edad", 20)
          .setParameter("nota", 5.0)
          .getResultList().forEach(System.out::println);

        System.out.println("\n9. Clasificacion por nota");
        em.createQuery(
                "SELECT a FROM Alumno a ORDER BY a.nota DESC, a.nombre ASC, a.id ASC",
                Alumno.class)
          .getResultList().forEach(System.out::println);

        System.out.println("\n10. Estadisticas");
        Object[] fila = em.createQuery(
                "SELECT COUNT(a), AVG(a.nota), MIN(a.nota), MAX(a.nota) FROM Alumno a",
                Object[].class).getSingleResult();
        System.out.printf("Total: %s | Media: %s | Minima: %s | Maxima: %s%n",
                          fila[0], fila[1], fila[2], fila[3]);
    }

    static void mostrarPorId(EntityManager em, long id) {
        Alumno alumno = em.find(Alumno.class, id);
        System.out.println(alumno == null ? "Alumno inexistente: " + id : alumno);
    }

    static boolean cambiarNota(EntityManager em, long id, double nota) {
        boolean[] encontrado = {false};
        enTransaccion(em, gestor -> {
            Alumno alumno = gestor.find(Alumno.class, id);
            if (alumno != null) {
                alumno.setNota(nota);
                encontrado[0] = true;
            }
        });
        return encontrado[0];
    }

    static boolean eliminar(EntityManager em, long id) {
        boolean[] encontrado = {false};
        enTransaccion(em, gestor -> {
            Alumno alumno = gestor.find(Alumno.class, id);
            if (alumno != null) {
                gestor.remove(alumno);
                encontrado[0] = true;
            }
        });
        return encontrado[0];
    }

    static void probarRollback(EntityManager em, EntityManagerFactory fabrica, long id) {
        Alumno alumno = em.find(Alumno.class, id);
        if (alumno == null) {
            System.out.println("Elige un ID que exista.");
            return;
        }
        System.out.println("Antes: " + alumno.getNota());
        EntityTransaction tx = em.getTransaction();
        tx.begin();
        try {
            alumno.setNota(alumno.getNota() == 10.0 ? 9.0 : 10.0);
            em.flush();
            System.out.println("Durante la transaccion: " + alumno.getNota());
        } finally {
            tx.rollback();
        }

        EntityManager comprobacion = fabrica.createEntityManager();
        try {
            Alumno comprobado = comprobacion.find(Alumno.class, id);
            System.out.println("Despues: " + (comprobado == null ? "alumno eliminado" : comprobado.getNota()));
        } finally {
            comprobacion.close();
        }
    }

    static void cargarCursosYAsignar(EntityManager em) {
        enTransaccion(em, gestor -> {
            long totalCursos = gestor.createQuery(
                "SELECT COUNT(c) FROM Curso c", Long.class
            ).getSingleResult();
            if (totalCursos != 0) {
                System.out.println("Los cursos ya existen.");
                return;
            }

            Curso acceso = new Curso("Acceso a Datos");
            Curso interfaces = new Curso("Desarrollo de Interfaces");
            gestor.persist(acceso);
            gestor.persist(interfaces);

            java.util.List<Alumno> alumnos = gestor.createQuery(
                "SELECT a FROM Alumno a ORDER BY a.id", Alumno.class
            ).getResultList();
            for (int i = 0; i < alumnos.size() - 1; i++) {
                alumnos.get(i).setCurso(i % 2 == 0 ? acceso : interfaces);
            }
        });
    }

    static void cargarLola(EntityManager em) {
        enTransaccion(em, gestor -> {
            long total = gestor.createQuery(
                "SELECT COUNT(a) FROM AlumnoBecado a WHERE a.nombre = 'Lola'",
                Long.class
            ).getSingleResult();
            if (total == 0) {
                gestor.persist(new AlumnoBecado("Lola", 22, 9.0, 350.0));
            }
        });
    }

    static void consultasCursos(EntityManager em) {
        em.createQuery(
            "SELECT a FROM Alumno a WHERE a.curso.nombre = :curso",
            Alumno.class
        ).setParameter("curso", "Acceso a Datos")
         .getResultList().forEach(System.out::println);

        System.out.println("Todos:");
        em.createQuery("SELECT a FROM Alumno a", Alumno.class)
          .getResultList().forEach(System.out::println);
        System.out.println("Becados:");
        em.createQuery("SELECT b FROM AlumnoBecado b", AlumnoBecado.class)
          .getResultList().forEach(System.out::println);

        System.out.println("Agrupacion:");
        for (Object[] fila : em.createQuery(
            "SELECT c.nombre, COUNT(a), AVG(a.nota) " +
            "FROM Curso c LEFT JOIN c.alumnos a " +
            "GROUP BY c.id, c.nombre ORDER BY c.nombre",
            Object[].class
        ).getResultList()) {
            System.out.printf("%s | %s | %s%n", fila[0], fila[1], fila[2]);
        }
    }
}
