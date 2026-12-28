
package com.karthikPratice.studentManagement.service;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import com.karthikPratice.studentManagement.dto.LoginRequestDTO;
import com.karthikPratice.studentManagement.dto.LoginResponseDTO;
import com.karthikPratice.studentManagement.model.Users;
import com.karthikPratice.studentManagement.repository.UsersRepository;
import com.karthikPratice.studentManagement.util.JwtService;

@Service
public class AuthService {

    private final AuthenticationManager authenticationManager;
    private final UsersRepository usersRepository;
    private final JwtService jwtService;

    public AuthService(
            AuthenticationManager authenticationManager,
            UsersRepository usersRepository,
            JwtService jwtService) {

        this.authenticationManager = authenticationManager;
        this.usersRepository = usersRepository;
        this.jwtService = jwtService;
    }

    public LoginResponseDTO login(LoginRequestDTO loginRequestDTO) {

        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        loginRequestDTO.getUserName(),
                        loginRequestDTO.getPassword()));

        UserDetails userDetails = (UserDetails) authentication.getPrincipal();

        Users users = usersRepository.findByUserName(userDetails.getUsername())
                .orElseThrow(() -> new RuntimeException("User not found"));

        String token = jwtService.generateToken(userDetails);

        return new LoginResponseDTO(
                token,
                users.getUserName(),
                users.getRole());
    }
}
