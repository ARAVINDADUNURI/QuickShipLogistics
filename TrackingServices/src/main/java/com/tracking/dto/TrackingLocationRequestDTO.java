package com.tracking.dto;

import java.math.BigDecimal;

import org.antlr.v4.runtime.misc.NotNull;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class TrackingLocationRequestDTO {
	
	private Long trackingId;
	
	private String city;
	
	private String state;
	
	private String country;
	
	private String pinCode;
	
	private BigDecimal latitude;
	
	private BigDecimal longitude;

}
