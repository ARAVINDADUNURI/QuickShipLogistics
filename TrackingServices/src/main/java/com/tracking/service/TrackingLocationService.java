package com.tracking.service;

import java.util.List;

import com.tracking.dto.TrackingLocationRequestDTO;
import com.tracking.dto.TrackingLocationResponseDTO;
import com.tracking.model.Tracking;


public interface TrackingLocationService {
	
	public TrackingLocationResponseDTO createTrackingLocation(TrackingLocationRequestDTO locationRequestDTO);
	
	public List<TrackingLocationResponseDTO> getTrackingLocationsByTrackingId(Long trackingId);
	
	public TrackingLocationResponseDTO getTrackingByLocationId(Long locationId);

}
