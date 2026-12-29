package com.tracking.builder;

import java.time.LocalDateTime;

import com.tracking.dto.TrackingRequestDTO;
import com.tracking.dto.TrackingUpdateRequestDTO;
import com.tracking.model.Tracking;

public class TrackingBuilder {
	
	public static Tracking buildCreateTrackingFromTrackingRequestDTO(TrackingRequestDTO requestDTO) {
		
		return Tracking.builder()
				.shipmentNumber(requestDTO.getShipmentNumber())
				.currentStatus(requestDTO.getCurrentStatus())
				.currentCity(requestDTO.getCurrentCity())
				.currentState(requestDTO.getCurrentState())
				.estimatedDeliveryDate(requestDTO.getEstimatedDeliveryDate())
				.createdAt(LocalDateTime.now())
				.updatedAt(LocalDateTime.now())
				.remarks(requestDTO.getRemarks())
				.build();
	}
	
	public static Tracking updateTracking(TrackingUpdateRequestDTO requestDTO, Tracking tracking) {
		
		tracking.setCurrentStatus(requestDTO.getCurrentStatus());
		tracking.setCurrentCity(requestDTO.getCurrentCity());
		tracking.setCurrentState(requestDTO.getCurrentState());
		tracking.setRemarks(requestDTO.getRemarks());
		
		return tracking;
		
	}
	
	}
