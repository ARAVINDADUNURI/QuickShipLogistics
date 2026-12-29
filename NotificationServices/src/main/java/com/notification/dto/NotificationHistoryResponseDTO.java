package com.notification.dto;

import java.time.LocalDateTime;

import com.notification.utils.NotificationStatus;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class NotificationHistoryResponseDTO {

	
	 private Long historyId;
	 
	 private Long notificationId;
	 
	 private NotificationStatus notificationStatus;
	 
	 private String remarks;
	 
	 private LocalDateTime attemptedAt;
}