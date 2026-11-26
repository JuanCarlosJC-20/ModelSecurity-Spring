package com.crud.practica.Service.Impl;

import java.util.List;
import java.util.NoSuchElementException;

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

    @Override 
    public List<userResponseDto> obtenerTodo()
    {
       return  uRepository.findAll().stream().map(this::respuesta).toList();
    }

    private  userResponseDto respuesta(user user)
    {
        return new userResponseDto(
            user.getId_user(),
            user.getUserName()
        );
    }

    @Override 
    public  userResponseDto obtenerId(Integer id)
    {
        user user= uRepository.findById(id)
        .orElseThrow(() -> new NoSuchElementException("no se encontro este usaurio"));
        return  respuesta(user);

    }

    @Override 
    public  userResponseDto crear(userRequestDto requestDto)
    {
       user objetoUser = new user();
       objetoUser.setUserName(requestDto.getUserName());
       objetoUser.setPassword(requestDto.getPassword());

       var guardar = uRepository.save(objetoUser);
       return  respuesta(guardar);
       
    }

    @Override
    public  userResponseDto actulizar(Integer id, userRequestDto uRequestDto)
    {
        var person = uRepository.findById(id)
        .orElseThrow(()-> new NoSuchElementException("no se encontro este usuario con id :"+id));
        person.setUserName(uRequestDto.getUserName());
        person.setPassword(uRequestDto.getPassword());

        var actulizar = uRepository.save(person);
        return respuesta(actulizar);
    }


    @Override 
    public  void  eliminar(Integer id)
    {
        uRepository.deleteById(id);
    }



}
