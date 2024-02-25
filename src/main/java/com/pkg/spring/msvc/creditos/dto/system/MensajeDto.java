package com.pkg.spring.msvc.creditos.dto.system;

import lombok.*;


@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class MensajeDto {
    private String asunto;
    private String correo;
    private Integer intentos;
    private Boolean html;
    private String text;
    private Boolean adjunto;
    private String archivo;
    private String estado;

}
