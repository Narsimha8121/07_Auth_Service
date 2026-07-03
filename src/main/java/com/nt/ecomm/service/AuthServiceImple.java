package com.nt.ecomm.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.nt.ecomm.dto.AppUserDto;
import com.nt.ecomm.entites.AppUser;
import com.nt.ecomm.entites.Role;
import com.nt.ecomm.mapper.AppUserMapper;
import com.nt.ecomm.repo.AuthUserRepository;
import com.nt.ecomm.response.AuthResponse;
import com.nt.ecomm.utility.JwtUtil;

@Service
public class AuthServiceImple implements AuthService {

	@Autowired
	private AuthUserRepository repo;

	@Autowired
	BCryptPasswordEncoder encoder;
	
	@Autowired
	AuthenticationManager authManager;
	
	@Autowired
	JwtUtil jwtUtil;

	@Override
	public Boolean register(AppUserDto dto) {
		// TODO Auto-generated method stub
		// String orginalPwd = generateRandomPwd();
		String encodePwd = encoder.encode(dto.getPwd());
		AppUser entitty = AppUserMapper.convertToEntity(dto);
		entitty.setPwd(encodePwd);
		entitty.setPwdUpdated("YES");
		entitty.setRole(Role.valueOf(dto.getRole().toUpperCase()));
		AppUser savedEntity = repo.save(entitty);

		// send email with temp
		if (savedEntity.getId() != null) {

			return true;

		}
		return false;
	}

	@Override
	public Boolean isEmailUnique(String email) {
		// TODO Auto-generated method stub
		return repo.findByEmail(email).isPresent();
	}

	@Override
	public AuthResponse login(AppUserDto dto) {
		// TODO Auto-generated method stub

		AuthResponse response = null;
		UsernamePasswordAuthenticationToken authTOken = new UsernamePasswordAuthenticationToken(dto.getEmail(),
				dto.getPwd());
		
		Authentication authenicate = authManager.authenticate(authTOken);
		System.out.println(authenicate.isAuthenticated());
		if (authenicate.isAuthenticated()) {
			response = new AuthResponse();
			 Optional<AppUser> c = repo.findByEmail(dto.getEmail());
			 AppUser user = c.get();
			 System.out.println("user->"+user);
			response.setName(user.getName());
			  String token = jwtUtil.generateToken(
					  user.getEmail(),
					  user.getRole().name()
		        );
			  System.out.println("token---"+token);
			response.setToken(token);
		}
		return response;
	}


}
