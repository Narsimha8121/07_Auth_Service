package com.nt.ecomm.service;

import java.util.Collections;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.nt.ecomm.entites.AppUser;
import com.nt.ecomm.repo.AuthUserRepository;
@Service
public class CustomerUserService implements UserDetailsService {
	
	@Autowired
	private AuthUserRepository repo;

	@Override
	public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
		// TODO Auto-generated method stub
		  AppUser c = repo.findByEmail(email).orElseGet(null);
	
		return new User(c.getEmail(), c.getPwd(), Collections.emptyList());
	}

}
