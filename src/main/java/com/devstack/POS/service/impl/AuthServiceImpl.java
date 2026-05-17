package com.devstack.POS.service.impl;

import com.devstack.POS.dto.request.LoginRequestDTO;
import com.devstack.POS.dto.request.RegisterRequestDTO;
import com.devstack.POS.dto.response.AuthResponseDTO;
import com.devstack.POS.entity.RoleTypes;
import com.devstack.POS.entity.SystemUserEntity;
import com.devstack.POS.exception.DuplicateEntryException;
import com.devstack.POS.repository.SystemUserRepository;
import com.devstack.POS.service.AuthService;
import com.devstack.POS.util.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final SystemUserRepository repository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtUtil jwtUtil;

    @Override
    public void register(RegisterRequestDTO dto){
        if(repository.existsByEmail(dto.getEmail())){
            throw new DuplicateEntryException("Email already used");
        }

        SystemUserEntity user = SystemUserEntity.builder()
                .fullName(dto.getFullName())
                .email(dto.getEmail())
                .password(passwordEncoder.encode(dto.getPassword()))
                .role(RoleTypes.USER)
                .isActive(true)
                .build();

        repository.save(user);
    }

    @Override
    public AuthResponseDTO login(LoginRequestDTO dto) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        dto.getEmail(), dto.getPassword()
                )
        );
        SystemUserEntity systemUserEntity = repository.findSystemUserEntityByEmail(dto.getEmail())
                .orElseThrow(()-> new RuntimeException("User not found"));

        String token = jwtUtil.generateAccessToken(systemUserEntity);
        return AuthResponseDTO.builder()
                .role(systemUserEntity.getRole().name())
                .token(token)
                .tokenType("Bearer")
                .fullName(systemUserEntity.getFullName())
                .email(systemUserEntity.getEmail())
                .build();
    }
}
