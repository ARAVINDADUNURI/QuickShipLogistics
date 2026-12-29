package com.notification.builder;

import java.time.LocalDateTime;

import com.notification.dto.NotificationHistoryRequestDTO;
import com.notification.model.NotificationHistory;

public class NotificationHistoryBuilder {

	public static NotificationHistory buildcreateNotificationHistoryByNotificationHistoryRequestDTO(NotificationHistoryRequestDTO historyRequestDTO) {
		
		return NotificationHistory.builder()
				.notificationId(historyRequestDTO.getNotificationId())
				.notificationStatus(historyRequestDTO.getNotificationStatus())
				.remarks(historyRequestDTO.getRemarks())
				.attemptedAt(LocalDateTime.now())
				.build();
	}

}
