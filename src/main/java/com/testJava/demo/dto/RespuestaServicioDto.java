package com.testJava.demo.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.SuperBuilder;
import org.springframework.http.HttpStatus;

@Getter
@Setter
@SuperBuilder
@JsonIgnoreProperties(ignoreUnknown = true)
public class RespuestaServicioDto extends BaseRespuestaDto {

    private Object data;

    public RespuestaServicioDto(Object data) {
        super(HttpStatus.OK.value(), "Operación exitosa"); // statusCode y message se asignan por defecto
        this.data = data;
    }


}