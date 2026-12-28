
package com.karthikPratice.studentManagement.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.karthikPratice.studentManagement.dto.LoginRequestDTO;
import com.karthikPratice.studentManagement.dto.LoginResponseDTO;
import com.karthikPratice.studentManagement.service.AuthService;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

	private final AuthService authService;

	public AuthController(AuthService authService) {
		this.authService = authService;
	}

	@PostMapping("/login")
	public ResponseEntity<LoginResponseDTO> login(
			@RequestBody LoginRequestDTO loginRequestDTO) {

		LoginResponseDTO response = authService.login(loginRequestDTO);

		return new ResponseEntity<>(response, HttpStatus.OK);
	}
}
