package com.shipment.dto;

import com.shipment.util.ShipmentStatus;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ShipmentStatusUpdateDTO {
		
	private ShipmentStatus shipmentStatus;
	
	private String remarks;

}
