package com.notification.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestHeader;

import com.notification.dto.ShipmentResponseDTO;
@FeignClient(name = "ShipmentService")
public interface ShipmentClient {

	@GetMapping("/shipment/internal/shipmentNumber/{shipmentNumber}")
	ShipmentResponseDTO getShipmentByShipmentNumber(
	        @RequestHeader("X-Internal-API-Key") String apiKey,
	        @PathVariable String shipmentNumber);

    @GetMapping("/shipment/{shipmentId}")
    ShipmentResponseDTO getShipmentById(
            @RequestHeader("X-Internal-API-Key") String apiKey,
            @PathVariable Long shipmentId);
}