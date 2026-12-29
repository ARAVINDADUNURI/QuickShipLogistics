package com.shipment.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

import com.shipment.util.DeliveryType;
import com.shipment.util.PackageType;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
@Data@AllArgsConstructor
@NoArgsConstructor
public class ShipmentResponseDTO {
	
	
	private Long shipmentId;
	
	private String shipmentNumber;
	
	private Long senderId;
	
	private String reciverName;
	
	private String receiverPhone;
	
	private String pickupAddress;
	
	private String deliveryAddress;
	
	private  PackageType packageType;
	
	private DeliveryType deliveryType;
	
	private BigDecimal totalWeight;
	
	private BigDecimal totalPrice;
	
	private LocalDate expectedDeliveryDate;
	
	private LocalDateTime createdAt;
	
	private List<ShipmentItemResponseDTO> items;

	

}
