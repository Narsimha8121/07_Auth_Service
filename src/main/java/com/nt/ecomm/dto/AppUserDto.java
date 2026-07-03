package com.nt.ecomm.dto;

import java.util.Date;

import lombok.Data;

@Data
public class AppUserDto {

	private Integer id;

	private String name;

	private String email;

	private String pwd;

	private String pwdUpdated;

	private String phoneNo;

	private Date dateCreated;

	private Date lastUpdated;
	
	   private String role;  // ADMIN or CUSTOMER

}
