package com.crud.practica.Dto.Request;


import jakarta.validation.constraints.Email;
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
// Datos que recibe y valida la API para guardar una persona.
public class personRequestDto {
    // @NotNull        // No puede ser null
    //@NotBlank       // No puede ser null, vacío o solo espacios (String)
    //@NotEmpty       // No puede ser null o vacío (Strings, Collections)
    //@Size(min=, max=)  // Tamaño mínimo/máximo
    //@Min(value)     // Valor mínimo (números)
    //@Max(value)     // Valor máximo (números)
    //@Email          // Debe ser email válido
    //@Pattern(regexp="")  // Debe coincidir con expresión regular
    //@Past           // Fecha en el pasado
    //@Future         // Fecha en el futuro
    //@Positive       // Número positivo
    //@PositiveOrZero // Número positivo o cero
    //@DecimalMin     // Valor decimal mínimo
    //@DecimalMax     // Valor decimal máximo

    @NotBlank(message = "porfavor llenar este campo con su nombre sin espacios.")
    @Size(min = 2, max = 30, message = "minimo 2 caracteres y maximo 30 para el nombre")
    private  String name;

    @NotBlank(message = "porfavor llenar este campo, sin espacios.")
    @Size(min = 2, max = 30, message = "minimo 2 caracteres y maximo 30 para el apellido")
    private String LastName;

    @NotBlank 
    @Email(message = "error, formato de email no valido")
    @Size(max = 30)
    private String email;

    @Size(max = 15)
    @NotBlank 
    private  String phonenumber;

    
    @NotBlank
    private  String city;
    
    @NotBlank
    private String country;


}
