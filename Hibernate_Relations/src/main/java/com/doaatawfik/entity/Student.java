
package com.doaatawfik.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "students")
@Getter
@Setter
@NoArgsConstructor
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;


    // =====================================================
    // RELATIONSHIP 1: ONE-TO-ONE
    // =====================================================

    // @OneToOne(cascade = CascadeType.PERSIST)
    // private Address address;


    // =====================================================
    // RELATIONSHIP 2: ONE-TO-MANY
    // =====================================================

    // @OneToMany(cascade = CascadeType.PERSIST)
    // @JoinColumn(name = "student_id")
    // private Set<Address> addresses = new HashSet<>();


    // Alternative: Bidirectional One-to-Many
    // Use this instead of the unidirectional mapping above.
    //
    // @OneToMany(mappedBy = "student", cascade = CascadeType.PERSIST)
    // private Set<Address> addresses = new HashSet<>();


    // =====================================================
    // SETTER IMPLEMENTATIONS: ONE-TO-ONE
    // =====================================================


    // CASE 1: Basic setter
    // Problem: Circular calls.
    //
    // public void setAddress(Address address) {
    //     this.address = address;
    //     address.setStudent(this);
    // }


    // CASE 2: Prevent circular calls
    // Problem: Cannot replace an existing relationship correctly.
    //
    // public void setAddress(Address address) {
    //     this.address = address;
    //
    //     if (address != null && address.getStudent() == null) {
    //         address.setStudent(this);
    //     }
    // }


    // CASE 3: Complete bidirectional One-to-One synchronization
    //
    // public void setAddress(Address address) {
    //
    //     if (this.address == address) {
    //         return;
    //     }
    //
    //     Address oldAddress = this.address;
    //     this.address = address;
    //
    //     if (oldAddress != null && oldAddress.getStudent() == this) {
    //         oldAddress.setStudent(null);
    //     }
    //
    //     if (address != null && address.getStudent() != this) {
    //         address.setStudent(this);
    //     }
    // }


    // =====================================================
    // HELPER METHODS: BIDIRECTIONAL ONE-TO-MANY
    // =====================================================


    // CASE 4: addAddress()
    //
    // public void addAddress(Address address) {
    //
    //     if (address == null) {
    //         return;
    //     }
    //
    //     if (!addresses.contains(address)) {
    //         addresses.add(address);
    //     }
    //
    //     if (address.getStudent() != this) {
    //         address.setStudent(this);
    //     }
    // }


    // CASE 5: removeAddress()
    //
    // public void removeAddress(Address address) {
    //
    //     if (address == null) {
    //         return;
    //     }
    //
    //     addresses.remove(address);
    //
    //     if (address.getStudent() == this) {
    //         address.setStudent(null);
    //     }
    // }


    // Internal methods: used by Address.setStudent()
    // They update the collection without calling Address.setStudent()
    // again, preventing circular calls.
    //
    // void addAddressInternal(Address address) {
    //     addresses.add(address);
    // }
    //
    // void removeAddressInternal(Address address) {
    //     addresses.remove(address);
    // }


    @Override
    public String toString() {
        return "Student{" +
                "id=" + id +
                ", name='" + name + '\'' +
                '}';
    }
}
