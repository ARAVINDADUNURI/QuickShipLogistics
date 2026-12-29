package com.tracking.service;

import java.util.List;

import com.tracking.dto.TrackingHistoryRequestDTO;
import com.tracking.dto.TrackingHistoryResponseDTO;

public interface TrackingHistoryService {
	
	public TrackingHistoryResponseDTO createTrackingHistory(TrackingHistoryRequestDTO trackingHistoryRequestDTO);
	
	public List<TrackingHistoryResponseDTO> getTrackingHistoryByTrackingId(Long trackingId);
	
	public TrackingHistoryResponseDTO getTrackingHistoryById(Long historyId);

}
