package com.pkg.spring.msvc.creditos.mapper.credit;


import com.pkg.spring.msvc.creditos.dto.credit.IInfoBasicoCliente;
import com.pkg.spring.msvc.creditos.dto.credit.InfoBasicoCliente;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface InfoConsultaMapper {

    InfoBasicoCliente mapToDto(IInfoBasicoCliente entity);
}
