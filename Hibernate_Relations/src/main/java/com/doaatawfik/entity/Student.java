package com.doaatawfik.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "students")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

//    @OneToOne(cascade = CascadeType.PERSIST)
//    private Address address;

    @OneToMany(cascade = CascadeType.PERSIST)
    @JoinColumn(name = "student_id")
    private Set<Address> addresses = new HashSet<>();


    // this version is not working -> circular dependency
//    public void setAddress(Address address) {
//        this.address = address;
//        address.setStudent(this);
//    }

    // this version solved circular dependency but not fully
    // because we can't update address for current if we want to
//    public void setAddress(Address address) {
//        this.address = address;
//        if (address.getStudent() == null) {
//            address.setStudent(this);
//        }
//    }

    // this version gives a full solution for circular dependency and & changing address for current student
    /*
    public void setAddress(Address address) {

        // Same reference: nothing to change
        if (this.address == address) {
            return;
        }

        // Keep the old address
        Address oldAddress = this.address;

        // Update the student's reference
        this.address = address;

        // Break the old relationship
        if (oldAddress != null && oldAddress.getStudent() == this) {
            oldAddress.setStudent(null);
        }

        // Establish the new relationship
        if (address != null && address.getStudent() != this) {
            address.setStudent(this);
        }
    }
    */


   /*
    public void addAddress(Address address) {

        if (address == null) {
            return;
        }

        if (!this.addresses.contains(address)) {
            this.addresses.add(address);
        }

        if (address.getStudent() != this) {
            address.setStudent(this);
        }
    }

    public void removeAddress(Address address) {

        if (address == null) {
            return;
        }

        addresses.remove(address);

        if (address.getStudent() == this) {
            address.setStudent(null);
        }
    }
    */


    @Override
    public String toString() {
        return "Student{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", " + addresses +
                '}';
    }
}
