package com.notification.service;

import java.util.List;

import com.notification.dto.NotificationHistoryResponseDTO;
import com.notification.dto.NotificationRequestDTO;
import com.notification.dto.NotificationResponseDTO;
import com.notification.dto.NotificationUpdateRequestDTO;

public interface NotificationService {
	
	public NotificationResponseDTO createNotification(NotificationRequestDTO notificationRequestDTO);
	
	public NotificationResponseDTO getNotificationById(Long notificationId);
	
	public List<NotificationResponseDTO> getAllNotifications();
	
	public NotificationResponseDTO updateNotification(Long notificationId, NotificationUpdateRequestDTO notificationUpdateRequestDTO);
	
	public String deleteNotificationById(Long notificationId);
	
	public List<NotificationResponseDTO> getNotificationsByShipmentId(Long shipmentId);
	
	public List<NotificationHistoryResponseDTO>  getNotificationHistoryByNotificationId(Long notificationId);
	
}
