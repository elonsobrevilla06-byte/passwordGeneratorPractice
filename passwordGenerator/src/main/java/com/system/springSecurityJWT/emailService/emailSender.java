package com.system.springSecurityJWT.emailService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class emailSender {

	@Autowired
	private JavaMailSender mailSender;
	
	
	
	public void sendToEmail(String toEmail, String Subject, String Body) {
		SimpleMailMessage message = new SimpleMailMessage();
		message.setFrom("eloniakess@gmail.com");
		message.setTo(toEmail);
		message.setText(Body);
		message.setSubject(Subject);
		
		mailSender.send(message);
		System.out.println("Message Sent Successfully");
		
		
		
	}
	
}
