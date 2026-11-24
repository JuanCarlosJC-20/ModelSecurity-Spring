package com.crud.practica.Model;

import java.time.Instant;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table (name = "person")
public class person {
    //Definimos el tipo de dato id que va ser auto incremental 
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_person")
    private  Integer id;

    //creamos las columnas de datos de la personas
    @Column(name = "name", length = 30, nullable = false)
    @NotBlank 
    private  String name;

    @Column(name = "lastname",length = 30,nullable = false)
    @NotBlank 
    private String LastName;

    @Column (name = "email",length = 30,nullable = false)
    @NotBlank 
    private String email;

    @Column (name = "phonenumber",length = 15)
    @NotBlank 
    private  String phonenumber;

    @Column (name = "city")
    @NotBlank 
    private  String city;

    @Column (name = "country")
    @NotBlank 
    private String country;

    @Column (name = "status")
    private Boolean status;

    @Column (name = "createat")
    private Instant createat;

    @Column (name = "updateat")
    private Instant updateat;

    @Column (name = "deletedat")
    private Instant deletedat;




}
