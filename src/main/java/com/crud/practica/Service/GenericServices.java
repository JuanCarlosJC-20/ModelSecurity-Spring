package com.crud.practica.Service;

import java.util.List;

public interface GenericServices<RequestDto, ResponseDto, id> {
    /**
     * Obtener todos los registros
     */
    List<ResponseDto> obtenerTodo();
     /**
     * Buscar por ID    
     */
    ResponseDto obtenerId(id id);
     /**
     * Crear un nuevo registro
     */
    ResponseDto crear(RequestDto dto);
    /**
     * Actualizar un registro existente
     */
    ResponseDto actulizar(id id, RequestDto dto);
     /**
     * Eliminar un registro
     */
    void eliminar(id id);

}
