package com.nt.ecomm.service;

import com.nt.ecomm.dto.AppUserDto;
import com.nt.ecomm.response.AuthResponse;

public interface AuthService {

	public Boolean register(AppUserDto dto);

	public Boolean isEmailUnique(String email);

	public AuthResponse login(AppUserDto dto);

}
