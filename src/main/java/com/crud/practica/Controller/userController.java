package com.crud.practica.Controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.crud.practica.Dto.Request.userRequestDto;
import com.crud.practica.Dto.Response.userResponseDto;
import com.crud.practica.Service.usuarioServices;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import java.util.List;
import java.util.UUID;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PutMapping;




@RestController 
@RequestMapping("api/v1/users")
@RequiredArgsConstructor
public class userController {

    private  final usuarioServices uServices;

    // Devuelve la lista de registros.
    @GetMapping("/")
    public List<userResponseDto> obtenerTodo()
    {
        return uServices.obtenerTodo();
    }

    // Lee el UUID de la ruta y devuelve el registro.
    @GetMapping("/{id}")
    public userResponseDto obtenerId(@PathVariable UUID id)
    {
        return  uServices.obtenerId(id);
    }

    // Valida el JSON y delega la creación al servicio.
    @PostMapping("/")
    public userResponseDto crear(@Valid @RequestBody  userRequestDto requestDto) 
    {
        return uServices.crear(requestDto);
    }

    // Valida los datos y solicita actualizar el registro identificado por el UUID.
    @PutMapping("/{id}")
    public userResponseDto actualizar(@PathVariable  UUID id,@Valid @RequestBody userRequestDto uRequestDto)
    {
        return uServices.actulizar(id, uRequestDto);
    }

    // Lee el UUID y solicita el borrado al servicio.
    @DeleteMapping("/{id}")
    public  void elimina(@PathVariable UUID id)
    {
        uServices.eliminar(id);
    }
    
    

}
