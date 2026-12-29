package com.tracking.builder;


import java.time.LocalDateTime;

import com.tracking.dto.TrackingHistoryRequestDTO;
import com.tracking.model.TrackingHistory;

public class TrackingHistoryBuilder {
	
	public static TrackingHistory buildCreateTrackingHistoryFromTrackingHistoryRequestDTO(TrackingHistoryRequestDTO requestDTO) {
		
		return TrackingHistory.builder()
				.previousStatus(requestDTO.getPreviousStatus())
				.currentStatus(requestDTO.getCurrentStatus())
				.currentState(requestDTO.getCurrentState())
				.currentCity(requestDTO.getCurrentCity())
				.remarks(requestDTO.getRemarks())
				.updatedAt(LocalDateTime.now())
				.build();
	
	}
}
