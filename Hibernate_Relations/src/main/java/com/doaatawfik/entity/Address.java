package com.doaatawfik.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "addresses")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Address {
    @Id
//    @GeneratedValue(strategy = jakarta.persistence.GenerationType.IDENTITY)
    private long id;

    private String street;

    private String city;

//    @OneToOne(mappedBy = "address")
//    private Student student;


//    @ManyToOne(cascade = CascadeType.PERSIST)
//    private Student student;


    // this version is not working -> circular dependency
//    public void setStudent(Student student) {
//        this.student = student;
//        student.setAddress(this);
//    }

    // this version solved circular dependency but not fully
    // because we can't update address for current if we want to
//    public void setStudent(Student student) {
//        this.student = student;
//        if (student.getAddress() == null) {
//            student.setAddress(this);
//        }
//    }

    // this version gives a full solution for circular dependency and & changing address for current student
    /*
    public void setStudent(Student student) {


        // Same reference: nothing to change
        if (this.student == student) {
            return;
        }

        // Keep the old student
        Student oldStudent = this.student;

        // Update the address reference
        this.student = student;

        // Disconnect the old relationship
        if (oldStudent != null && oldStudent.getAddress() == this) {
            oldStudent.setAddress(null);
        }

        // Establish the new relationship
        if (student != null && student.getAddress() != this) {
            student.setAddress(this);
        }
    }
     */

    /*
    public void setStudent(Student student) {

        if (this.student == student) {
            return;
        }
        Student oldStudent = this.student;
        this.student = student;
        if (oldStudent != null) {
            oldStudent.removeAddress(this);
        }
        if (student != null) {
            student.addAddress(this);
        }
    }


    @Override
    public String toString() {
        return "Address{" +
                "id=" + id +
                ", street='" + street + '\'' +
                ", city='" + city;
    }
     */
}
