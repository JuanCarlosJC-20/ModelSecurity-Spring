package com.crud.practica.Model;

import java.util.UUID;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity 
@Table(name = "permission")
public class permission extends  entityBase {
    @Id 
    @GeneratedValue(strategy =  GenerationType.UUID)
    @Column(name = "id_permission")
    private  UUID id_permission;

    @Column (name = "name")
    private String name;

    @Column (name = "description")
    private  String description;
    
}
