package com.pkg.spring.msvc.creditos.dto.general;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import javax.annotation.processing.Generated;

@Builder
@Getter @Setter
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonPropertyOrder({
        "validate",
        "data",
        "status",
        "msg"
})
@Generated("jsonschema")
public class RespuestasDto {

    @JsonProperty("validate")
    private Boolean validate;
    @JsonProperty("data")
    private Object data;
    @JsonProperty("status")
    private int status;
    @JsonProperty("msg")
    private String msg;
}
