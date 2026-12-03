package com.crud.practica.Model;

import java.util.UUID;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;

@Entity 
@Table(
    name = "roleFormPermission",
    uniqueConstraints = @UniqueConstraint(
        columnNames = {"id_role", "id_form", "id_permission"}
    )
)
public class roleFormPermission extends  entityBase {
    @Id
    @GeneratedValue (strategy = GenerationType.UUID)
    @Column (name = "id_rolFormPermission")
    private UUID id_rolFormPermission;
    
    
    @ManyToOne(optional = false)
    @JoinColumn (name = "id_role",nullable = false)
    private role role; 

    
    @ManyToOne(optional = false)
    @JoinColumn (name = "id_permission",nullable = false)
    private permission permission;

    
    @ManyToOne(optional = false) 
    @JoinColumn (name = "id_form",nullable = false)
    private  form form;

}
