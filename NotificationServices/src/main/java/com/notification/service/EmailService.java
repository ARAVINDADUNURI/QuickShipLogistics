package com.notification.service;

public interface EmailService {
	
	 boolean sendEmail(String recipientEmail, String subject, String message);

}