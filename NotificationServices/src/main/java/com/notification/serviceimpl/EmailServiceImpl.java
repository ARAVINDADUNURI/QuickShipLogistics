package com.notification.serviceimpl;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.MailException;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

import com.notification.service.EmailService;

@Service
public class EmailServiceImpl implements EmailService {
	
	private static final Logger log = LoggerFactory.getLogger(EmailService.class);
	
	@Value("${spring.mail.username}")
	private String fromEmail;
	
	private final JavaMailSender mailSender;
	
	public EmailServiceImpl(JavaMailSender javaMailSender) {
		this.mailSender = javaMailSender;
	
	}

	@Override
	public boolean sendEmail(String recipientEmail, String subject, String message) {
			
		SimpleMailMessage mail = new SimpleMailMessage();
		mail.setTo(recipientEmail);
		mail.setSubject(subject);
		mail.setText(message);
		mail.setFrom(fromEmail);
		try {
		mailSender.send(mail);
		log.debug("Mail have triggered sucessfully to the provided email.!! :{}", recipientEmail);
		return true;
	}
		catch(MailException e) {
			log.warn("Email trigging failed..!! :{}", e.getMessage());
			return false;
		}

	}
}
