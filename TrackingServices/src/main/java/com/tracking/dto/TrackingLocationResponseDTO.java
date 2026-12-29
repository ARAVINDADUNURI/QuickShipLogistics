package com.tracking.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class TrackingLocationResponseDTO {
	
	private Long locationId;
	
	private Long trackingId;
	
	private String city;
	
	private String country;
	
	private String pinCode;
	
	private BigDecimal latitude;
	
	private BigDecimal longitude;
	
	private LocalDateTime recordedAt;

}
