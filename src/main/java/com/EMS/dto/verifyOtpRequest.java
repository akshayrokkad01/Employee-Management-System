package com.EMS.dto;

import lombok.Data;

@Data
public class verifyOtpRequest 
{	
	private String email;
	private String otp;
}
