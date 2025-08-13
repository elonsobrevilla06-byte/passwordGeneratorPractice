package com.system.springSecurityJWT.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.system.springSecurityJWT.emailService.emailSender;
import com.system.springSecurityJWT.passwordMaker.MakePassword;

@Controller
public class controller {

	@Autowired
	private MakePassword password;
	
	@Autowired
	private emailSender emailSend;
	
	@RequestMapping("/")
	public String home() {
		
		
		return "index";
	}
	
	@PostMapping("/")
	public String generatePassword(
			@RequestParam (required = false, defaultValue = "false") boolean letter,
			@RequestParam  (required = false, defaultValue = "false")boolean uppercase,
			@RequestParam  (required = false, defaultValue = "false")boolean specialC,
			@RequestParam  (required = false, defaultValue = "false") boolean number,
			@RequestParam (required = false) String txtemail,
			
			@RequestParam (name = "range", required = true, defaultValue = "0" ) int  lengthOfPassword,
			Model model
			){
		
		
		String generated = password.generatePassword(letter, uppercase, specialC, number, lengthOfPassword);
		
		if(txtemail != null && !txtemail.isBlank()) {
			System.out.println("Sending to Email " + txtemail);
			emailSend.sendToEmail(txtemail, "Password Generator - crit_9999", "Your generated password:" + generated);
		}
		
		model.addAttribute("generatedPassword", generated);
		
		return "index";
	}
	
	
	

	
}
