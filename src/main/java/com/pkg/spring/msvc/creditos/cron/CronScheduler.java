package com.pkg.spring.msvc.creditos.cron;


import com.pkg.spring.msvc.creditos.dto.general.RespuestasDto;
import com.pkg.spring.msvc.creditos.dto.security.JwtUsuario;
import com.pkg.spring.msvc.creditos.interfaces.utility.MensajeInterfaz;
import com.pkg.spring.msvc.creditos.services.credit.PlanPagoService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Slf4j
@Component
public class CronScheduler {

    @Autowired
    private PlanPagoService  service;
    @Autowired
    private MensajeInterfaz mensajeInterfaz;


    //0 9,21 * * *
    //Cron expression to run a job twice a day at 9am and 9pm
    //@Scheduled(cron = "0 9,21 * * *")
  /*  @Scheduled(fixedDelay = 6000)
    public void schedulerTaskUsingCron(){
        long now = System.currentTimeMillis()/1000;
        System.out.println("INICIALIZACION DE PROCESO DE MORA -> "+ now);
        ResponseEntity<RespuestasDto> result = service.procesoCuotasEnMora(null);
        log.info("RESULTADO DE CREACION DE PRODUCTO", result.getBody());
        System.out.println("FINLALIZACION DE PROCESO DE MORA -> "+ now);
    }*/
/*
      @Scheduled(fixedDelay = 6000)
    public void schedulerTaskUsingCron(){
        long now = System.currentTimeMillis()/1000;
        System.out.println("INICIALIZACION DE PROCESO DE MORA -> "+ now);
        mensajeInterfaz.procesoEnvioCorreoMaxivos(JwtUsuario.builder().id("CRON").build());
        System.out.println("FINLALIZACION DE PROCESO DE MORA -> "+ now);
    }*/
}
