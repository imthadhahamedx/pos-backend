package com.devstack.POS.util;

import com.devstack.POS.dto.request.OrderDetailsRequestDTO;
import com.devstack.POS.dto.request.OrderRequestDTO;
import com.devstack.POS.entity.CustomerEntity;
import com.devstack.POS.entity.OrderEntity;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.List;

@Component
public class OrderMapper {

    public OrderEntity toOrderEntity(
            CustomerEntity customerEntity, List<OrderDetailsRequestDTO> dto, LocalDate date){

        return OrderEntity.builder()
                .customer(customerEntity)
                .totalCost(totalCostCalculate(dto))
                .date(date)
                .build();
    }

    public double totalCostCalculate(List<OrderDetailsRequestDTO> dtos){
        double total= 0;

        for(OrderDetailsRequestDTO dto : dtos){
            double unitPrice = dto.getUnitPrice();
            int qty = dto.getQty();

            total += qty*unitPrice;
        }
        return total;
    }
}
