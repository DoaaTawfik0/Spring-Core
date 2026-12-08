package com.doaatawfik;

import com.doaatawfik.entity.Address;
import com.doaatawfik.entity.Student;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

import java.util.Set;

public class Main {
    static void main() {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory(
                "hibernate-jpa");


        try (emf; EntityManager em = emf.createEntityManager()) {
            em.getTransaction().begin();

            Student student = new Student();
            student.setName("John");

            Address address1 = new Address();
            address1.setId(1L);
            address1.setStreet("Street 1");
            address1.setCity("City 1");

            Address address2 = new Address();
            address2.setId(2L);
            address2.setStreet("Street 2");
            address2.setCity("City 2");

            // case 1 ---> add cascade to Student
//            student.setAddress(address);
//            em.persist(student);

            // case 2 ---> setAddress() method updates objects data also
//            student.setAddress(address1);
//            System.out.println("student address 1: " + student.getAddress());
//            System.out.println(address1.getStudent());
//            em.persist(student);

//            student.setAddress(address1);
//            System.out.println("student address 1: " + student.getAddress());
//            System.out.println("address with student 1: " + address1.getStudent());
//
//            student.setAddress(address2);
//            System.out.println("student 1 address 2: " + student.getAddress());
//            System.out.println("address 1 with student : " + address1.getStudent());
//            System.out.println("address 2 with student : " + address2.getStudent());

//            em.persist(student);

            // case 3 ---> bidirectional relationship & handle adding, removing
//            address1.setStudent(student);
//            address2.setStudent(student);
//            address1.setStudent(null);
//            System.out.println("student address 1: " + student.getAddresses());
//            System.out.println("address 1 with student: " + address1.getStudent());
//            System.out.println("address 2 with student: " + address2.getStudent());
//            address1.setStudent(student);
//            System.out.println("student address 1: " + student.getAddresses());

//            em.persist(address1);


            // case 4 ---> one side is the owner of the relationship
            student.setAddresses(Set.of(address1));
            System.out.println("student address 1: " + student.getAddresses());
            em.persist(student);


            em.getTransaction().commit();
        }

    }
}
