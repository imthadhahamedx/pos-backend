package com.devstack.POS.service.impl;

import com.devstack.POS.dto.SecurityUser;
import com.devstack.POS.entity.SystemUserEntity;
import com.devstack.POS.repository.SystemUserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserDetailsServiceImpl implements UserDetailsService {

    private final SystemUserRepository repository;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        SystemUserEntity systemUserEntity = repository.findSystemUserEntityByEmail(username)
                .orElseThrow(() -> new UsernameNotFoundException("User not found " + username));

        return new SecurityUser(systemUserEntity);
    }
}
