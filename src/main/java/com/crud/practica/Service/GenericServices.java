package com.crud.practica.Service;

import java.util.List;

// Define las operaciones comunes del CRUD.
public interface GenericServices<RequestDto, ResponseDto, UUID> {
    /**
     * Obtener todos los registros
     */
    List<ResponseDto> obtenerTodo();
     /**
     * Buscar por ID    
     */
    ResponseDto obtenerId(UUID id);
     /**
     * Crear un nuevo registro
     */
    ResponseDto crear(RequestDto dto);
    /**
     * Actualizar un registro existente
     */
    ResponseDto actulizar(UUID id, RequestDto dto);
     /**
     * Eliminar un registro
     */
    void eliminar(UUID id);

}
