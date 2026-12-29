package com.shipment.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.shipment.dto.ShipmentItemRequestDTO;
import com.shipment.dto.ShipmentItemResponseDTO;
import com.shipment.service.ShipmentItemService;


@RestController
@RequestMapping("/shipmentItem")
public class ShipmentItemController {
	
	@Autowired
	ShipmentItemService shipmentItemService;

	@PreAuthorize("hasAnyRole('CUSTOMER','ADMIN')")
	@PostMapping("/create")
	public ResponseEntity<String> addShipments(@RequestBody ShipmentItemRequestDTO itemRequestDTO) {
		ShipmentItemResponseDTO responseDTO = shipmentItemService.addShipmentItems(itemRequestDTO);
		return new ResponseEntity(responseDTO, HttpStatus.CREATED);
	}
	
	@PreAuthorize("hasAnyRole('CUSTOMER','ADMIN')")
	@GetMapping("/getByShipmentId/{shipmentId}")
	public ResponseEntity getShipmentItemsByShipmentId(@PathVariable Long shipmentId) {
		 List<ShipmentItemResponseDTO> itemResponseDTO = shipmentItemService.getShipmentItemsByShipmentId(shipmentId);
		 return ResponseEntity.ok(itemResponseDTO);
	}
	
	@PreAuthorize("hasAnyRole('CUSTOMER','ADMIN')")
	@GetMapping("/byItemId/{id}")
	public ResponseEntity<ShipmentItemResponseDTO> getShipmentByItemId(@PathVariable Long id){
		ShipmentItemResponseDTO itemResponseDTO = shipmentItemService.getShipmentByItemId(id);
		return ResponseEntity.ok(itemResponseDTO);
	}
}
