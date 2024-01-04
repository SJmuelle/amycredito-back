package com.pkg.spring.msvc.creditos.emuns;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum FormatoFechaEmun {
    YYYYMM("YYYYMM");
    public final String format;

}
