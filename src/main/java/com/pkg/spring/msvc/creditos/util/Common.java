package com.pkg.spring.msvc.creditos.util;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.pkg.spring.msvc.creditos.dto.general.RespuestasDto;
import lombok.Getter;
import lombok.Setter;
import org.springframework.http.HttpStatus;
import org.springframework.validation.BindingResult;

import java.util.HashMap;
import java.util.Map;

@Getter @Setter
public class Common {
    public static String toJsonString(Object obj) {
        ObjectMapper objectMapper = new ObjectMapper();
        String jsonString = null;
        try {
            jsonString = objectMapper.writeValueAsString(obj);
        } catch (JsonProcessingException e) {
            e.printStackTrace();
        }
        return jsonString;
    }

    public static RespuestasDto jsonToValidate(BindingResult result){
        RespuestasDto resp;
        Map<String, String> erros =  new HashMap<>();
        result.getFieldErrors().forEach(e -> erros.put(e.getField(),  e.getDefaultMessage()));

        if(!erros.isEmpty()) {
            resp = RespuestasDto.builder()
                    .data(erros)
                    .validate(false)
                    .status(HttpStatus.BAD_REQUEST.value())
                    .msg("Validaciones")
                    .build();

            return resp;
        }

        resp = RespuestasDto.builder()
                .data(erros)
                .validate(true)
                .status(HttpStatus.BAD_REQUEST.value())
                .msg("OK")
                .build();
        return resp;
    }
}
