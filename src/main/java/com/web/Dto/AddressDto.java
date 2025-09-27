package com.web.Dto;

import lombok.Data;

@Data
public class AddressDto {
	
	
	private long id;
	private String city;
	private String state;
	private int pinCode;
	private String addressLine;
}
