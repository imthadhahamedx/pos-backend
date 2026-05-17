package com.devstack.POS.repository;

import com.devstack.POS.entity.ProductEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

import java.util.UUID;

@EnableJpaRepositories
public interface ProductRepository extends JpaRepository<ProductEntity, UUID> {

    @Query(value = "SELECT (*) FROM product WHERE description LIKE? 1 & unit_price LIKE ?1" , nativeQuery = true )
    Page<ProductEntity> findAllProducts(String searchText, Pageable pageable);

    @Query(value = "SELECT count(*) FROM product WHERE description LIKE? 1 & unit_price LIKE ?1" , nativeQuery = true )
    Long countAllProducts(String searchText);

}

