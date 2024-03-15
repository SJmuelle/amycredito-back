package com.pkg.spring.msvc.creditos.services.finanza;

import com.pkg.spring.msvc.creditos.dto.finanza.IInfoCausacionCredito;
import com.pkg.spring.msvc.creditos.dto.finanza.InterfazIntegracionDto;
import com.pkg.spring.msvc.creditos.dto.general.RespuestasDto;
import com.pkg.spring.msvc.creditos.dto.security.JwtUsuario;
import com.pkg.spring.msvc.creditos.entity.finanza.InterfazIntegracion;
import com.pkg.spring.msvc.creditos.interfaces.finanza.InterfazIntegracionInterfaz;
import com.pkg.spring.msvc.creditos.repository.finanza.InterfazIntegracionRepository;
import com.pkg.spring.msvc.creditos.util.general.Constants;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;


@Service
@RequiredArgsConstructor
public class InterfazIntegracionService implements InterfazIntegracionInterfaz {
    private final InterfazIntegracionRepository repository;

    @Override
    public ResponseEntity<RespuestasDto> getAll() {
        List<InterfazIntegracion> interfazDB = repository.findAll();
        if (interfazDB.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(RespuestasDto.builder()
                    .validate(false)
                    .status(HttpStatus.NOT_FOUND.value())
                    .msg(Constants.Msg.NOT_FOUND + " interfaz de integracion")
                    .build());
        }

        return ResponseEntity.ok(RespuestasDto.builder()
                .validate(true)
                .status(HttpStatus.OK.value())
                .msg(Constants.Msg.SAVE)
                .data(interfazDB).build());
    }

    @Override
    public ResponseEntity<RespuestasDto> save(InterfazIntegracionDto item, JwtUsuario user) {
        List<InterfazIntegracion> lista = repository.findAll();
        InterfazIntegracion interfazDB = new InterfazIntegracion();
        if(!Objects.isNull(lista) && lista.size() > 0){
            interfazDB = lista.get(0);
        }
        interfazDB.setPrestamoCuentaDebito(item.getPrestamoCuentaDebito());
        interfazDB.setPrestamoCuentaCredito(item.getPrestamoCuentaCredito());
        interfazDB.setInteresCuentaDebito(item.getInteresCuentaDebito());
        interfazDB.setInteresCuentaCredito(item.getInteresCuentaCredito());
        interfazDB.setAbonoCapitalDebito(item.getAbonoCapitalDebito());
        interfazDB.setAbonoCapitalCredito(item.getAbonoCapitalCredito());
        interfazDB.setAbonoInteresDebito(item.getAbonoInteresDebito());
        interfazDB.setAbonoInteresCredito(item.getAbonoInteresCredito());

        return ResponseEntity.ok(RespuestasDto.builder()
                .validate(true)
                .status(HttpStatus.OK.value())
                .msg(Constants.Msg.SAVE)
                .data(repository.save(interfazDB)).build());
    }

    @Override
    public ResponseEntity<RespuestasDto> getInfoIntegracion(String tipoProceso, JwtUsuario user) {
        List<IInfoCausacionCredito> lista = repository.getInfoIntegracion(tipoProceso);
        if (lista.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(RespuestasDto.builder()
                            .validate(false)
                            .status(HttpStatus.NOT_FOUND.value())
                            .msg(Constants.Msg.NOT_FOUND + " de proceso integracion.")
                            .build());
        }

        return ResponseEntity.ok(RespuestasDto.builder()
                .validate(true)
                .status(HttpStatus.OK.value())
                .msg(Constants.Msg.GET_INFO)
                .data(lista).build());
    }
}
