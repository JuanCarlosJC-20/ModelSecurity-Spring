package com.crud.practica.Controller;

import java.util.List;
import java.util.UUID;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.crud.practica.Dto.Request.personRequestDto;
import com.crud.practica.Dto.Response.personResponseDto;
import com.crud.practica.Service.personServices;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("api/v1/person")
@RequiredArgsConstructor
public class personController {

    private final personServices personService;

    // Devuelve la lista de registros.
    @GetMapping("/")
    public  List<personResponseDto> obtener(){
       return personService.obtenerTodo();
    }

    // Lee el UUID de la ruta y devuelve el registro.
    @GetMapping("/{id}")
    public  personResponseDto obtenrId(@PathVariable UUID id){
        return   personService.obtenerId(id);
    }

    // Valida el JSON y delega la creación al servicio.
    @PostMapping("/")
    public   personResponseDto crear(@Valid @RequestBody  personRequestDto requestDto)
    {
        return  personService.crear(requestDto);
    }

    // Valida los datos y solicita actualizar el registro identificado por el UUID.
    @PutMapping("/{id}")
    public  personResponseDto actualizar(@PathVariable UUID id,@Valid  @RequestBody  personRequestDto requestDto)
    {
       return  personService.actulizar(id, requestDto);
    }

    // Lee el UUID y solicita el borrado al servicio.
    @DeleteMapping("/{id}")
    public  void eliminar(@PathVariable UUID id)
    {
        personService.eliminar(id);
    }

   
}
