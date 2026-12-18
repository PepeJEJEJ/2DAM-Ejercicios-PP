import javax.persistence.*;

public class Revision {
    public static void main(String[] args) {
        String modo = args.length == 0 ? "lista" : args[0];
        EntityManagerFactory f = Persistence.createEntityManagerFactory("datos/revision.odb");
        try {
            EntityManager em = f.createEntityManager();
            try {
                switch (modo) {
                    case "cargar": cargar(em); break;
                    case "lista": em.createQuery("SELECT a FROM Alumno a ORDER BY a.id", Alumno.class)
                                     .getResultList().forEach(System.out::println); break;
                    case "informe": informe(em, Double.parseDouble(args[1])); break;
                    case "ensayo": case "confirmar":
                        revisar(em, Long.valueOf(args[1]), modo.equals("confirmar")); break;
                    default: System.out.println("Usa cargar, lista, informe, ensayo o confirmar");
                }
            } finally { em.close(); }
        } finally { f.close(); }
    }

    static void cargar(EntityManager em) {
        EntityTransaction tx = em.getTransaction();
        tx.begin();
        try {
            long total = em.createQuery("SELECT COUNT(a) FROM Alumno a", Long.class).getSingleResult();
            if (total != 0) {
                System.out.println("Carga omitida. Total " + total);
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
                new Alumno("Inés", 21, 6.5),
                new Alumno("Joel", 19, 7.0)
            };
            for (Alumno a : alumnos) {
                em.persist(a);
            }
            tx.commit();
            System.out.println("Carga completada");
        } finally { if (tx.isActive()) tx.rollback(); }
    }

    static void informe(EntityManager em, double corte) {
        String jpql = "SELECT a FROM Alumno a WHERE a.nota < :corte "
                + "ORDER BY a.nota DESC, a.nombre ASC";
        em.createQuery(jpql, Alumno.class)
          .setParameter("corte", corte)
          .getResultList().forEach(System.out::println);

        long pendientes = em.createQuery(
                "SELECT COUNT(a) FROM Alumno a WHERE a.nota < :corte",
                Long.class)
            .setParameter("corte", corte)
            .getSingleResult();
        System.out.println("Pendientes = " + pendientes);
    }

    static void revisar(EntityManager em, Long id, boolean confirmar) {
        EntityTransaction tx = em.getTransaction();
        tx.begin();
        try {
            Alumno alumno = em.find(Alumno.class, id);
            if (alumno == null) {
                System.out.println("Alumno inexistente: " + id);
                return;
            }

            System.out.println("Antes: " + alumno);
            alumno.setNota(5.0);
            System.out.println("Dentro de la transacción: " + alumno);

            if (confirmar) {
                tx.commit();
                System.out.println("Cambio confirmado");
            } else {
                tx.rollback();
                System.out.println("Cambio deshecho");
            }
        } finally { if (tx.isActive()) tx.rollback(); }
    }
}
