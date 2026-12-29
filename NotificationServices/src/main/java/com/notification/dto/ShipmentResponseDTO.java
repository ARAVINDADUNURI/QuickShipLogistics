package com.notification.dto;

import java.time.LocalDate;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ShipmentResponseDTO {
	
	  private Long shipmentId;
	  
	  private String shipmentNumber;
	  
	  private Long senderId;
	  
	  private String reciverName;
	  
	  private String receiverPhone;
	  
	  private LocalDate expectedDeliveryDate;

}
