package com.akshay.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailService {
	
	@Autowired
	private JavaMailSender sender;
	
	public void sendOtp(String email,String otp) {
		System.out.println("EmailService.sendOtp()");
		
		SimpleMailMessage message = new SimpleMailMessage();
		
		message.setTo(email);
		message.setSubject("Your Email Verification OTP");
		message.setText("Your OTP is: " + otp + "\n\n This OTP is used to verify your email.");
		sender.send(message);
	}
}
