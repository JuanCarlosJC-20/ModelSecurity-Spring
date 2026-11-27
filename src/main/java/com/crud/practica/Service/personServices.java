package com.crud.practica.Service;


import java.util.UUID;

import com.crud.practica.Dto.Request.personRequestDto;
import com.crud.practica.Dto.Response.personResponseDto;

// Define el contrato CRUD para personas.
public interface personServices extends GenericServices<personRequestDto,personResponseDto, UUID >  {

 

}
