package com.notification.dto;

import java.time.LocalDateTime;

import com.notification.utils.NotificationStatus;
import com.notification.utils.NotificationType;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class NotificationResponseDTO {
	
	  private Long notificationId;
	  
	  private Long shipmentId;
	  
	  private Long trackingId;
	  
	  private String recipientName;
	  
	  private String recipientEmail;
	  
	  private String recipientPhone;
	  
	  private NotificationType notificationType;
	  
	  private String subject;
	  
	  private String message;
	  
	  private NotificationStatus notificationStatus;
	 
	  private String failureReason;
	  
	  private LocalDateTime sentAt;
	  
	  private LocalDateTime createdAt;
	  
	  private LocalDateTime updatedAt;

}

