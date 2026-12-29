package com.tracking.dto;

import java.time.LocalDate;
import java.time.LocalDateTime;

import com.tracking.utils.TrackingStatus;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class TrackingResponseDTO {

	private Long trackingId;
	
	private Long shipmentId;
	
	private String shipmentNumber;
	
	private TrackingStatus currentStatus;
	
	private String currentCity;
	
	private String currentState;
	
	private LocalDate estimatedDeliveryDate;
	
	private LocalDate actualDeliveryDate;
	
	private LocalDateTime createdAt;
	
	private LocalDateTime updatedAt;
	
}
