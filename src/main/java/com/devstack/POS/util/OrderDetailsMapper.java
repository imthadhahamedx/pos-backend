package com.devstack.POS.util;

import com.devstack.POS.entity.OrderDetailsEntity;
import com.devstack.POS.entity.OrderEntity;
import com.devstack.POS.entity.ProductEntity;
import org.springframework.stereotype.Component;

@Component
public class OrderDetailsMapper {

    public OrderDetailsEntity toOrderDetailsEntity(
            OrderEntity orderEntity, ProductEntity productEntity, double unitPrice, int qty){

        return OrderDetailsEntity.builder()
                .order(orderEntity)
                .product(productEntity)
                .unitPrice(unitPrice)
                .qty(qty)
                .build();
    }
}
