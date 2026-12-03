package com.crud.practica.Model;

import java.util.UUID;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity 
@Table (name="form")
public class form extends entityBase {

    @Id 
    @GeneratedValue(strategy =  GenerationType.UUID)
    @Column(name = "id_form")
    private  UUID id_form;

    @Column (name = "name")
    private String name;

    @Column (name = "description")
    private  String description;
    
    @Column (name="icon")
    private String icon;

}
