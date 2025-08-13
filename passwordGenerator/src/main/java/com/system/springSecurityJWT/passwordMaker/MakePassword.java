package com.system.springSecurityJWT.passwordMaker;

import org.springframework.stereotype.Component;

@Component
public class MakePassword {

	public String generatePassword(boolean letters,
			boolean casing, boolean specialChar, boolean number, int numberOfPassword) {
		
		
		
		
		String Letters = "abcdefghijklmnopqrstuvwxyz";
		String capitalLetters = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
		String numbers = "0123456789";
		String specials = "!@#$%^&*()-_=+{};:'\",./?<>\\|~";
		
		String holder = "";
		if(letters) holder += Letters;
		if(casing) holder += capitalLetters;
		if(specialChar) holder += specials;
		if(number) holder += numbers;
		
		  if (holder.isEmpty()) {
	            // No character sets selected, return empty string or a message
	            return "Please select at least one character type!";
	        }
		
		String password = "";
		for(int i = 0; i < numberOfPassword; i++) {
			int character = (int) (Math.random() * holder.length());
			password += holder.charAt(character);
			
		}
		
		System.out.println(password);
		return password;
		
	}
	
}
