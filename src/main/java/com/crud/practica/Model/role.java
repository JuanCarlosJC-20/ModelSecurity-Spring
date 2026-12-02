package com.crud.practica.Model;

import java.util.UUID;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity 
@Table (name = "role")
@AllArgsConstructor 
@NoArgsConstructor 
@Getter 
@Setter 
public class role extends entityBase {
    
    @Id 
    @GeneratedValue (strategy = GenerationType.UUID)
    @Column (name = "id_role")
    private UUID id_role;

    @Column(name = "nombre",nullable = false)
    private String nombre;
    
    @Column(name = "description", length = 30,nullable = false)
    private  String description;
}
