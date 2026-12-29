package com.tracking.dao;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.tracking.dto.TrackingLocationRequestDTO;
import com.tracking.model.TrackingLocation;

@Repository
public interface TrackingLocationrepository extends JpaRepository<TrackingLocation, Long>{
	
	List<TrackingLocation> findByTracking_TrackingId(Long trackingId);


}
