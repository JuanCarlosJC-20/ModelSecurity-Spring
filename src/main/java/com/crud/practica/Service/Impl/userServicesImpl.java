package com.crud.practica.Service.Impl;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.UUID;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.crud.practica.Dto.Request.userRequestDto;
import com.crud.practica.Dto.Response.userResponseDto;

import com.crud.practica.Model.user;
import com.crud.practica.Repository.usuarioRepository;
import com.crud.practica.Service.usuarioServices;

import lombok.AllArgsConstructor;

@Service 
@AllArgsConstructor 
public class userServicesImpl implements usuarioServices {

    private final usuarioRepository uRepository;
    private  final PasswordEncoder passwordEncoder;

    @Override 
    // Consulta todos los registros y los convierte a DTO.
    public List<userResponseDto> obtenerTodo()
    {
       return  uRepository.findAll().stream().map(this::respuesta).toList();
    }

    // Convierte una entidad en su DTO de respuesta.
    private  userResponseDto respuesta(user user)
    {
        return new userResponseDto(
            user.getId_user(),
            user.getUserName()
        );
    }

    @Override 
    // Busca por UUID y lanza una excepción si el registro no existe.
    public  userResponseDto obtenerId(UUID id)
    {
        user user= uRepository.findById(id)
        .orElseThrow(() -> new NoSuchElementException("no se encontro este usaurio"));
        return  respuesta(user);

    }

    @Override 
    // Copia los datos a una entidad nueva, la guarda y devuelve su DTO.
    public  userResponseDto crear(userRequestDto requestDto)
    {
       user objetoUser = new user();
       
       objetoUser.setUserName(requestDto.getUserName());
       String hash = passwordEncoder.encode(requestDto.getPassword());
       objetoUser.setPassword(hash);

       var guardar = uRepository.save(objetoUser);
       return  respuesta(guardar);
       
    }

    @Override
    // Busca el registro, cambia sus datos y guarda el resultado.
    public  userResponseDto actulizar(UUID id, userRequestDto uRequestDto)
    {
        var person = uRepository.findById(id)
        .orElseThrow(()-> new NoSuchElementException("no se encontro este usuario con id :"+id));
        person.setUserName(uRequestDto.getUserName());
        String hash = passwordEncoder.encode(uRequestDto.getPassword());
        person.setPassword(hash);

        var actulizar = uRepository.save(person);
        return respuesta(actulizar);
    }


    @Override 
    // Pide al repositorio borrar el registro por UUID.
    public  void  eliminar(UUID id)
    {
        uRepository.deleteById(id);
    }



}
