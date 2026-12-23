package com.doaatawfik.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "animes_b")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Anime {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Name can't be blank")
    @Column(unique = true, nullable = false)
    private String name;

    @NotBlank(message = "Description can't be blank")
    @Size(max = 1000, message = "Description can't exceed 1000 characters")
    private String description;

    public Anime(String description, String name) {
        this.description = description;
        this.name = name;
    }
}

