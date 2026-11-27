package com.crud.practica.Repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;


import com.crud.practica.Model.person;


// Proporciona operaciones de base de datos para personas.
public interface personRepository extends JpaRepository<person,UUID> {

}
