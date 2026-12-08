package com.doaatawfik.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "addresses")
@Data
public class Address {
    @Id
    @GeneratedValue(strategy = jakarta.persistence.GenerationType.IDENTITY)
    private long id;

    private String street;

    private String city;

    @OneToOne(mappedBy = "address")
    private Student student;
}
