package com.crud.practica.Model;

import java.util.UUID;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.MapsId;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;


@Entity
@Table(name = "userRol")

public class userRol extends  entityBase{

    @Id 
    @Column (name = "id_user")
    private UUID idUser;

    @MapsId 
    @OneToOne(optional = false)
    @JoinColumn (name = "id_user",nullable = false)
    private user user;

    @ManyToOne  
    @JoinColumn (name = "id_role", nullable = false)
    private role role; 
}
