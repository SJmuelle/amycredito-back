package com.pkg.spring.msvc.creditos.dto.general;


import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Builder
@Getter
@Setter
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonPropertyOrder({
        "order",
        "title",
        "subtitle"
})
public class StepsDto {
    @JsonProperty("order")
    private Integer order;
    @JsonProperty("title")
    private String title;
    @JsonProperty("subtitle")
    private String subtitle;
}
