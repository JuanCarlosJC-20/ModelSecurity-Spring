package com.crud.practica.Dto.Response;

import java.util.UUID;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
// Datos de usuario que devuelve la API.
public class userResponseDto {

    private UUID id;
    private String userName;
}
