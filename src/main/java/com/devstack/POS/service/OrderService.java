package com.devstack.POS.service;

import com.devstack.POS.dto.request.OrderRequestDTO;

public interface OrderService {

    void persist(OrderRequestDTO dto);


}
