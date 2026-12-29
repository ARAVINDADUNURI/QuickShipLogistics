package com.notification.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.notification.dto.NotificationHistoryResponseDTO;
import com.notification.dto.NotificationRequestDTO;
import com.notification.dto.NotificationResponseDTO;
import com.notification.dto.NotificationUpdateRequestDTO;
import com.notification.service.NotificationService;

@RestController
@RequestMapping("/notification")
public class NotificationController {
	
	@Autowired
	NotificationService notificationService;
	
	
	@PostMapping("/create")
	public ResponseEntity<NotificationResponseDTO> createNotification(@RequestBody NotificationRequestDTO notificationRequestDTO){
		NotificationResponseDTO responseDTO = notificationService.createNotification(notificationRequestDTO);
		return new ResponseEntity<NotificationResponseDTO>(responseDTO, HttpStatus.CREATED);
	}
	
	
	@GetMapping("/byId/{notificationId}")
	public ResponseEntity getNotificationById(@PathVariable Long notificationId) {
		NotificationResponseDTO notificationById = notificationService.getNotificationById(notificationId);
		return ResponseEntity.ok(notificationById);
	}
	
	
	@GetMapping("/getAll")
	public ResponseEntity getAllNotifications() {
		List<NotificationResponseDTO> getAll = notificationService.getAllNotifications();
		return ResponseEntity.ok(getAll);
	}
	
	@PutMapping("/update/{notificationId}")
	public NotificationResponseDTO updateNotification(@PathVariable Long notificationId, @RequestBody NotificationUpdateRequestDTO updateRequestDTO) {
		return notificationService.updateNotification(notificationId, updateRequestDTO);
	}
	
	
	@DeleteMapping("/delete/{notificationId}")
	public String deleteNotificationById(@PathVariable Long notificationId) {
		return notificationService.deleteNotificationById(notificationId);
	}
	
	
	@GetMapping("/byShipmentId/{shipmetId}")
	public ResponseEntity getNotificationsByShipmentId(@PathVariable Long shipmetId) {
		List<NotificationResponseDTO> shipmentId = notificationService.getNotificationsByShipmentId(shipmetId);
		return ResponseEntity.ok(shipmentId);
	}
	
	
	@GetMapping("/historyByNotificationId/{notificationId}")
	public ResponseEntity getNotificationHistoryByNotificationId(@PathVariable Long notificationId) {
		List<NotificationHistoryResponseDTO> notificationHistory = notificationService.getNotificationHistoryByNotificationId(notificationId);
		return ResponseEntity.ok(notificationHistory);
	}
}
