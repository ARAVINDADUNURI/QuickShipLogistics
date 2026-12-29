package com.tracking.serviceimpl;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import com.quickship.commonsecurity.model.UserPrincipal;
import com.tracking.builder.TrackingHistoryBuilder;
import com.tracking.client.ShipmentClient;
import com.tracking.dao.TrackingHistoryRepository;
import com.tracking.dao.TrackingRepository;
import com.tracking.dto.ShipmentResponseDTO;
import com.tracking.dto.TrackingHistoryRequestDTO;
import com.tracking.dto.TrackingHistoryResponseDTO;
import com.tracking.exception.TrackingHistoryNotFoundException;
import com.tracking.exception.TrackingNotFoundException;
import com.tracking.model.Tracking;
import com.tracking.model.TrackingHistory;
import com.tracking.service.TrackingHistoryService;

@Service
public class TrackingHistoryServiceImpl implements TrackingHistoryService{

	@Autowired
	TrackingRepository trackingRepository;
	
	@Autowired
	TrackingHistoryRepository trackingHistoryRepository;
	
	@Autowired
	ShipmentClient shipmentClient;

//	TrackingHistoryServiceImpl(TrackingRepository trackingRepository) {
//		this.trackingRepository = trackingRepository;
//	}
	
		
	@Override
	public TrackingHistoryResponseDTO createTrackingHistory(TrackingHistoryRequestDTO trackingHistoryRequestDTO) {
		
		TrackingHistory buildTrackingHistory = TrackingHistoryBuilder.buildCreateTrackingHistoryFromTrackingHistoryRequestDTO(trackingHistoryRequestDTO);
		Tracking tracking = trackingRepository.findById(trackingHistoryRequestDTO.getTrackingId()).orElseThrow(() -> new 
												TrackingNotFoundException("Tracking not found"));
		String token = ((ServletRequestAttributes)RequestContextHolder.getRequestAttributes()).getRequest().getHeader("Authorization");
		validateTrackingOwnerShip(tracking, token);
		
		buildTrackingHistory.setTracking(tracking);
		TrackingHistory savedHistory = trackingHistoryRepository.save(buildTrackingHistory);
		TrackingHistoryResponseDTO responseDTO = new TrackingHistoryResponseDTO();
		BeanUtils.copyProperties(savedHistory, responseDTO);
		return responseDTO;
	}

	@Override
	public List<TrackingHistoryResponseDTO> getTrackingHistoryByTrackingId(Long trackingId) {
		
	Tracking tracking = trackingRepository.findById(trackingId).orElseThrow(() -> new 
											TrackingNotFoundException("No trackings found with provided trackingId : " + trackingId));
	String token = ((ServletRequestAttributes)RequestContextHolder.getRequestAttributes()).getRequest().getHeader("Authorization");
	validateTrackingOwnerShip(tracking, token);	
	List<TrackingHistory> trackingHistory = trackingHistoryRepository.findByTracking_TrackingId(trackingId);
	if(!trackingHistory.isEmpty()) {
	List<TrackingHistoryResponseDTO> responseList = new ArrayList<TrackingHistoryResponseDTO>();
	for(TrackingHistory history : trackingHistory) {
		TrackingHistoryResponseDTO responseDTO = new TrackingHistoryResponseDTO();
		BeanUtils.copyProperties(history, responseDTO);
		responseList.add(responseDTO);
	}
		return responseList;
	}
	throw new TrackingHistoryNotFoundException("No tracking history found with Tracking id :" + trackingId);
}

	@Override
	public TrackingHistoryResponseDTO getTrackingHistoryById(Long historyId) {
		
	TrackingHistory  trackingHistory = trackingHistoryRepository.findById(historyId).orElseThrow(() -> new 
							TrackingHistoryNotFoundException("No histroy found with provided historyId : " + historyId));
	Tracking tracking = trackingRepository.findById(trackingHistory.getTracking().getTrackingId()).orElseThrow(() -> new 
							TrackingNotFoundException("Tracking not found"));
	String token = ((ServletRequestAttributes)RequestContextHolder.getRequestAttributes()).getRequest().getHeader("Authorization");
	validateTrackingOwnerShip(tracking, token);	
		TrackingHistoryResponseDTO responseDTO = new TrackingHistoryResponseDTO();
		BeanUtils.copyProperties(trackingHistory, responseDTO);
	
		return responseDTO;
	}
	
	private void validateTrackingOwnerShip(Tracking tracking, String token) {

	    Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
	    UserPrincipal userPrincipal = (UserPrincipal) authentication.getPrincipal();
	    boolean isAdmin = authentication.getAuthorities().stream()
	            .anyMatch(authority -> authority.getAuthority().equals("ROLE_ADMIN"));

	    if (!isAdmin) {
	        ShipmentResponseDTO shipment = shipmentClient.getShipmentByShipmentNumber(token, tracking.getShipmentNumber());
	        if (!userPrincipal.userId().equals(shipment.getSenderId())) {
	            throw new AccessDeniedException("You cannot access another user's Trackings");
	        }
		}
	}

}
