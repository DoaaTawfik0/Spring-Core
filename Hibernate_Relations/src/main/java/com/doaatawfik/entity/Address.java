
package com.doaatawfik.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "addresses")
@Getter
@Setter
@NoArgsConstructor
public class Address {

    @Id
    // @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String street;

    private String city;


    // =====================================================
    // RELATIONSHIP 1: ONE-TO-ONE
    // =====================================================

    // @OneToOne(mappedBy = "address")
    // private Student student;


    // =====================================================
    // RELATIONSHIP 2: ONE-TO-MANY (MANY-TO-ONE SIDE)
    // =====================================================

    // @ManyToOne(cascade = CascadeType.PERSIST)
    // private Student student;


    // =====================================================
    // SETTER IMPLEMENTATIONS
    // Uncomment the implementation matching your test case.
    // =====================================================


    // CASE 1: Basic setter
    // Problem: Does not synchronize the other side.
    //
    // public void setStudent(Student student) {
    //     this.student = student;
    //     student.setAddress(this);
    // }


    // CASE 2: Prevent circular calls
    // Problem: Does not handle replacing an existing relationship.
    //
    // public void setStudent(Student student) {
    //     this.student = student;
    //
    //     if (student != null && student.getAddress() == null) {
    //         student.setAddress(this);
    //     }
    // }


    // CASE 3: Bidirectional One-to-One
    // Handles both old and new relationships.
    //
    // public void setStudent(Student student) {
    //
    //     if (this.student == student) {
    //         return;
    //     }
    //
    //     Student oldStudent = this.student;
    //     this.student = student;
    //
    //     if (oldStudent != null && oldStudent.getAddress() == this) {
    //         oldStudent.setAddress(null);
    //     }
    //
    //     if (student != null && student.getAddress() != this) {
    //         student.setAddress(this);
    //     }
    // }


    // CASE 4: Bidirectional One-to-Many
    // Uses addAddress() and removeAddress() helper methods.
    //
    // public void setStudent(Student student) {
    //
    //     if (this.student == student) {
    //         return;
    //     }
    //
    //     Student oldStudent = this.student;
    //     this.student = student;
    //
    //     if (oldStudent != null) {
    //         oldStudent.removeAddressInternal(this);
    //     }
    //
    //     if (student != null) {
    //         student.addAddressInternal(this);
    //     }
    // }


    @Override
    public String toString() {
        return "Address{" +
                "id=" + id +
                ", street='" + street + '\'' +
                ", city='" + city + '\'' +
                '}';
    }
}
