package com.doaatawfik;

import com.doaatawfik.entity.Address;
import com.doaatawfik.entity.Student;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

import java.util.Arrays;

public class Main {
    static void main() {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory(
                "hibernate-jpa");


        try (emf; EntityManager em = emf.createEntityManager()) {
            em.getTransaction().begin();

            Student student = new Student();
            student.setName("John");

            Address address = new Address();
            address.setStreet("Street 1");
            address.setCity("City 1");

            student.setAddress(address);
            em.persist(student);


            em.getTransaction().commit();
        }

    }
}
