package com.pkg.spring.msvc.creditos.util.general;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.pkg.spring.msvc.creditos.dto.general.RespuestasDto;
import com.pkg.spring.msvc.creditos.emuns.FormatoFechaEmun;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;
import org.springframework.http.HttpStatus;
import org.springframework.validation.BindingResult;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.text.SimpleDateFormat;
import java.util.Base64;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;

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

    public static boolean createMkdir(String paths){
        try {
            File f = new File(paths);
            if (!f.exists()) {
                if (paths.indexOf(".") > 0) {
                    f.getParentFile().mkdirs();
                } else {
                    f.mkdir();
                }
            }
            return true;
        } catch (Exception e) {
            Logger.getLogger(Common.class.getName()).log(Level.SEVERE, null, e);
        }
        return false;
    }

    public static boolean convertBase64ToFile(String ruta, String base64) {
        try (FileOutputStream fop = new FileOutputStream(new File(ruta))) {
            byte[] decodedBytes = Base64.getDecoder().decode(base64);
            fop.write(decodedBytes);
            fop.flush();
            return true;
        } catch (IOException ex) {
            Logger.getLogger(Common.class.getName()).log(Level.SEVERE, null, ex);
        } catch (Exception ex) {
            Logger.getLogger(Common.class.getName()).log(Level.SEVERE, null, ex);
        }
        return false;
    }

    public static String convertFileToBase64(String ruta) {
        try {
            byte fileData[] = Base64.getEncoder().encode(Files.readAllBytes(Paths.get(ruta)));
            return new String(fileData);

        } catch (IOException ex) {
            Logger.getLogger(Common.class.getName()).log(Level.SEVERE, null, ex);
        }
        return "";
    }

    public static void deleteFile(String ruta) {
        try {
            Files.delete(Paths.get(ruta));
        } catch (IOException ex) {
            Logger.getLogger(Common.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    public static Boolean validateExtToFile(String fileType) {
        Map<String, String> mimeTypeMap = new HashMap<>();
        mimeTypeMap.put("pdf", "data:application/pdf");
        mimeTypeMap.put("doc", "data:application/msword");
        mimeTypeMap.put("docx", "data:application/octet-stream");
        mimeTypeMap.put("xlsx", "data:application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
        mimeTypeMap.put("xls", "data:application/vnd.ms-excel");
        mimeTypeMap.put("jpg", "data:image/jpeg");
        mimeTypeMap.put("png", "data:image/png");
        mimeTypeMap.put("pgp", "data:application/octet-stream");
        return mimeTypeMap.containsKey(fileType);
    }
    public static double potencia(double valor1, double valor2){
        double result =1;
        for (int i=1; i <= valor2; i++){
            result = result * valor1;
        }
        return result;
    }

    public static double valorTasaMensual(double valor){
        return (Math.pow((1+valor/12),(1/1))-1);
    }

    public static String getFechaMod(Date fecha, FormatoFechaEmun fechaEmun){
        SimpleDateFormat sf = new SimpleDateFormat(fechaEmun.getFormat());
        return sf.format(fecha);
    }
    public static double redondear4Decimales(double number){
        BigDecimal bd = new BigDecimal(number);
        return bd.setScale(4, RoundingMode.HALF_UP).doubleValue();
    }

    public static Integer getDaysDiffDate(Date ini, Date fin){
        long diff = fin.getTime() - ini.getTime();

        TimeUnit time = TimeUnit.DAYS;
        Long diffrence = time.convert(diff, TimeUnit.MILLISECONDS);
        return diffrence.intValue();
    }


    public static String getCodigoOTP() {
        try {
            StringBuilder cadena = new StringBuilder();
            SecureRandom number = SecureRandom.getInstance("SHA1PRNG");
            for (int i = 0; i < 6; i++) {
                cadena.append(Long.toString(number.nextInt(6)));
            }
            return cadena.toString();
        } catch (NoSuchAlgorithmException e) {
            return null;
        }
    }
}
