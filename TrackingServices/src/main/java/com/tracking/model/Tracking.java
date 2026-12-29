package com.tracking.model;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import com.tracking.utils.TrackingStatus;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "tracking")
@Builder
public class Tracking {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "trackingId")
	private Long trackingId;
	
	@Column(name = "shipment_Id")
	private Long shipmentId;
	
	@Column(name = "shipment_number")
	private String shipmentNumber;
	
	@Column(name = "current_status")
	@Enumerated(EnumType.STRING)
	private TrackingStatus currentStatus;
	
	@Column(name = "current_city")
	private String currentCity;
	
	@Column(name = "current_state")
	private String currentState;
	
	@Column(name = "estimated_deliverydate")
	private LocalDate estimatedDeliveryDate;
	
	@Column(name = "actual_delivery_date")
	private LocalDate actualDeliveryDate;
	
	@Column(name = "created_At")
	private LocalDateTime createdAt;
	
	@Column(name = "updated_At")
	private LocalDateTime updatedAt;
	
	@Column(name = "remarks")
	private String remarks;
	
	@Builder.Default
	@OneToMany(mappedBy = "tracking",cascade = CascadeType.ALL)
	private List<TrackingHistory> trackingHistories = new ArrayList<>();

	@OneToOne(mappedBy = "tracking",cascade = CascadeType.ALL)
	private TrackingLocation trackingLocation;

}
