package com.crud.practica.Service.Impl;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.UUID;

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
   // Consulta todos los registros y los convierte a DTO.
   public  List<personResponseDto> obtenerTodo(){
      return  personRepository.findAll().stream().map(this::Respuesta).toList();
   }

   // Convierte una entidad en su DTO de respuesta.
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
   // Busca por UUID y lanza una excepción si el registro no existe.
   public  personResponseDto obtenerId(UUID id){
      person person = personRepository.findById(id)
      .orElseThrow(() -> new NoSuchElementException("no se encontro la persona con ID"+ id));
      return  Respuesta(person);
   }

   @Override
   // Copia los datos a una entidad nueva, la guarda y devuelve su DTO.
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
   // Busca el registro, cambia sus datos y guarda el resultado.
   public  personResponseDto actulizar(UUID id, personRequestDto requestDto){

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
    // Pide al repositorio borrar el registro por UUID.
    public  void  eliminar(UUID id){
       personRepository.deleteById(id);

    }
   
  
}
