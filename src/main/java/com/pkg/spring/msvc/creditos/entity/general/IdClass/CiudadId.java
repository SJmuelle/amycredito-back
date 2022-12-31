package com.pkg.spring.msvc.creditos.entity.general.IdClass;

import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.Objects;

@AllArgsConstructor
@NoArgsConstructor
public class CiudadId implements Serializable {

    private String id;
    private String departamentoId;

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        CiudadId ciudadId = (CiudadId) o;
        return Objects.equals(id, ciudadId.id) && Objects.equals(departamentoId, ciudadId.departamentoId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, departamentoId);
    }
}
