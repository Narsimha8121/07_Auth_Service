package com.nt.ecomm.mapper;

import org.modelmapper.ModelMapper;

import com.nt.ecomm.dto.AppUserDto;
import com.nt.ecomm.entites.AppUser;

public class AppUserMapper {

	private static ModelMapper mapper = new ModelMapper();

	public static AppUser convertToEntity(AppUserDto dto) {
		return mapper.map(dto, AppUser.class);
	}

	public static AppUserDto convertToDto(AppUser customer) {
		return mapper.map(customer, AppUserDto.class);
	}
}
