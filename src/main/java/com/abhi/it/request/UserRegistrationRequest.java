package com.abhi.it.request;

import lombok.Data;

@Data
public class UserRegistrationRequest {

	private String name;
	private String email;
	private String password;
	private String gender;
	private String phone;

}