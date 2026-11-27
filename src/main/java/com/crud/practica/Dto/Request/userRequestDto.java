package com.crud.practica.Dto.Request;


import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter 
@Setter 
@AllArgsConstructor 
@NoArgsConstructor 
// Datos que recibe y valida la API para guardar un usuario.
public class userRequestDto {

    @NotBlank(message = "porfavor llenar este campo, sin espacios.") 
    @Size(min = 2, max = 30, message = "minimo 2 caracteres y maximo 30 para el nombre de usuario")
    private  String userName;
    @NotBlank(message = "porfavor llenar este campo, sin espacios.")
    private String password;

}
