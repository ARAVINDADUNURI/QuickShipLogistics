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

import com.tracking.dto.TrackingLocationRequestDTO;
import com.tracking.dto.TrackingLocationResponseDTO;
import com.tracking.service.TrackingLocationService;

@RestController
@RequestMapping("/trackingLocation")
public class TrackingLocationController {

	@Autowired
	TrackingLocationService locationService;
	
	@PreAuthorize("hasAnyRole('CUSTOMER','ADMIN')")
	@PostMapping("/create")
	public ResponseEntity<TrackingLocationResponseDTO> createTrackingLocation(@RequestBody TrackingLocationRequestDTO locationRequestDTO){
		TrackingLocationResponseDTO responseDTO = locationService.createTrackingLocation(locationRequestDTO);
		return new ResponseEntity<TrackingLocationResponseDTO> (responseDTO, HttpStatus.CREATED);
	}
	
	@PreAuthorize("hasAnyRole('CUSTOMER','ADMIN')")
	@GetMapping("/byTrackingId/{trackingId}")
	public ResponseEntity getTrackingLocationByTrackingId(@PathVariable Long trackingId){
		List<TrackingLocationResponseDTO> getByTrackingId = locationService.getTrackingLocationsByTrackingId(trackingId);
		return ResponseEntity.ok(getByTrackingId);
	}
	
	@PreAuthorize("hasAnyRole('CUSTOMER','ADMIN')")
	@GetMapping("/byLocationId/{locationId}")
	public ResponseEntity getTrackingByLocationId(@PathVariable Long locationId) {
		TrackingLocationResponseDTO getById = locationService.getTrackingByLocationId(locationId);
		return ResponseEntity.ok(getById);
	}
}
