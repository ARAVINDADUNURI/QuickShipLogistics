package com.notification.service;

public interface SmsService {
	
	boolean sendsms(String recipientPhone, String message);

}