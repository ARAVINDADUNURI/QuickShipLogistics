package com.shipment.dto;

import java.time.LocalDate;
import java.time.LocalDateTime;

import com.shipment.util.ShipmentStatus;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor		
public class ShipmentTrackingResponseDTO {
	
	private String shipmentNumber;
	
	private ShipmentStatus shipmentStatus;
	
	private String pickUpCity;
	
	private String deliveryCity;
	
	private LocalDate expectedDeliveryDate;
	
	private LocalDate actualDeliveryDate;
	
	private LocalDateTime updatedAt;

}
