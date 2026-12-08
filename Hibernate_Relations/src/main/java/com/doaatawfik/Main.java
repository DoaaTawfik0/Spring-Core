
package com.doaatawfik;

import com.doaatawfik.entity.Address;
import com.doaatawfik.entity.Student;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

import java.util.Set;

public class Main {

    static void main() {

        EntityManagerFactory emf =
                Persistence.createEntityManagerFactory("hibernate-jpa");

        try (emf; EntityManager em = emf.createEntityManager()) {

            em.getTransaction().begin();

            Student student1 = new Student();
            student1.setName("John");

            Student student2 = new Student();
            student2.setName("David");

            Address address1 = new Address();
            address1.setId(1L);
            address1.setStreet("Street 1");
            address1.setCity("City 1");

            Address address2 = new Address();
            address2.setId(2L);
            address2.setStreet("Street 2");
            address2.setCity("City 2");


            // =================================================
            // CASE 1: UNIDIRECTIONAL ONE-TO-ONE
            // =================================================

            // Student owns the relationship.
            // Requires @OneToOne on Student.
            //
            // student1.setAddress(address1);
            // em.persist(student1);


            // =================================================
            // CASE 2: BIDIRECTIONAL ONE-TO-ONE
            // =================================================

            // Requires @OneToOne(mappedBy = "address") on Address.
            // Requires the synchronization methods in both entities.
            //
            // student1.setAddress(address1);
            //
            // System.out.println("Student address: "
            //         + student1.getAddress());
            //
            // System.out.println("Address student: "
            //         + address1.getStudent());
            //
            // // Replace the current address
            // student1.setAddress(address2);
            //
            // System.out.println("New address: "
            //         + student1.getAddress());
            //
            // System.out.println("Old address student: "
            //         + address1.getStudent());
            //
            // System.out.println("New address student: "
            //         + address2.getStudent());
            //
            // em.persist(student1);


            // =================================================
            // CASE 3: UNIDIRECTIONAL ONE-TO-MANY
            // =================================================

            // Student owns the relationship through @JoinColumn.
            //
            // student1.setAddresses(Set.of(address1, address2));
            // em.persist(student1);


            // =================================================
            // CASE 4: BIDIRECTIONAL ONE-TO-MANY
            // =================================================

            // Address owns the relationship through @ManyToOne.
            // Student uses mappedBy = "student".
            //
            // address1.setStudent(student1);
            // address2.setStudent(student1);
            //
            // System.out.println("Student addresses: "
            //         + student1.getAddresses());
            //
            // System.out.println("Address 1 student: "
            //         + address1.getStudent());
            //
            // System.out.println("Address 2 student: "
            //         + address2.getStudent());
            //
            // em.persist(student1);


            // =================================================
            // CASE 5: ADD AND REMOVE ADDRESSES
            // =================================================

            // student1.addAddress(address1);
            // student1.addAddress(address2);
            //
            // student1.removeAddress(address1);
            //
            // System.out.println("Student addresses: "
            //         + student1.getAddresses());
            //
            // System.out.println("Address 1 student: "
            //         + address1.getStudent());
            //
            // em.persist(student1);


            // =================================================
            // CASE 6: CHANGE ADDRESS OWNER
            // =================================================

            // student1.addAddress(address1);
            //
            // address1.setStudent(student2);
            //
            // System.out.println("Student 1 addresses: "
            //         + student1.getAddresses());
            //
            // System.out.println("Student 2 addresses: "
            //         + student2.getAddresses());
            //
            // System.out.println("Address student: "
            //         + address1.getStudent());
            //
            // em.persist(student1);
            // em.persist(student2);


            // =================================================
            // CASE 7: CHANGE OWNER THROUGH STUDENT
            // =================================================

            // student1.addAddress(address1);
            // student2.addAddress(address1);
            //
            // System.out.println("Student 1 addresses: "
            //         + student1.getAddresses());
            //
            // System.out.println("Student 2 addresses: "
            //         + student2.getAddresses());
            //
            // em.persist(student1);
            // em.persist(student2);


            // =================================================
            // CASE 8: SET NULL
            // =================================================

            // student1.addAddress(address1);
            //
            // address1.setStudent(null);
            //
            // System.out.println("Student addresses: "
            //         + student1.getAddresses());
            //
            // System.out.println("Address student: "
            //         + address1.getStudent());
            //
            // em.persist(student1);


            em.getTransaction().commit();
        }
    }
}
