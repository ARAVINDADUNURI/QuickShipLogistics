package com.tracking.builder;

import java.time.LocalDateTime;

import com.tracking.dto.TrackingLocationRequestDTO;
import com.tracking.model.TrackingLocation;

public class TrackingLocationBuilder {
	
	public static TrackingLocation buildCreateTrackingLocationFromTracingLocationRequesrtDTO(TrackingLocationRequestDTO requestDTO) {
		
		return TrackingLocation.builder()
				.city(requestDTO.getCity())
				.state(requestDTO.getState())
				.country(requestDTO.getCountry())
				.pinCode(requestDTO.getPinCode())
				.latitude(requestDTO.getLatitude())
				.longitude(requestDTO.getLongitude())
				.recordedAt(LocalDateTime.now())
				.build();
	}
	

	
}
