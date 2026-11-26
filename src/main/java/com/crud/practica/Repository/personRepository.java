package com.crud.practica.Repository;

import org.springframework.data.jpa.repository.JpaRepository;


import com.crud.practica.Model.person;


public interface personRepository extends JpaRepository<person,Integer> {

}
