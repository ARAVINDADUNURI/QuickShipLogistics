package com.shipment.builder;

import com.shipment.dto.ShipmentItemRequestDTO;
import com.shipment.model.ShipmentItem;

public class ShipmentItemBuilder {

	
	public static ShipmentItem buildCreateShipmentItemFromShipmentRequestDTO(ShipmentItemRequestDTO itemRequestDTO) {
		
		return ShipmentItem.builder()
				.itemName(itemRequestDTO.getItemName())
				.description(itemRequestDTO.getDescription())
				.quantity(itemRequestDTO.getQuantity())
				.declaredValue(itemRequestDTO.getDeclaredValue())
				.packageType(itemRequestDTO.getPackageType())
				.weight(itemRequestDTO.getWeight())
				.build();
	}
	
	
	public static ShipmentItem UpdateShipmentItemBuilder(ShipmentItemRequestDTO itemRequestDTO, ShipmentItem existShipmentItem) {
		
		existShipmentItem.setItemName(itemRequestDTO.getItemName());
		existShipmentItem.setDescription(itemRequestDTO.getDescription());
		existShipmentItem.setQuantity(itemRequestDTO.getQuantity());
		existShipmentItem.setDeclaredValue(itemRequestDTO.getDeclaredValue());
		existShipmentItem.setPackageType(itemRequestDTO.getPackageType());
		existShipmentItem.setWeight(itemRequestDTO.getWeight());
		
		return existShipmentItem;
	}
}
