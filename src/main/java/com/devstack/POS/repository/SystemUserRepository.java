package com.devstack.POS.repository;

import com.devstack.POS.entity.SystemUserEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

import java.util.Optional;
import java.util.UUID;

@EnableJpaRepositories
public interface SystemUserRepository extends JpaRepository<SystemUserEntity, UUID> {

    boolean existsByEmail(String email);

    Optional<SystemUserEntity> findSystemUserEntityByEmail(String email);
}
