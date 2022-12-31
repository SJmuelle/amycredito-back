package com.pkg.spring.msvc.creditos.entity.credit.IdClass;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.Objects;

@AllArgsConstructor
@NoArgsConstructor
@Builder
public class TerceroId implements Serializable {
    private Long numerCredito;
    private String identificacion;
    private String tipo;

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        TerceroId terceroId = (TerceroId) o;
        return Objects.equals(numerCredito, terceroId.numerCredito) && Objects.equals(identificacion, terceroId.identificacion) && Objects.equals(tipo, terceroId.tipo);
    }

    @Override
    public int hashCode() {
        return Objects.hash(numerCredito, identificacion, tipo);
    }
}
