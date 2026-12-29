package com.tracking.dto;

import com.tracking.utils.TrackingStatus;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class TrackingHistoryRequestDTO {
	
	private  Long trackingId;

	private TrackingStatus previousStatus;
	
	private TrackingStatus currentStatus;
	
	private String currentCity;
	
	private String currentState;
	
	private String remarks;
}
