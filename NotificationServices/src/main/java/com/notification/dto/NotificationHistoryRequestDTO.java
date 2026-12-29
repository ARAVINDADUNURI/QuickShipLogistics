package com.notification.dto;

import com.notification.utils.NotificationStatus;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class NotificationHistoryRequestDTO {
	
	private Long notificationId;
	
	private NotificationStatus notificationStatus;
	
	private String remarks;

}
