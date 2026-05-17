package com.devstack.POS.service;

import com.devstack.POS.dto.request.ProductRequestDTO;
import com.devstack.POS.dto.response.PagedResponseDTO;
import com.devstack.POS.dto.response.ProductResponseDTO;

import java.util.List;
import java.util.UUID;

public interface ProductService {

    void persist(ProductRequestDTO dto);

    void update(ProductRequestDTO dto , UUID id);

    void delete(UUID id);

    List<ProductResponseDTO> retrive();

    ProductResponseDTO findById(UUID id);

    PagedResponseDTO<ProductResponseDTO> searchProducts(String searchText , int page , int size);
}
