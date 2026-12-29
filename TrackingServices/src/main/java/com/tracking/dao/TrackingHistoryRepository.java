package com.tracking.dao;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.tracking.model.TrackingHistory;
@Repository
public interface TrackingHistoryRepository extends JpaRepository<TrackingHistory, Long>{
	

    List<TrackingHistory> findByTracking_TrackingId(Long trackingId);


}
