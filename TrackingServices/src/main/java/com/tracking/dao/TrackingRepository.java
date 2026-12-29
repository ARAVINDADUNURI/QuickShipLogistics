package com.tracking.dao;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.tracking.dto.TrackingResponseDTO;
import com.tracking.model.Tracking;
import com.tracking.model.TrackingHistory;
import com.tracking.model.TrackingLocation;
@Repository
public interface TrackingRepository extends JpaRepository<Tracking, Long> {
	
	public Optional<Tracking> findByShipmentNumber(String shipmentNumber);
	
}
