package com.devstack.POS.service.impl;

import com.devstack.POS.dto.request.ProductRequestDTO;
import com.devstack.POS.dto.response.CustomerResponseDTO;
import com.devstack.POS.dto.response.PagedResponseDTO;
import com.devstack.POS.dto.response.ProductResponseDTO;
import com.devstack.POS.entity.ProductEntity;
import com.devstack.POS.exception.EntryNotFoundException;
import com.devstack.POS.repository.ProductRepository;
import com.devstack.POS.service.ProductService;
import com.devstack.POS.util.ProductMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {

    private ProductRepository repository;
    private ProductMapper mapper;

    @Override
    public void persist(ProductRequestDTO dto) {
        repository.save(mapper.toProductEntity(dto));
    }

    @Override
    public void update(ProductRequestDTO dto, UUID id) {
        ProductEntity productEntity = repository.findById(id)
                .orElseThrow(() -> new EntryNotFoundException("Product entity not found for provided id"));

        productEntity.setDescription(dto.getDescription());
        productEntity.setUnitPrice(dto.getUnitPrice());
        productEntity.setQtyOnHand(dto.getQtyOnHand());

        repository.save(productEntity);
    }

    @Override
    public void delete(UUID id) {
        repository.deleteById(id);
    }

    @Override
    public List<ProductResponseDTO> retrive() {
        return repository.findAll()
                .stream().map((e) -> mapper.toProductResponseDTO(e)).toList();
    }

    @Override
    public ProductResponseDTO findById(UUID id) {
        ProductEntity productEntity = repository.findById(id)
                .orElseThrow(() -> new EntryNotFoundException("Product entity not found for provided id"));

        return mapper.toProductResponseDTO(productEntity);
    }

    @Override
    public PagedResponseDTO<ProductResponseDTO> searchProducts(String searchText, int page, int size) {
        searchText = "%"+searchText+"%";

        return PagedResponseDTO.<ProductResponseDTO>builder()
                .dataList(
                        repository.findAllProducts(searchText, PageRequest.of(page,size))
                                .stream().map(e -> mapper.toProductResponseDTO(e)).toList()
                )
                .dataCount(
                        repository.countAllProducts(searchText)
                )
                .build();
    }
}
