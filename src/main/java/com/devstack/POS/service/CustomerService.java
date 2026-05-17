package com.devstack.POS.service;

import com.devstack.POS.dto.request.CustomerRequestDTO;
import com.devstack.POS.dto.response.CustomerResponseDTO;
import com.devstack.POS.dto.response.PagedResponseDTO;
import com.devstack.POS.exception.EntryNotFoundException;

import java.util.List;
import java.util.UUID;

public interface CustomerService {

    void persist(CustomerRequestDTO dto);

    void update(CustomerRequestDTO dto , UUID id);

    void delete(UUID id);

    List<CustomerResponseDTO> retrive();

    CustomerResponseDTO findById(UUID id) throws EntryNotFoundException;

    PagedResponseDTO<CustomerResponseDTO> searchCustomers(String searchText , int page , int size);

}
