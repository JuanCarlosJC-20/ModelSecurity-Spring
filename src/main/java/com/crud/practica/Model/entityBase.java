package com.crud.practica.Model;

import java.time.Instant;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import jakarta.persistence.Column;
import jakarta.persistence.MappedSuperclass;

// Comparte el estado y las fechas de auditoría.
@MappedSuperclass 
public abstract class entityBase {

    
    @Column (name = "status")
    private Boolean status;

    @CreationTimestamp
    @Column (name = "createat")
    private Instant createat;

    @UpdateTimestamp
    @Column (name = "updateat")
    private Instant updateat;

    @Column (name = "deletedat")
    private Instant deletedat;


}
