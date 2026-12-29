package com.notification.dto;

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
	 
	 private String currentStatus;

}
