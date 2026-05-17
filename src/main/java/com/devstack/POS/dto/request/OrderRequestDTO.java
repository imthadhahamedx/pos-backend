package com.devstack.POS.dto.request;

import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import lombok.*;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter
@ToString
public class OrderRequestDTO {

    @NotBlank(message = "Date is Required")
    @PastOrPresent(message = "Date should be a future date")
    private LocalDate date;

    @NotBlank(message = "Customer id is required")
    private UUID customerId;

    @NotNull(message = "Order details not be null")
    @NotEmpty(message = "Order details should be at least 1 product")
    @Size(max = 100 , message = "Order should not be more than 100 products")
    @Valid
    private List<OrderDetailsRequestDTO> details;

}
