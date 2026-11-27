package com.crud.practica.Service;

import java.util.UUID;

import com.crud.practica.Dto.Request.userRequestDto;
import com.crud.practica.Dto.Response.userResponseDto;


// Define el contrato CRUD para usuarios.
public interface usuarioServices  extends GenericServices<userRequestDto,userResponseDto, UUID>{

}
