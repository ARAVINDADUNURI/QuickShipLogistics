package com.tracking.dto;

import java.time.LocalDate;

import org.antlr.v4.runtime.misc.NotNull;

import com.tracking.utils.TrackingStatus;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class TrackingRequestDTO {

    private String shipmentNumber;

    private TrackingStatus currentStatus;

    private String currentCity;

    private String currentState;

    private LocalDate estimatedDeliveryDate;

    private String remarks;

    private TrackingHistoryRequestDTO trackingHistory;

    private TrackingLocationRequestDTO trackingLocation;
}