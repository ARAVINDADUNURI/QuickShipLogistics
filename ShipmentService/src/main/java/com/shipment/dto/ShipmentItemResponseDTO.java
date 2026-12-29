package com.shipment.dto;

import java.math.BigDecimal;

import com.shipment.util.PackageType;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ShipmentItemResponseDTO {
	
	private Long id;
	
	private String itemName;
	
	private String description;
	
	private Integer quantity;
	
	private BigDecimal declaredValue;
	
	private BigDecimal weight;
	
	private PackageType  packageType;
	

}
