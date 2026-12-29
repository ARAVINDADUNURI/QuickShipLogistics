package com.tracking.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestHeader;

import com.tracking.dto.ShipmentResponseDTO;


@FeignClient(name = "ShipmentService")
public interface ShipmentClient {

	@GetMapping("/shipment/shipmentNumber/{shipmentNumber}")
	ShipmentResponseDTO getShipmentByShipmentNumber(
	        @RequestHeader("Authorization") String token,
	        @PathVariable("shipmentNumber") String shipmentNumber);
}