package com.tracking.dto;

import java.time.LocalDateTime;

import com.tracking.utils.TrackingStatus;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class TrackingHistoryResponseDTO {
	
	private Long historyId;
	
	private Long trackingId;
	
	private TrackingStatus previousStatus;
	
	private TrackingStatus currentStatus;
	
	private String currentCity;
	
	private String currentState;
	
	private String remarks;
	
	private LocalDateTime updatedAt;

}
