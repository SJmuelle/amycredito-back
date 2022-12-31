package com.pkg.spring.msvc.creditos.entity.general.IdClass;

import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.Objects;

@AllArgsConstructor
@NoArgsConstructor
public class GenericId implements Serializable{

    private String table;
    private String code;

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        GenericId genericId = (GenericId) o;
        return Objects.equals(table, genericId.table) && Objects.equals(code, genericId.code);
    }

    @Override
    public int hashCode() {
        return Objects.hash(table, code);
    }
}
