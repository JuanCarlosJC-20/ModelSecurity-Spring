package com.crud.practica.Repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;


import com.crud.practica.Model.user;


// Proporciona operaciones de base de datos para usuarios.
public interface usuarioRepository extends  JpaRepository<user, UUID> {

}
