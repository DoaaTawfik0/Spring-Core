
package com.doaatawfik;

import com.doaatawfik.entity.Student;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class Main {
    static EntityManagerFactory factory =
            Persistence.createEntityManagerFactory("hibernate-jpa");

    static EntityManager em = factory.createEntityManager();

    static void main(String[] args) {

        try {
            em.getTransaction().begin();

            case9();

            em.getTransaction().commit();
        } catch (Exception ex) {
            System.out.println("Error: " + ex.getMessage());
        }
    }

    // CASE 1: Persist a new student (Transient -> Managed)
    public static void case1() {
        Student student = new Student();
        student.setName("Khaled");
        student.setAge(20);

        em.persist(student);
    }

    // CASE 2: Find and update a student (Managed)
    public static void case2() {
        Student student = em.find(Student.class, 1L);
        student.setName("Khaled Ali");

        em.persist(student);
    }

    // CASE 3: Detach a student and update it (Managed -> Detached)
    public static void case3() {
        Student student = em.find(Student.class, 1L);
        em.detach(student);
        student.setName("Khaled Ali");

    }

    // CASE 4: Detach, update, then persist (Detached -> Exception)
    public static void case4() {
        Student student = em.find(Student.class, 1L);
        em.detach(student);
        student.setName("Khaled Ali");

        em.persist(student);
    }

    // CASE 5: Detach, update, then merge (Detached -> Managed copy)
    public static void case5() {
        Student student = em.find(Student.class, 1L);
        em.detach(student);
        student.setName("Khaled");

        student = em.merge(student);
    }

    // CASE 6: Remove, update, then merge (Removed -> Exception)
    public static void case6() {
        Student student = em.find(Student.class, 1L);
        em.remove(student);
        student.setName("Khaled Ali");

        student = em.merge(student);
    }

    // CASE 7: Remove, update, then persist (Removed -> Managed)
    public static void case7() {
        Student student = em.find(Student.class, 1L);
        em.remove(student);
        student.setName("Khaled Ali");

        em.persist(student);
    }

    // CASE 8: Persist an entity with an existing ID (transient -> exception)
    public static void case8() {
        Student student = new Student();
        student.setId(1L);
        student.setName("Ahmed");
        student.setAge(22);

        em.persist(student);
    }

    // CASE 9: Merge a detached entity after clearing the context, if merge old (exception)
    public static void case9() {
        Student student = em.find(Student.class, 1L);
        em.clear();

        student.setName("Ahmed Updated");

        em.merge(student);

//        em.persist(managedStudent);
    }

}
