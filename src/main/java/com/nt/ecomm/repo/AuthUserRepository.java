package com.nt.ecomm.repo;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.nt.ecomm.entites.AppUser;

public interface AuthUserRepository extends JpaRepository<AppUser, Long>{
	public Optional<AppUser> findByEmail(String email);
}
