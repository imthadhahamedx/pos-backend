package com.devstack.POS.service.impl;

import com.devstack.POS.dto.request.CustomerRequestDTO;
import com.devstack.POS.dto.response.CustomerResponseDTO;
import com.devstack.POS.dto.response.PagedResponseDTO;
import com.devstack.POS.entity.CustomerEntity;
import com.devstack.POS.exception.EntryNotFoundException;
import com.devstack.POS.repository.CustomerRepository;
import com.devstack.POS.service.CustomerService;
import com.devstack.POS.util.CustomerMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class CustomerServiceImpl implements CustomerService {

    private CustomerRepository repository;
    private CustomerMapper mapper;

    @Override
    public void persist(CustomerRequestDTO dto) {
        repository.save(mapper.toCustomerEntity(dto));
    }

    @Override
    public void update(CustomerRequestDTO dto, UUID id) {
        CustomerEntity customerEntity = repository.findById(id)
                .orElseThrow(() -> new EntryNotFoundException("Customer entity not found for provided id"));

        customerEntity.setName(dto.getName());
        customerEntity.setAddress(dto.getAddress());
        customerEntity.setSalary(dto.getSalary());

        repository.save(customerEntity);

    }

    @Override
    public void delete(UUID id) {
        repository.deleteById(id);
    }

    @Override
    public List<CustomerResponseDTO> retrive() {
        return repository.findAll()
                .stream().map(e -> mapper.toCustomerResponseDTO(e)).toList();
    }

    @Override
    public CustomerResponseDTO findById(UUID id) throws EntryNotFoundException {
        CustomerEntity customerEntity = repository.findById(id)
                .orElseThrow(() -> new EntryNotFoundException("Customer entity not found for provided id"));
        
        return mapper.toCustomerResponseDTO(customerEntity);
    }

    @Override
    public PagedResponseDTO<CustomerResponseDTO> searchCustomers(String searchText, int page, int size) {
        searchText = "%"+searchText+"%";
        return PagedResponseDTO.<CustomerResponseDTO>builder()
                .dataList(
                        repository.findAllCustomers(searchText, PageRequest.of(page,size))
                                .stream().map(e -> mapper.toCustomerResponseDTO(e)).toList()
                )
                .dataCount(
                        repository.countAllCustomers(searchText)
                )
                .build();
    }
}
