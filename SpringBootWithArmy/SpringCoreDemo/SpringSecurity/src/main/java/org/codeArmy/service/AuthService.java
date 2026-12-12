package org.codeArmy.service;

import org.codeArmy.dto.UserRegisterRequestDto;
import org.codeArmy.dto.UserRegisterResponseDto;
import org.codeArmy.entity.Role;
import org.codeArmy.entity.User;
import org.codeArmy.repository.RoleRepository;
import org.codeArmy.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class AuthService {

    private UserRepository userRepository;
    private PasswordEncoder passwordEncoder;
    private RoleRepository roleRepository;

    public AuthService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public UserRegisterResponseDto register(UserRegisterRequestDto userRegisterRequestDto) {
        User user = new User();
        user.setUsername(userRegisterRequestDto.getUsername());
        String encodedPassword = passwordEncoder.encode(userRegisterRequestDto.getPassword());
        user.setPassword(encodedPassword);
        user.setEnabled(true);

        Role role = roleRepository.findByName("MANAGER");
        user.getRoles().add(role);

        UserRegisterResponseDto userRegisterResponseDto = new UserRegisterResponseDto();
        userRegisterResponseDto.setUsername(userRegisterRequestDto.getUsername());
        userRegisterResponseDto.setMessage("user saved successfully...");

        return userRegisterResponseDto;
    }

    public Boolean login(UserRegisterRequestDto userRegisterRequestDto) {
        User user = userRepository.findByUsername(userRegisterRequestDto.getUsername());
//        if (user.isPresent()) {
            String encodedPassword = user.getPassword();
            return passwordEncoder.matches(userRegisterRequestDto.getPassword(), encodedPassword);
//        }
//        return false;
    }
}
