package com.testJava.demo.controller;

import com.testJava.demo.dto.PersonaRequest;
import com.testJava.demo.dto.RespuestaServicioDto;
import com.testJava.demo.entity.PersonaEntity;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.testJava.demo.service.PersonaService;

import java.util.Date;
import java.util.List;

@RestController
@RequestMapping("/api/persona")
@AllArgsConstructor
public class PersonaController {
    private final PersonaService personaService;

    @PostMapping("/crear-persona")
    public ResponseEntity<Object> createPersona(@RequestBody PersonaRequest personaRequest){
        PersonaEntity personaEntity = new PersonaEntity();
        personaEntity.setNombre(personaRequest.getNombre());
        personaEntity.setPuesto(personaRequest.getPuesto());
        personaEntity.setSueldo(personaRequest.getSueldo());
        personaEntity.setApellido(personaRequest.getApellido());
        personaEntity.setFechaNacimiento(personaRequest.getFechaNacimiento());
        PersonaEntity persona = personaService.createPersona(personaEntity);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(RespuestaServicioDto.builder()
                        .statusCode(HttpStatus.CREATED.value())
                        .data(persona)
                        .message("")
                        .timestamp(new Date())
                        .build());
    }

    @PutMapping("/actualizar-persona")
    public ResponseEntity<Object> updatePersona(@RequestBody PersonaEntity personaEntity){
        PersonaEntity persona = personaService.updatePersona(personaEntity);
        if(persona.getId() > 0){
            return ResponseEntity.status(HttpStatus.OK)
                    .body(RespuestaServicioDto.builder()
                            .statusCode(HttpStatus.OK.value())
                            .data(persona)
                            .message("")
                            .timestamp(new Date())
                            .build());
        }else{
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(RespuestaServicioDto.builder()
                            .statusCode(HttpStatus.NOT_FOUND.value())
                            .data("")
                            .message("No se realizaron actualizaciones")
                            .timestamp(new Date())
                            .build());
        }

    }

    @DeleteMapping("/eliminar-persona")
    public ResponseEntity<Object> deletePersona(@RequestParam(name = "id") int id){
        boolean resultado = personaService.deletePersona(id);
        if(resultado){
            return ResponseEntity.status(HttpStatus.NO_CONTENT)
                    .body(RespuestaServicioDto.builder()
                            .statusCode(HttpStatus.NO_CONTENT.value())
                            .data("")
                            .message("")
                            .timestamp(new Date())
                            .build());
        }else{
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(RespuestaServicioDto.builder()
                            .statusCode(HttpStatus.NOT_FOUND.value())
                            .data("")
                            .message("No se realizaron eliminaciones")
                            .timestamp(new Date())
                            .build());
        }

    }

    @GetMapping("/personas")
    public ResponseEntity<Object> listPersonas(){
        List<PersonaEntity> personaEntities = personaService.listPersonas();
        if(!personaEntities.isEmpty()) {
            return ResponseEntity.status(HttpStatus.OK)
                    .body(RespuestaServicioDto.builder()
                            .statusCode(HttpStatus.OK.value())
                            .data(personaEntities)
                            .message("")
                            .timestamp(new Date())
                            .build());
        }else{
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(RespuestaServicioDto.builder()
                            .statusCode(HttpStatus.NOT_FOUND.value())
                            .data(personaEntities)
                            .message("No hay resultados")
                            .timestamp(new Date())
                            .build());
        }
    }
}
