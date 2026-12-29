package com.shipment.service;

import java.util.List;

import com.shipment.dto.ShipmentRequestDTO;
import com.shipment.dto.ShipmentResponseDTO;
import com.shipment.dto.ShipmentStatusUpdateDTO;
import com.shipment.dto.ShipmentTrackingResponseDTO;
import com.shipment.dto.UpdateShipmentRequestDTO;

public interface ShipmentService {
	
	public ShipmentResponseDTO createShipment(ShipmentRequestDTO shipmentRequestDTO);
	
	public ShipmentResponseDTO getShipmentById(Long shipmentId);
	
	public ShipmentResponseDTO getShipmentByNumber(String shipmentNumber);
	
	public List<ShipmentResponseDTO> getShipmentsBySenderId(Long senderId);
	
	public List<ShipmentResponseDTO> getAllShipments();
	
	public ShipmentResponseDTO updateShipmentStatusbyId(Long shipmentId, ShipmentStatusUpdateDTO statusUpdateDTO);
	
	public String cancelShipmentById(Long shipmentId);
	
	public ShipmentTrackingResponseDTO getShipmentTrackingById(Long shipmentId);
	
	public ShipmentResponseDTO updateShipment(Long shipmentId, UpdateShipmentRequestDTO updateShipmentRequestDTO);
	
	public ShipmentResponseDTO getShipmentByNumberInternal(String shipmentNumber);

}
