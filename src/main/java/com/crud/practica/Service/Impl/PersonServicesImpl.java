package com.crud.practica.Service.Impl;

import java.util.List;
import java.util.NoSuchElementException;

import org.springframework.stereotype.Service;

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
            persona.getLastname(),
            persona.getEmail(),
            persona.getPhonenumber(),
            persona.getCity(),
            persona.getCountry()
    );
   }

   @Override 
   public  personResponseDto obtenerId(Integer id){
      person person = personRepository.findById(id)
      .orElseThrow(() -> new NoSuchElementException("no se encontro la persona con ID"+ id));
      return  Respuesta(person);
   }

   @Override
   public personResponseDto crear(personRequestDto requestDto){
      person objetopersona = new person();
      objetopersona.setName(requestDto.getName());
      objetopersona.setLastname(requestDto.getLastName());
      objetopersona.setCity(requestDto.getCity());
      objetopersona.setCountry(requestDto.getCountry());
      objetopersona.setPhonenumber(requestDto.getPhonenumber());
      objetopersona.setEmail(requestDto.getEmail());
      
      person guardar = personRepository.save(objetopersona);
      return  Respuesta(guardar);

   }

   @Override 
   public  personResponseDto actulizar(Integer id, personRequestDto requestDto){

         person objetopersona = personRepository.findById(id).
         orElseThrow(() -> new NoSuchElementException("no se encontro la persona con ese ID" + id)); 
         objetopersona.setName(requestDto.getName());
         objetopersona.setLastname(requestDto.getLastName());
         objetopersona.setCity(requestDto.getCity());
         objetopersona.setCountry(requestDto.getCountry());
         objetopersona.setPhonenumber(requestDto.getPhonenumber());
         objetopersona.setEmail(requestDto.getEmail());

         person actulizar = personRepository.save(objetopersona);
      return  Respuesta(actulizar);
      
   }

   @Override 
    public  void  eliminar(Integer id){
       personRepository.deleteById(id);

    }
   
  
}
