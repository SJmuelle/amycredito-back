package com.pkg.spring.msvc.creditos.dto.system;

import lombok.*;


@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class HelperMail {
    private String subject;
    private String to;
    private Boolean html;
    private String text;
    private Boolean adjunto;
    private String attachment;

}
