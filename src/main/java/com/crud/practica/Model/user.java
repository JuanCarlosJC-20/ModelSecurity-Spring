package com.crud.practica.Model;
import java.util.UUID;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "users")
@Getter 
@Setter 
@AllArgsConstructor
@NoArgsConstructor 
// Representa una cuenta de usuario.
public class user extends entityBase {

    @Id 
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id_user")
    private UUID id_user;

    @Column(name = "userName")
    private  String userName;

    @Column(name = "password")
    private String password;


    // Vincula la cuenta con una persona mediante id_person.
    @OneToOne 
    @JoinColumn (name = "id_person", unique = true)
    private person person;

   

}
