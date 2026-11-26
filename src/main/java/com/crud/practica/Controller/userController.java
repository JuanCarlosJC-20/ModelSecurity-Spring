package com.crud.practica.Controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.crud.practica.Dto.Request.userRequestDto;
import com.crud.practica.Dto.Response.userResponseDto;
import com.crud.practica.Service.usuarioServices;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PutMapping;




@RestController 
@RequestMapping("api/v1/users")
@RequiredArgsConstructor
public class userController {

    private  final usuarioServices uServices;

    @GetMapping("/")
    public List<userResponseDto> obtenerTodo()
    {
        return uServices.obtenerTodo();
    }

    @GetMapping("/{id}")
    public userResponseDto obtenerId(@PathVariable Integer id)
    {
        return  uServices.obtenerId(id);
    }

    @PostMapping("/")
    public userResponseDto crear(@Valid @RequestBody  userRequestDto requestDto) 
    {
        return uServices.crear(requestDto);
    }

    @PutMapping("/{id}")
    public userResponseDto actualizar(@PathVariable  Integer id,@Valid @RequestBody userRequestDto uRequestDto)
    {
        return uServices.actulizar(id, uRequestDto);
    }

    @DeleteMapping("/{id}")
    public  void elimina(@PathVariable Integer id)
    {
        uServices.eliminar(id);
    }
    
    

}
