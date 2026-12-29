package com.notification.service;

import java.util.List;

import com.notification.dto.NotificationHistoryRequestDTO;
import com.notification.dto.NotificationHistoryResponseDTO;

public interface NotificationHistoryService {
	
	public NotificationHistoryResponseDTO createNotificationHistory(NotificationHistoryRequestDTO notificationHistoryRequestDTO);
	
	public NotificationHistoryResponseDTO getNotificationHistoryById(Long historyId);
	
	public List<NotificationHistoryResponseDTO> getNotificationHistoryByNotificationId(Long notificationId);
	
	public List<NotificationHistoryResponseDTO> getAllNotificationHistory();

}
