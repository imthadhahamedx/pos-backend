package com.devstack.POS.util;

import com.devstack.POS.dto.request.CustomerRequestDTO;
import com.devstack.POS.dto.response.CustomerResponseDTO;
import com.devstack.POS.entity.CustomerEntity;
import com.devstack.POS.exception.ValidationException;
import org.springframework.stereotype.Component;

@Component
public class CustomerMapper {

    public CustomerEntity toCustomerEntity(CustomerRequestDTO dto){
       if(dto==null) throw new ValidationException("Customer not found");

       return CustomerEntity.builder()
               .name(dto.getName())
               .address(dto.getAddress())
               .salary(dto.getSalary())
               .build();
    }

    public CustomerResponseDTO toCustomerResponseDTO(CustomerEntity customerEntity){
        if(customerEntity==null) throw new ValidationException("Customer entity not found");

        return CustomerResponseDTO.builder()
                .id(customerEntity.getId())
                .name(customerEntity.getName())
                .address(customerEntity.getAddress())
                .salary(customerEntity.getSalary())
                .build();
    }
}
