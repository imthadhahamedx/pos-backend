package com.devstack.POS.service.impl;

import com.devstack.POS.dto.request.OrderDetailsRequestDTO;
import com.devstack.POS.dto.request.OrderRequestDTO;
import com.devstack.POS.entity.CustomerEntity;
import com.devstack.POS.entity.OrderEntity;
import com.devstack.POS.entity.ProductEntity;
import com.devstack.POS.exception.EntryNotFoundException;
import com.devstack.POS.exception.ValidationException;
import com.devstack.POS.repository.CustomerRepository;
import com.devstack.POS.repository.OrderDetailsRepository;
import com.devstack.POS.repository.OrderRepository;
import com.devstack.POS.repository.ProductRepository;
import com.devstack.POS.service.OrderService;
import com.devstack.POS.util.OrderDetailsMapper;
import com.devstack.POS.util.OrderMapper;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class OrderServiceImpl implements OrderService {

    private final CustomerRepository customerRepository;
    private final OrderRepository orderRepository;
    private final ProductRepository productRepository;
    private final OrderDetailsRepository orderDetailsRepository;
    private final OrderMapper orderMapper;
    private final OrderDetailsMapper orderDetailsMapper;

    @Override
    @Transactional
    public void persist(OrderRequestDTO dto) {
        CustomerEntity customerEntity = customerRepository.findById(dto.getCustomerId())
                .orElseThrow(() -> new EntryNotFoundException("Customer entity not found for provided id"));

        OrderEntity savedOrder = orderRepository.save(orderMapper.toOrderEntity(customerEntity, dto.getDetails(), dto.getDate()));

        for(OrderDetailsRequestDTO orderDetailsRequestDTO : dto.getDetails()){
            ProductEntity productEntity = productRepository.findById(orderDetailsRequestDTO.getProductId())
                    .orElseThrow(() -> new EntryNotFoundException(
                            String.format("Product not found %s", orderDetailsRequestDTO.getProductId())));

            if(orderDetailsRequestDTO.getQty() <= productEntity.getQtyOnHand()){
                orderDetailsRepository.save(orderDetailsMapper.toOrderDetailsEntity(
                        savedOrder,productEntity,orderDetailsRequestDTO.getUnitPrice()
                        ,orderDetailsRequestDTO.getQty()));

                productEntity.setQtyOnHand(productEntity.getQtyOnHand()-orderDetailsRequestDTO.getQty());
                productRepository.save(productEntity);
            }else{
                throw new ValidationException("Requested qty not available");
            }


        }
    }
}
