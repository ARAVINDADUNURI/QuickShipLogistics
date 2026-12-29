package com.notification.builder;

import java.time.LocalDateTime;

import com.notification.dto.NotificationRequestDTO;
import com.notification.dto.NotificationUpdateRequestDTO;
import com.notification.model.Notification;
import com.notification.utils.NotificationStatus;

public class NotificationBuilder {
	
	public static Notification buildCreateNotificationFromNotificationRequestDTO(NotificationRequestDTO requestDTO,  Long shipmentId, Long trackingId) {
		
		return Notification.builder()
				.shipmentId(shipmentId)
	            .trackingId(trackingId)
				.recipientName(requestDTO.getRecipientName())
				.recipientEmail(requestDTO.getRecipientEmail())
				.recipientPhone(requestDTO.getRecipientPhone())
				.notificationType(requestDTO.getNotificationType())
				.Subject(requestDTO.getSubject())
				.message(requestDTO.getMessage())
				.notificationStatus(NotificationStatus.PENDING)
				.sentAt(LocalDateTime.now())
				.createdAt(LocalDateTime.now())
				.updatedAt(LocalDateTime.now())
				.build();
				
	}
	
	public static Notification updateNotification(NotificationUpdateRequestDTO updateRequestDTO, Notification existingNotification) {
		
		existingNotification.setRecipientName(updateRequestDTO.getRecipientName());
		existingNotification.setRecipientEmail(updateRequestDTO.getRecipientEmail());
		existingNotification.setRecipientPhone(updateRequestDTO.getRecipientPhone());
		existingNotification.setNotificationType(updateRequestDTO.getNotificationType());
		existingNotification.setSubject(updateRequestDTO.getSubject());
		existingNotification.setMessage(updateRequestDTO.getMessage());
		existingNotification.setNotificationStatus(updateRequestDTO.getNotificationStatus());
		existingNotification.setFailureReason(updateRequestDTO.getFailureReason());
		
		return existingNotification;  
		
	}

}
