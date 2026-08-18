package com.EMS.Service;

import java.time.LocalDateTime;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.EMS.dto.verifyOtpRequest;
import com.EMS.entity.User;
import com.EMS.exception.InvalidOtpException;
import com.EMS.exception.OtpExpiredException;
import com.EMS.exception.UserNotFoundException;
import com.EMS.repository.UserRepository;

@Service
public class otpService {
	private UserRepository userRepository;

	public otpService(UserRepository userRepository) {
		this.userRepository = userRepository;
	}

	public Object verifyOtp(verifyOtpRequest verifyOtpRequest) {
		Optional<User> ou = userRepository.findByEmail(verifyOtpRequest.getEmail());
		if (ou.isPresent()) {
			User user = ou.get();
			if (user.getOtp() == null) {
			    throw new InvalidOtpException("OTP already used");
			}

			if (!user.getOtp().equals(verifyOtpRequest.getOtp())) {
			    throw new InvalidOtpException("Invalid OTP");
			}
			if (LocalDateTime.now().isAfter(user.getOtpexpirytime())) {
				throw new OtpExpiredException("OTP expired...🥴");
			} else {
				user.setVerified(true);
				user.setOtp(null);
				user.setOtpexpirytime(null);
				userRepository.save(user);// updating existing object
				return "otp verified successfullyy...👍🏼";
			}
		} else {
			throw new UserNotFoundException("user not found..🫢");
		}
	}

}
