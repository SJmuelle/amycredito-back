package com.pkg.spring.msvc.creditos.dto.credit;

import com.itextpdf.text.pdf.AcroFields;
import lombok.*;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Builder
@Data
@AllArgsConstructor
@NoArgsConstructor
public class InfoBasicoCliente {

    private Long numeroPagare;
    private String ciudadFecha;

    //Datos titular
    private String nombreTitular;
    private String identificacionTitular;
    private String tipoIdentificacionTitular;
    private String expedicionTitular;
    private String direccionTitular;
    private String celularTitular;
    private String calidadFirmaTitular;
    private String representanteApoderadoTitular;


    //Datos codeudor
    private String nombreCodeudor;
    private String identificacionCodeudor;
    private String tipoIdentificacionCodeudor;
    private String expedicionCodeudor;
    private String calidadFirmaCodeudor;
    private String representanteApoderadoCodeudor;


    //datos generales
    private String x;
    private String ciudadFirma;
    private String annoFirma;
    private String mesFirma;
    private String diasFirma;

    public Map<String, Object> camposMaps() {
        Map<String, Object> campos = new HashMap<>();
        for (Field f : getClass().getDeclaredFields()) {
            try {
                campos.put(f.getName(), f.get(this));
            } catch (IllegalAccessException ignored) {
            }
        }
        return campos;
    }
}
