package com.devstack.POS.dto.response;

import lombok.*;

import java.util.UUID;

@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter
@ToString
@Builder
public class ProductResponseDTO {

    private UUID id;

    private String description;

    private Double unitPrice;

    private Integer qtyOnHand;
}
