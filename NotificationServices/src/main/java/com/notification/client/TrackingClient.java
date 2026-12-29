package com.notification.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestHeader;

import com.notification.dto.TrackingResponseDTO;

@FeignClient(name = "TrackingServices")
public interface TrackingClient {

    @GetMapping("/tracking/internal/byShipmentNumber/{shipmentNumber}")
    TrackingResponseDTO getTrackingByShipmentNumber(
            @RequestHeader("X-Internal-API-Key") String apiKey,
            @PathVariable String shipmentNumber);
}