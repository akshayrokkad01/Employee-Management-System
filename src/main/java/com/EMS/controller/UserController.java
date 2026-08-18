package com.EMS.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.EMS.Service.UserService;
import com.EMS.Service.otpService;
import com.EMS.dto.RegisterRequest;
import com.EMS.dto.verifyOtpRequest;

@RestController
@RequestMapping("/users")
public class UserController {
	
	private UserService userService;
	private otpService otpService;

	
	
	public UserController(UserService userService, com.EMS.Service.otpService otpService) {
		this.userService = userService;
		this.otpService = otpService;
	}
	@PostMapping("/register") //  /users/register
	public String register(@RequestBody RegisterRequest registerRequest) {
		return userService.register(registerRequest);
		
		
	}
	@PostMapping("/verify-otp")//  /users/verify-otp
	public Object verfiyOtp(@RequestBody verifyOtpRequest verifyOtpRequest)
	{
	  return otpService.verifyOtp(verifyOtpRequest);
	}
	
	
	

}
