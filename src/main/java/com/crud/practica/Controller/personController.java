package com.crud.practica.Controller;

import java.util.List;
import java.util.NoSuchElementException;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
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

    @GetMapping("/")
    public List<personResponseDto> obtenertodo() {
        return personService.obtenerTodo();
    }

    @GetMapping("/{id}")
    public personResponseDto obtenerID(@PathVariable Integer id) {
        return personService.obtenerId(id);
    }

    @PostMapping("/")
    public ResponseEntity<personResponseDto> guardar(@Valid @RequestBody personRequestDto dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(personService.crear(dto));
    }

    @PutMapping("/{id}")
    public personResponseDto actualizar(@PathVariable Integer id,
            @Valid @RequestBody personRequestDto dto) {
        return personService.actulizar(id, dto);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Integer id) {
        personService.eliminar(id);
        return ResponseEntity.noContent().build();
    }

    @ExceptionHandler(NoSuchElementException.class)
    public ResponseEntity<Void> personaNoEncontrada() {
        return ResponseEntity.notFound().build();
    }
}
