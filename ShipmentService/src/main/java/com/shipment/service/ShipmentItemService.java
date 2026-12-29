package com.shipment.service;

import java.util.List;

import com.shipment.dto.ShipmentItemRequestDTO;
import com.shipment.dto.ShipmentItemResponseDTO;

public interface ShipmentItemService {
	
	public ShipmentItemResponseDTO addShipmentItems(ShipmentItemRequestDTO shipmentItemRequestDTO);
	
	public List<ShipmentItemResponseDTO> getShipmentItemsByShipmentId(Long shipmentId);
	
	public ShipmentItemResponseDTO getShipmentByItemId(Long itemId);
	
//	public ShipmentItemresponseDTO updateShipmentItemById(ShipmentStatusUpdateDTO shipmentStatusUpdateDTO, Long shipmentId);

}
