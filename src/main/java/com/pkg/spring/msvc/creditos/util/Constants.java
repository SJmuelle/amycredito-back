package com.pkg.spring.msvc.creditos.util;

public class Constants {
    public static class App{

        public static final  String VERSION = "/v1";

    }
    public static class EstadoReg{
        public static final  String REG_ACTIVO = "A";
        public static final  String REG_INACTIVO = "I";
    }
    public static class Name{

        public static final String AUTHORIZATION = "Authorization";
        public static final String BEARER ="Bearer ";
        public static final String GRANT_TYPE="grant_type";
        public static final String GRANT_TYPE_PASSWORD="password";
        public static final String USER_NAME ="username";
        public static final String PASSWORD ="password";
    }
    public static class Msg{
        public static final String NOT_FOUND = "No se encontro información.";
        public static final String NOT_FOUND_FORMAT = "No se encontro información %1";
        public static final String CONFLICT = "Se encontro un registro con la información ingresada.";
        public static final String GET_INFO = "Registro obtenidos exitosamente";
        public static final String SAVE = "Registro creado exitosamente.";
        public static final String UPDATE ="Registro actualizado exitosamente.";
    }
}
