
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

            case2();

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
}
