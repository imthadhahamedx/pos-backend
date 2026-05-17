package com.devstack.POS.repository;

import com.devstack.POS.entity.OrderDetailsEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

import java.util.UUID;

@EnableJpaRepositories
public interface OrderDetailsRepository extends JpaRepository<OrderDetailsEntity, UUID> {
}

