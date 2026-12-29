package com.notification.serviceimpl;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.notification.config.TwilioConfig;
import com.notification.service.SmsService;
import com.twilio.rest.api.v2010.account.Message;
import com.twilio.rest.api.v2010.account.MessageCreator;
import com.twilio.type.PhoneNumber;

@Service
public class SmsServiceImpl implements SmsService {
	
	private static final Logger log = LoggerFactory.getLogger(SmsService.class);

	
	@Autowired
	TwilioConfig twilioConfig;

	@Override
	public boolean sendsms(String recipientPhone, String message) {
		try {
		MessageCreator smsCreated = Message.creator(new PhoneNumber(recipientPhone),
				new PhoneNumber(twilioConfig.getPhoneNo()), message);
		
		smsCreated.create();
		log.debug("SMS triggred sucessfully for provided phone number :{}", recipientPhone);
		return true;
		
		}catch(Exception e) {
			log.error("Twilio SMS sending failed", e.getMessage());
			return false;
			
		}
		
	}

}