package com.notification.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.notification.dto.NotificationHistoryRequestDTO;
import com.notification.dto.NotificationHistoryResponseDTO;
import com.notification.service.NotificationHistoryService;

@RestController
@RequestMapping("/notificationHistory")
public class NotificationHistoryController {
	
	@Autowired
	NotificationHistoryService historyService;
	
	@PostMapping("/create")
	public ResponseEntity createNotificationHistory(@RequestBody NotificationHistoryRequestDTO notificationHistoryRequestDTO) {
		NotificationHistoryResponseDTO historyResponseDTO = historyService.createNotificationHistory(notificationHistoryRequestDTO);
		return new ResponseEntity(notificationHistoryRequestDTO, HttpStatus.CREATED);
	}
	
	@GetMapping("/byId/{historyId}")
	public ResponseEntity getNotificationHistoryById(@PathVariable Long historyId) {
		NotificationHistoryResponseDTO byhistoryId = historyService.getNotificationHistoryById(historyId);
		return ResponseEntity.ok(byhistoryId);
	}
	
	
	@GetMapping("/byNotificationId/{notificationId}")
	public ResponseEntity getNotificationHistoryByNotificationId(@PathVariable Long notificationId) {
		List<NotificationHistoryResponseDTO> historyListByNotificationId = historyService.getNotificationHistoryByNotificationId(notificationId);
		return ResponseEntity.ok(historyListByNotificationId);
	}
	
	@GetMapping("/getAll")
	public ResponseEntity getAllNotificationHistory() {
		List<NotificationHistoryResponseDTO> getAll = historyService.getAllNotificationHistory();
		return ResponseEntity.ok(getAll);
	}

}
