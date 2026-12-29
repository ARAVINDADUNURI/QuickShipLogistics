package com.notification.dto;

import com.notification.utils.NotificationStatus;
import com.notification.utils.NotificationType;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class NotificationUpdateRequestDTO {
	
	public String recipientName;
	
	private String recipientEmail;
	
	private String recipientPhone;
	
	private NotificationType notificationType;
	
	private String subject;
	
	private String message;
	
	private NotificationStatus notificationStatus;
	
	private String failureReason;
	
}
