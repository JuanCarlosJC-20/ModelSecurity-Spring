package com.crud.practica.Dto.Response;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


@AllArgsConstructor 
@NoArgsConstructor 
@Getter 
@Setter 
public class personResponseDto {
    
    
   private  Integer id;

    private  String name;

    private String LastName;

  
    private String email;

    private  String phonenumber;

    private  String city;
    
    private String country;
}
