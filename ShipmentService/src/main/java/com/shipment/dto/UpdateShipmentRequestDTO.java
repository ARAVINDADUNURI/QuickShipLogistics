package com.shipment.dto;

import java.math.BigDecimal;

import com.shipment.util.DeliveryType;
import com.shipment.util.PackageType;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UpdateShipmentRequestDTO {
	
	
	private String reciverName;
	
	private String reciverPhone;
	
	private String reciverEmail;
	
	private String pickUpAddress;
	
	private String pickupCity;
	
	private String pickupState;
	
	private String pickupPincode;
	
	private String deliveryAddress;
	
	private String deliveryCity;
	
	private String deliveryState;
	
	private String deliveryPincode;
	
	private PackageType	packageType;
	
	private DeliveryType deliveryType;
	
	private BigDecimal totalWeight;

}
