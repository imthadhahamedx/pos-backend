package com.devstack.POS.dto.response;

import lombok.*;

@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter
@Builder
public class StandardResponseDTO {

    private Integer code;

    private String message;

    private Object data;
}
