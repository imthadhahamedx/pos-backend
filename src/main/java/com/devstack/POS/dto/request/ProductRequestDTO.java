package com.devstack.POS.dto.request;

import jakarta.validation.constraints.*;
import lombok.*;

@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter
@ToString
public class ProductRequestDTO {

    @NotBlank(message = "Description is Required")
    @Size(min = 5, max = 255, message = "Description should be between 5 and 255 characters")
    @Pattern(regexp = "^[a-zA-Z0-9\\s.,\\-]+$", message = "Description should contain only letters, numbers and spaces")
    private String description;

    @Positive(message = "Unit price should be a positive value")
    @DecimalMin(value = "0.01", message = "Unit price value is at least 0.01")
    @DecimalMax(value = "9,999,999.99", message = "Unit price value is not more than 9,999,999.99")
    private Double unitPrice;

    @Min(value = 0 , message = "Qty not be negative")
    @Max(value = 100000 , message = "Qty should not be more than 100000")
    private Integer qtyOnHand;

}
