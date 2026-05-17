package com.devstack.POS.dto.response;

import lombok.*;

import java.util.UUID;

@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter
@ToString
@Builder
public class CustomerResponseDTO {

    private UUID id;

    private String name;

    private String address;

    private Double salary;
}
