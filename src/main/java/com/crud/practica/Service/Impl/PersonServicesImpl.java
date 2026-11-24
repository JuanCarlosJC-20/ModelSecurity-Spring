package com.crud.practica.Service.Impl;

import java.util.List;
import java.util.NoSuchElementException;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.crud.practica.Dto.Request.personRequestDto;
import com.crud.practica.Dto.Response.personResponseDto;
import com.crud.practica.Model.person;
import com.crud.practica.Repository.personRepository;
import com.crud.practica.Service.personServices;

import lombok.AllArgsConstructor;

@Service 
@AllArgsConstructor 
public class PersonServicesImpl implements  personServices {

   private final personRepository personRepository;

   @Override 
   public  List<personResponseDto> obtenerTodo(){
      return  personRepository.findAll().stream().map(this::Respuesta).toList();
   }

   private personResponseDto Respuesta(person persona) {
    return new personResponseDto(
            persona.getId(),
            persona.getName(),
            persona.getLastName(),
            persona.getEmail(),
            persona.getPhonenumber(),
            persona.getCity(),
            persona.getCountry()
    );
   }

   @Override 
   public  personResponseDto obtenerId(Integer id){
      return Respuesta(buscarPersona(id));
   }
   
   @Override
   public personResponseDto crear(personRequestDto dto) {
      person persona = new person();
      copiarDatos(dto, persona);
      return Respuesta(personRepository.save(persona));
   }

   @Override
   @Transactional
   public personResponseDto actulizar(Integer id, personRequestDto dto) {
      person persona = buscarPersona(id);
      copiarDatos(dto, persona);
      return Respuesta(persona);
   }

   @Override
   @Transactional
   public void eliminar(Integer id) {
      personRepository.delete(buscarPersona(id));
   }

   private person buscarPersona(Integer id) {
      return personRepository.findById(id)
            .orElseThrow(() -> new NoSuchElementException("No existe una persona con ID " + id));
   }

   private void copiarDatos(personRequestDto dto, person persona) {
      persona.setName(dto.getName());
      persona.setLastName(dto.getLastName());
      persona.setEmail(dto.getEmail());
      persona.setPhonenumber(dto.getPhonenumber());
      persona.setCity(dto.getCity());
      persona.setCountry(dto.getCountry());
   }
}
