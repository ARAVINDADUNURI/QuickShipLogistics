package com.tracking.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.tracking.dto.TrackingHistoryRequestDTO;
import com.tracking.dto.TrackingHistoryResponseDTO;
import com.tracking.service.TrackingHistoryService;

@RestController
@RequestMapping("/trackinghistory")
public class TrackingHistoryController {
	
	@Autowired
	TrackingHistoryService historyService;
	
	@PreAuthorize("hasAnyRole('CUSTOMER','ADMIN')")
	@PostMapping("/create")
	public ResponseEntity<String> createTrackingHistory(@RequestBody TrackingHistoryRequestDTO historyRequestDTO){
		TrackingHistoryResponseDTO createHistory = historyService.createTrackingHistory(historyRequestDTO);
		return new ResponseEntity(historyRequestDTO, HttpStatus.CREATED);
	}
	
	@PreAuthorize("hasAnyRole('CUSTOMER','ADMIN')")
	@GetMapping("byTrackingId/{trackingId}")
	public ResponseEntity getTrackingHistoryByTrackingId(@PathVariable Long trackingId) {
		List<TrackingHistoryResponseDTO> getTrackingsHistorysByTrackingId = historyService.getTrackingHistoryByTrackingId(trackingId);
		return ResponseEntity.ok(getTrackingsHistorysByTrackingId);
	}
	
	@PreAuthorize("hasAnyRole('CUSTOMER','ADMIN')")
	@GetMapping("/byId/{historyId}")
	public ResponseEntity getTrackingHistoryById(@PathVariable Long historyId) {
		TrackingHistoryResponseDTO getById = historyService.getTrackingHistoryById(historyId);
		return ResponseEntity.ok(getById);
	}

}
