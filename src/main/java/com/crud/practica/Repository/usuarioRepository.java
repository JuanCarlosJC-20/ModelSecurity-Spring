package com.crud.practica.Repository;

import org.springframework.data.jpa.repository.JpaRepository;


import com.crud.practica.Model.user;


public interface usuarioRepository extends  JpaRepository<user, Integer> {

}
