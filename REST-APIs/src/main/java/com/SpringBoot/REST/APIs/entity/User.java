package com.SpringBoot.REST.APIs.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "Users") //explicitly set the table name
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // making the id autoIncrement
    private Long id;
    @Column(nullable = false) // Adding the special constraints using @column Annotation
    private String firstName;
    private String lastName;
    @Column(nullable = false, unique = true)
    private String email;
}
