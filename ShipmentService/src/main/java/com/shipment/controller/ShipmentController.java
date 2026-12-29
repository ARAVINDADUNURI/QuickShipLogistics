package com.shipment.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.shipment.dto.ShipmentRequestDTO;
import com.shipment.dto.ShipmentResponseDTO;
import com.shipment.dto.ShipmentStatusUpdateDTO;
import com.shipment.dto.ShipmentTrackingResponseDTO;
import com.shipment.dto.UpdateShipmentRequestDTO;
import com.shipment.service.ShipmentService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/shipment")
public class ShipmentController {
	
	@Autowired
	ShipmentService shipmentService;
	
	@PreAuthorize("hasAnyRole('CUSTOMER', 'ADMIN')")
	@PostMapping("/create")
	@Valid
	public ResponseEntity createShipment(@RequestBody ShipmentRequestDTO shipmentRequestDTO) {
		ShipmentResponseDTO responseDTO = shipmentService.createShipment(shipmentRequestDTO);
		return new ResponseEntity(responseDTO , HttpStatus.CREATED);
	}
	
	@PreAuthorize("hasAnyRole('CUSTOMER', 'ADMIN')")
	@GetMapping("/byId/{shipmentId}")
	public ResponseEntity getShipmentById(@PathVariable Long shipmentId) {
		ShipmentResponseDTO shipmentById = shipmentService.getShipmentById(shipmentId);
		return ResponseEntity.ok(shipmentById);
	}
	@PreAuthorize("hasAnyRole('CUSTOMER', 'ADMIN')")
	@GetMapping("/shipmentNumber/{shipmentNumber}")
	public ResponseEntity getShipmentByShipmentNumber(@PathVariable String shipmentNumber) {
		ShipmentResponseDTO getByShipmentNumber = shipmentService.getShipmentByNumber(shipmentNumber);
		return ResponseEntity.ok(getByShipmentNumber);
	}
	
	@PreAuthorize("hasAnyRole('CUSTOMER', 'ADMIN')")
	@GetMapping("/bySenderId/{senderId}")
	public ResponseEntity getShipmentsBySenderId(@PathVariable Long senderId) {
		List<ShipmentResponseDTO> shipmentsBySenderId = shipmentService.getShipmentsBySenderId(senderId);
		return ResponseEntity.ok(shipmentsBySenderId);
	}
	
	@PreAuthorize("hasRole('ADMIN')")
	@GetMapping("/getall")
	public ResponseEntity getAllShipments() {
		List<ShipmentResponseDTO> allShipments = shipmentService.getAllShipments();
		return ResponseEntity.ok(allShipments);
	}
	
	@PreAuthorize("hasRole('ADMIN')")
	@PutMapping("/updateStatus/{shipmentId}")
	public ShipmentResponseDTO updateShipmentStatusById(@PathVariable Long shipmentId, @RequestBody ShipmentStatusUpdateDTO statusUpdateDTO) {
		return shipmentService.updateShipmentStatusbyId(shipmentId, statusUpdateDTO);
		
	}
	
	@PreAuthorize("hasAnyRole('CUSTOMER', 'ADMIN')")
	@PatchMapping("/cancel/{shipmentId}")
	public String cancelShipmentById(@PathVariable Long shipmentId) {
		return shipmentService.cancelShipmentById(shipmentId);
	}
	
	@PreAuthorize("hasAnyRole('CUSTOMER', 'ADMIN')")
	@GetMapping("/byTrackingId/{shipmentId}")
	public ResponseEntity getShipmentTrackingById(@PathVariable Long shipmentId) {
		ShipmentTrackingResponseDTO getShipmentTrackingById = shipmentService.getShipmentTrackingById(shipmentId);
		return ResponseEntity.ok(getShipmentTrackingById);
		
	}
	
	@PreAuthorize("hasAnyRole('CUSTOMER', 'ADMIN')")
	@PutMapping("/updateShipment/{shipmentId}")
	public ShipmentResponseDTO updateShipmentById(@PathVariable Long shipmentId, @RequestBody UpdateShipmentRequestDTO requestDTO) {
		return shipmentService.updateShipment(shipmentId, requestDTO);
	}
	
	@GetMapping("/internal/shipmentNumber/{shipmentNumber}")
	public ResponseEntity<ShipmentResponseDTO> getShipmentByShipmentNumberInternal(@PathVariable String shipmentNumber) {
	    ShipmentResponseDTO shipment = shipmentService.getShipmentByNumberInternal(shipmentNumber);
	    return ResponseEntity.ok(shipment);
	}
}
