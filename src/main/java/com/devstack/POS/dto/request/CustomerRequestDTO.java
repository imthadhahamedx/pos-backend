package com.devstack.POS.dto.request;

import jakarta.validation.constraints.*;
import lombok.*;

@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter
@ToString
public class CustomerRequestDTO {

    @NotBlank(message = "Name is Required")
    @Size(min = 3 , max = 100 , message = "Name should be between 3 and 100 characters")
    @Pattern(regexp = "^[a-zA-Z\\s]+$" , message = "Name should contain only letters and spaces")
    private String name;

    @NotBlank(message = "Address is Required")
    @Size(min = 5 , max = 255 , message = "Address should be between 5 and 255 characters")
    private String address;

    @Positive(message = "Salary should be a positive value")
    @DecimalMin(value = "0.01" , message = "Salary value is at least 0.01")
    @DecimalMax(value = "9,999,999.99" , message = "Salary value is not more than 9,999,999.99")
    private Double salary;
}
