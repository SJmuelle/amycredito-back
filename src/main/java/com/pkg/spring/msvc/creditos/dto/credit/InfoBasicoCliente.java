package com.pkg.spring.msvc.creditos.dto.credit;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Builder
@Data
@AllArgsConstructor
@NoArgsConstructor
public class InfoBasicoCliente {

    private String nombreCompleto;
    private String celular;
    private String telefono;
    private double nombre_cliente;
}
