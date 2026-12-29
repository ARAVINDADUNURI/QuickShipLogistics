package com.tracking.service;

import java.util.List;

import com.tracking.dto.TrackingHistoryResponseDTO;
import com.tracking.dto.TrackingLocationResponseDTO;
import com.tracking.dto.TrackingRequestDTO;
import com.tracking.dto.TrackingResponseDTO;
import com.tracking.dto.TrackingUpdateRequestDTO;

public interface TrackingService {
	
	public TrackingResponseDTO createTracking(TrackingRequestDTO trackingRequestDTO);
	
	public TrackingResponseDTO getTrackingByShipmentNumber(String shipmentNumber);
	
	public TrackingResponseDTO updateTrackingStatus(Long trackingId, TrackingUpdateRequestDTO trackingUpdateRequestDTO);
	
	public List<TrackingHistoryResponseDTO> getTrackingHistory(Long trackingId);
	
	public List<TrackingLocationResponseDTO> getTrackingLocations(Long trackingId);
	
	public List<TrackingResponseDTO> getAllTrackings();
	
	public String deleteTrackingById(Long trackingId);
	
	public TrackingResponseDTO getByTrackingId(Long trackingId);
		
	public TrackingResponseDTO getTrackingByShipmentNumberInternal(String shipmentNumber);

}
