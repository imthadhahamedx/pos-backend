package com.devstack.POS.util;

import com.devstack.POS.dto.request.ProductRequestDTO;
import com.devstack.POS.dto.response.ProductResponseDTO;
import com.devstack.POS.entity.ProductEntity;
import com.devstack.POS.exception.ValidationException;
import org.springframework.stereotype.Component;

@Component
public class ProductMapper {

    public ProductEntity toProductEntity(ProductRequestDTO dto){
        if(dto==null) throw new ValidationException("Product not found");

        return ProductEntity.builder()
                .description(dto.getDescription())
                .unitPrice(dto.getUnitPrice())
                .qtyOnHand(dto.getQtyOnHand())
                .build();
    }

    public ProductResponseDTO toProductResponseDTO(ProductEntity productEntity){
        if(productEntity==null) throw new ValidationException("Product entity not found");

        return ProductResponseDTO.builder()
                .id(productEntity.getProductId())
                .description(productEntity.getDescription())
                .unitPrice(productEntity.getUnitPrice())
                .qtyOnHand(productEntity.getQtyOnHand())
                .build();

    }


}
