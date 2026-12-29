package com.shipment.builder;

import java.time.LocalDateTime;

import com.shipment.dto.ShipmentRequestDTO;
import com.shipment.dto.ShipmentStatusUpdateDTO;
import com.shipment.dto.UpdateShipmentRequestDTO;
import com.shipment.model.Shipment;
import com.shipment.util.ShipmentStatus;

public class ShipmentBuilder {
	
	
	public static Shipment buildCreateShipmentFromShipmentRequestDTO(ShipmentRequestDTO requestDTO) {
		
        return Shipment.builder()
               
                .shipmentNumber(requestDTO.getShipmentNumber())
                .reciverName(requestDTO.getReciverName())
                .Remarks(requestDTO.getSpecialInstructions())
                .receiverPhone(requestDTO.getReciverPhone())
                .receiverEmail(requestDTO.getReciverEmail())
                .pickupAddress(requestDTO.getPickUpAddress())
                .pickUpCity(requestDTO.getPickupCity())
                .pickupState(requestDTO.getPickupState())
                .pickupPincode(requestDTO.getPickupPincode())
                .deliveryAddress(requestDTO.getDeliveryAddress())
                .deliveryCity(requestDTO.getDeliveryCity())
                .deliveryState(requestDTO.getDeliveryState())
                .deliveryPincode(requestDTO.getDeliveryPincode())
                .packageType(requestDTO.getPackageType())
                .deliveryType(requestDTO.getDeliveryType())
                .totalWeight(requestDTO.getTotalWeight())
                .shipmentStatus(ShipmentStatus.CREATED)
                .createdAt(LocalDateTime.now())
                .updatedAt(LocalDateTime.now())
                .build();
    }
	
	public static Shipment UpdateShipmentStatus(ShipmentStatusUpdateDTO statusUpdateDTO, Shipment existingShipment) {
		
		existingShipment.setShipmentStatus(statusUpdateDTO.getShipmentStatus());
		existingShipment.setUpdatedAt(LocalDateTime.now());
		existingShipment.setRemarks(statusUpdateDTO.getRemarks());
		
		return existingShipment;
		
		
	}
	
	public static Shipment UpdateShipmentBuilder(UpdateShipmentRequestDTO requestDTO, Shipment existingShipment) {
		
		existingShipment.setReciverName(requestDTO.getReciverName());
		existingShipment.setReceiverPhone(requestDTO.getReciverPhone());
		existingShipment.setReceiverEmail(requestDTO.getReciverEmail());
		existingShipment.setDeliveryAddress(requestDTO.getDeliveryAddress());
		existingShipment.setPackageType(requestDTO.getPackageType());
		existingShipment.setDeliveryType(requestDTO.getDeliveryType());
		existingShipment.setTotalWeight(requestDTO.getTotalWeight());
		existingShipment.setPickupAddress(requestDTO.getPickUpAddress());
		existingShipment.setPickUpCity(requestDTO.getPickupCity());
		existingShipment.setPickupState(requestDTO.getPickupState());
		existingShipment.setPickupPincode(requestDTO.getPickupPincode());
		existingShipment.setDeliveryCity(requestDTO.getDeliveryCity());
		existingShipment.setDeliveryState(requestDTO.getDeliveryState());
		existingShipment.setDeliveryPincode(requestDTO.getDeliveryPincode());
		existingShipment.setUpdatedAt(LocalDateTime.now());
		
		return existingShipment;
	
	}
	
	
}
