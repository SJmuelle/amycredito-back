package com.pkg.spring.msvc.creditos.util.general;

public class Constants {
    public static class App{

        public static final  String VERSION = "/v1";
        public static final  int N_MONTH = 1;
        public static final  String SI = "S";
        public static final  String NO = "N";
        public static final  String PLANTILLA = "PLANTILLA";

    }
    public static class TipoArchivo{
        public static final String PDF ="pdf";
    }
    public static class CanalEnvio{
        public static final String MAIL ="MAIL";
        public static final String WSP ="WSP";
    }
    public static class TipoUsuario{
        public static final  String CLIENTE = "C";
        public static final  String EMPLEADO = "E";
    }
    public static class RolSteps{
        public static final Long STEP_FLUJO_COMPLETO =1L;
        public static final Long STEP_FLUJO_SIN_CODEDUDOR =2L;
    }
    public static class Generic {
        public static final  String TABLE_TIPO_REFERENCIA = "TIPO-REFERENCIA";
        public static final  String TABLE_CARDS_ESTADOS = "CARDS-ESTADOS";

    }
    public static class EstadoReg{
        public static final  String REG_ACTIVO = "A";
        public static final  String REG_INACTIVO = "I";
    }
    public static class EstadoCredito {
        public static final String EN_PROCESO = "EP";
        public static final String PENDIENTE_DESEMBOLSO = "PD";
        public static final String DOCUMENTOS_REQUERIDOS = "DR";
        public static final String DESEMBOLSADO = "DE";
    }
    public static class EstadoCuota{
        public static final  String PENDIENTE_X_PAGAR = "PP";
        public static final  String PAGO_PARCIAL = "PA";
        public static final  String PAGO_TOTAL = "PT";
        public static final  String MORA_PAGO = "MO";
    }
    public static class Name{

        public static final String AUTHORIZATION = "Authorization";
        public static final String BEARER ="Bearer ";
        public static final String GRANT_TYPE="grant_type";
        public static final String GRANT_TYPE_PASSWORD="password";
        public static final String USER_NAME ="username";
        public static final String PASSWORD ="password";
    }
    public static class FormatDate{
        public static final String DATE_SHORT="yyyy-MM-dd";
        public static final String DATE_LARGE="yyyy-MM-dd'T'HH:mm:ss'Z'";
        public static final String DATE_YYYY_MM="yyyy-MM";
    }
    public static class Msg{
        public static final String NOT_FOUND = "No se encontro información.";
        public static final String NO_CONTENT = "No se encontro información.";
        public static final String NOT_FOUND_FORMAT = "No se encontro información %s";
        public static final String CONFLICT = "Se encontro un registro con la información ingresada.";
        public static final String GET_INFO = "Registro obtenidos exitosamente";
        public static final String SAVE = "Registro creado exitosamente.";
        public static final String UPDATE ="Registro actualizado exitosamente.";
        public static final String TK_NOT_BLANK = "El token no debe estar en blanco";
        public static final String TK_NOT_NULL = "El token no debe estar nulo";
        public static final String PROCESS_FINISHED  = "Proceso Termindado";
    }
    public static class TipoEgreso{
        public static final String PLAN_PAGO = "PP";

    }
    public static class TipoDoc{
        public static final  String CEDULA_CIUDADANIA = "CC";
        public static final  String PERSONA_JURIDICA = "NIT";

    }
    public static class EstadoEnvio{
        public static final  String PENDIENTE = "PENDIENTE";
        public static final  String ENVIADO = "ENVIADO";
        public static final  String PAUSADO = "PAUSADO";

    }

    public static class PLANTILLA{
        public static final  String BIENVENIDAD = "BIENVENIDAD";
        public static final  String MORA = "MORA";
        public static final  String DESEMBOLSADO = "DESEMBOLSADO";

    }
}
