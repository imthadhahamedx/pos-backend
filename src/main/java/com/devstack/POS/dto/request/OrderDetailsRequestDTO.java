package com.devstack.POS.dto.request;

import jakarta.validation.constraints.*;
import lombok.*;

import java.util.UUID;


@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter
@ToString
public class OrderDetailsRequestDTO {

    @NotBlank(message = "Product id is required")
    private UUID productId;

    @Min(value = 1 , message = "Quantity should be at least 1")
    @Max(value = 1000 , message = "Quantity should not be more than 1000")
    private Integer qty;

    @Positive(message = "Unit price should be a positive value")
    @DecimalMin(value = "0.01", message = "Unit price value is at least 0.01")
    @DecimalMax(value = "9,999,999.99", message = "Unit price value is not more than 9,999,999.99")
    private Double unitPrice;
}
