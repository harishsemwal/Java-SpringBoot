package org.codeArmy.service;

import org.codeArmy.dto.UserRegisterRequestDto;
import org.codeArmy.dto.UserRegisterResponseDto;
import org.codeArmy.entity.Role;
import org.codeArmy.entity.User;
import org.codeArmy.repository.RoleRepository;
import org.codeArmy.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final RoleRepository roleRepository;

    public AuthService(UserRepository userRepository, PasswordEncoder passwordEncoder, RoleRepository roleRepository) {

        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.roleRepository = roleRepository;
    }

    @Transactional
    public UserRegisterResponseDto register(UserRegisterRequestDto dto) {
        if (userRepository.findByUsername(dto.getUsername()) != null) {
            throw new IllegalArgumentException("Username already exists");
        }
        Role role = roleRepository.findByName("MANAGER");
        if (role == null) {
            throw new IllegalStateException("MANAGER role does not exist in database");
        }
        User user = new User();
        user.setUsername(dto.getUsername());
        user.setPassword(passwordEncoder.encode(dto.getPassword()));
        user.setEnabled(true);
        user.getRoles().add(role);
        userRepository.save(user);
        UserRegisterResponseDto response = new UserRegisterResponseDto();
        response.setUsername(user.getUsername());
        response.setMessage("User registered successfully");

        return response;
    }
}
