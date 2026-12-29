package com.tracking.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.tracking.dto.TrackingHistoryResponseDTO;
import com.tracking.dto.TrackingLocationResponseDTO;
import com.tracking.dto.TrackingRequestDTO;
import com.tracking.dto.TrackingResponseDTO;
import com.tracking.dto.TrackingUpdateRequestDTO;
import com.tracking.service.TrackingService;

@RestController
@RequestMapping("/tracking")
public class TrackingController {
	
	@Autowired
	TrackingService trackingService;
	
	@PreAuthorize("hasAnyRole('CUSTOMER','ADMIN')")
	@PostMapping("/create")
	public ResponseEntity<String> createTracking(@RequestBody TrackingRequestDTO requestDTO){
		TrackingResponseDTO responseDTO = trackingService.createTracking(requestDTO);
		return new ResponseEntity(responseDTO, HttpStatus.CREATED);
	}
	
	@PreAuthorize("hasAnyRole('CUSTOMER','ADMIN')")
	@GetMapping("/byShipmentNumber/{shipmentNumber}")
	public ResponseEntity<TrackingResponseDTO> getTrackingByShipmentNumber(@PathVariable String shipmentNumber){
		TrackingResponseDTO getByshipmnetNumber = trackingService.getTrackingByShipmentNumber(shipmentNumber);
		return ResponseEntity.ok(getByshipmnetNumber);
	}
	
	@PreAuthorize("hasRole('ADMIN')")
	@PutMapping("/update/{trackingId}")
	public TrackingResponseDTO updteTrackingStatus(@RequestBody TrackingUpdateRequestDTO requestDTO, @PathVariable Long trackingId) {
		return trackingService.updateTrackingStatus(trackingId, requestDTO);
	}
	
	@PreAuthorize("hasAnyRole('CUSTOMER','ADMIN')")
	@GetMapping("/historyById/{trackingId}")
	public ResponseEntity getTrackingHistory(@PathVariable Long trackingId) {
		List<TrackingHistoryResponseDTO> getTrackingHistory = trackingService.getTrackingHistory(trackingId);
		return ResponseEntity.ok(getTrackingHistory);
	}
	
	@PreAuthorize("hasAnyRole('CUSTOMER','ADMIN')")
	@GetMapping("/locationById/{trackingId}")
	public ResponseEntity getTrackingLocations(@PathVariable Long trackingId) {
		List<TrackingLocationResponseDTO> getTrackingLocationById = trackingService.getTrackingLocations(trackingId);
		return ResponseEntity.ok(getTrackingLocationById);
	}
	
	@PreAuthorize("hasRole('ADMIN')")
	@GetMapping("/getAll")
	public ResponseEntity getAllTrackings() {
		List<TrackingResponseDTO> getAll = trackingService.getAllTrackings();
		return ResponseEntity.ok(getAll);
	}
	
	@PreAuthorize("hasRole('ADMIN')")
	@DeleteMapping("/deleteById/{trackingId}")
	public String deleteTrackingById(@PathVariable Long trackingId) {
		return trackingService.deleteTrackingById(trackingId);
	}
	
	@PreAuthorize("hasAnyRole('CUSTOMER','ADMIN')")
	@GetMapping("/byId/{trackingId}")
	public ResponseEntity getTrackingById(@PathVariable Long trackingId) {
		TrackingResponseDTO getBytrackingId = trackingService.getByTrackingId(trackingId);
		return ResponseEntity.ok(getBytrackingId);
	}
	
	@GetMapping("/internal/byShipmentNumber/{shipmentNumber}")
	public ResponseEntity<TrackingResponseDTO> getTrackingByShipmentNumberInternal(
	        @PathVariable String shipmentNumber) {

	    TrackingResponseDTO tracking =
	            trackingService.getTrackingByShipmentNumberInternal(shipmentNumber);

	    return ResponseEntity.ok(tracking);
	}

}
