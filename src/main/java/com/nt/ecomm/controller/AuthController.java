package com.nt.ecomm.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.nt.ecomm.dto.AppUserDto;
import com.nt.ecomm.response.ApiResponse;
import com.nt.ecomm.response.AuthResponse;
import com.nt.ecomm.service.AuthService;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

	@Autowired
	private AuthService authService;
	@PostMapping("/register")
	public ResponseEntity<ApiResponse<String>> register(@RequestBody AppUserDto dto) {
		ApiResponse<String> response = new ApiResponse<>();
		Boolean emailUnique = authService.isEmailUnique(dto.getEmail());
		if (!emailUnique) {
			Boolean register = authService.register(dto);
			if (register) {
				response.setMessage("Sucess");
				response.setData("Registration Success");
				return new ResponseEntity<>(response, HttpStatus.CREATED);
			} else {
				response.setMessage("Failed");
				response.setData("Registration Failed");
				return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
			}
		} else {
			response.setMessage("Failed");
			response.setData("Email already exit");
			return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
		}

	}
	
	@PostMapping("/login")
	public ResponseEntity<ApiResponse<AuthResponse>> login(@RequestBody AppUserDto dto) {
		ApiResponse<AuthResponse> response = new ApiResponse<>();
		AuthResponse authRep = authService.login(dto);
		System.out.println("AUthResp---Controller---"+authRep);
		if (authRep != null) {
			response.setMessage("Login Success");
			response.setData(authRep);
			return new ResponseEntity<>(response, HttpStatus.OK);
		} else {
			response.setMessage("Invalid Credentials");
			response.setData(null);
			return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
		}
	}

}
