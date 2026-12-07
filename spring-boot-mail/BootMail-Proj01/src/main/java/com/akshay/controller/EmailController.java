package com.akshay.controller;

import java.util.Map;
import java.util.Random;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.akshay.service.EmailService;

import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("/email")
public class EmailController {
	
	@Autowired
	private EmailService emailService;
	
	@GetMapping("/")
	public String showEmailPage() {
		System.out.println("EmailController.showEmailPage()");
		return "email";
	}
	
	@PostMapping("/send-otp")
	public String sendOtp(@RequestParam String email,HttpSession session) {
		System.out.println("EmailController.sendOtp()");
		
		// generate 6 digit otp
		String otp = String.valueOf(100000 + new Random().nextInt(900000));
		
		// store email & otp in session
		session.setAttribute("email", email);
		session.setAttribute("otp", otp);
		
		// sent otp
		emailService.sendOtp(email, otp);
		
		return "redirect:/verify-otp";
	}
	
	
	@GetMapping("/verify-otp")
	public String showOtpPage() {
		System.out.println("EmailController.showOtpPage()");
		return "verify-otp";
	}
	
	
	@PostMapping("/verfiy-otp")
	public String verifyOtp(@RequestParam String otp,HttpSession session,Map<String,Object> map) {
		System.out.println("EmailController.verifyOtp()");
		
		String storedOtp = (String) session.getAttribute("otp");
		
		if(storedOtp != null && storedOtp.equals(otp)) {
			session.removeAttribute("otp");
			return "success";
		}
		
		map.put("error","Invalid OTP. Please try again");
		
		return "verify-otp";
		
		
	}

}
