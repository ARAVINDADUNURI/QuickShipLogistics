package com.tracking.serviceimpl;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;
import org.springframework.web.server.ResponseStatusException;

import com.quickship.commonsecurity.model.UserPrincipal;
import com.tracking.builder.TrackingBuilder;
import com.tracking.builder.TrackingHistoryBuilder;
import com.tracking.builder.TrackingLocationBuilder;
import com.tracking.client.ShipmentClient;
import com.tracking.dao.TrackingHistoryRepository;
import com.tracking.dao.TrackingLocationrepository;
import com.tracking.dao.TrackingRepository;
import com.tracking.dto.ShipmentResponseDTO;
import com.tracking.dto.TrackingHistoryResponseDTO;
import com.tracking.dto.TrackingLocationResponseDTO;
import com.tracking.dto.TrackingRequestDTO;
import com.tracking.dto.TrackingResponseDTO;
import com.tracking.dto.TrackingUpdateRequestDTO;
import com.tracking.exception.TrackingHistoryNotFoundException;
import com.tracking.exception.TrackingLocationNotFoundException;
import com.tracking.exception.TrackingNotFoundException;
import com.tracking.model.Tracking;
import com.tracking.model.TrackingHistory;
import com.tracking.model.TrackingLocation;
import com.tracking.service.TrackingService;

import feign.FeignException;

@Service
public class TrackingServiceImpl implements TrackingService {
	
	@Autowired
	TrackingRepository trackingRepository;
	
	@Autowired
	TrackingHistoryRepository trackingHistoryRepository;
	
	@Autowired
	TrackingLocationrepository trackingLocationrepository;
	
	private ShipmentClient shipmentClient;
	
	
	public TrackingServiceImpl(ShipmentClient shipmentClient) {
		this.shipmentClient = shipmentClient;
	}

	@Override
	public TrackingResponseDTO createTracking(TrackingRequestDTO trackingRequestDTO) {
	
		Tracking buildtracking = TrackingBuilder.buildCreateTrackingFromTrackingRequestDTO(trackingRequestDTO);
		try {
			String token = ((ServletRequestAttributes)RequestContextHolder.getRequestAttributes()).getRequest().getHeader("Authorization");
			ShipmentResponseDTO shipment = shipmentClient.getShipmentByShipmentNumber(token, trackingRequestDTO.getShipmentNumber());		  
			        validateTrackingOwnerShip(shipment);
			        buildtracking.setShipmentId(shipment.getShipmentId());
		}catch(FeignException.NotFound e) {
			throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Shipment Not found with given shipment number");
		}
		  
		TrackingHistory history = TrackingHistoryBuilder.buildCreateTrackingHistoryFromTrackingHistoryRequestDTO(trackingRequestDTO.getTrackingHistory());
		history.setTracking(buildtracking);
		buildtracking.getTrackingHistories().add(history);

		
		TrackingLocation location = TrackingLocationBuilder.buildCreateTrackingLocationFromTracingLocationRequesrtDTO(trackingRequestDTO.getTrackingLocation());
		location.setTracking(buildtracking);
		buildtracking.setTrackingLocation(location);
		
		buildtracking.getTrackingHistories().add(history);
		buildtracking.setTrackingLocation(location);
		Tracking savedTracking = trackingRepository.save(buildtracking);
		TrackingResponseDTO responseDTO = new TrackingResponseDTO();
		BeanUtils.copyProperties(savedTracking, responseDTO);
		return responseDTO;
	}

	@Override
	public TrackingResponseDTO getTrackingByShipmentNumber(String shipmentNumber) {
		
		Tracking tracking = trackingRepository.findByShipmentNumber(shipmentNumber).orElseThrow(() -> new
								TrackingNotFoundException("No trackings have been found with given shipmentNumber : " + shipmentNumber));
		String token = ((ServletRequestAttributes)RequestContextHolder.getRequestAttributes()).getRequest().getHeader("Authorization");
		validateTrackingOwnerShip(tracking, token);

		TrackingResponseDTO responseDTO = new TrackingResponseDTO();
		BeanUtils.copyProperties(tracking, responseDTO);
		return responseDTO;
	}

	@Override
	public TrackingResponseDTO updateTrackingStatus(Long trackingId,TrackingUpdateRequestDTO trackingUpdateRequestDTO) {
		
		Tracking tracking = trackingRepository.findById(trackingId).orElseThrow(() -> new
				TrackingNotFoundException("No trackings have been found with given trackingId : " + trackingId));
		
		TrackingUpdateRequestDTO updateRequestDTO = new TrackingUpdateRequestDTO();
		updateRequestDTO.setCurrentCity(trackingUpdateRequestDTO.getCurrentCity());
		updateRequestDTO.setRemarks(trackingUpdateRequestDTO.getRemarks());
		updateRequestDTO.setCurrentState(trackingUpdateRequestDTO.getCurrentState());
		updateRequestDTO.setCurrentStatus(trackingUpdateRequestDTO.getCurrentStatus());
		
		TrackingBuilder.updateTracking(updateRequestDTO, tracking);
		trackingRepository.save(tracking);
		
		TrackingResponseDTO responseDTO = new TrackingResponseDTO();
		BeanUtils.copyProperties(tracking, responseDTO);
		return responseDTO;
	}

	@Override
	public List<TrackingHistoryResponseDTO> getTrackingHistory(Long trackingId) {
		
		Tracking tracking = trackingRepository.findById(trackingId).orElseThrow(() -> new
				TrackingNotFoundException("No trackings have been found with given trackingId : " + trackingId));
		  String token = ((ServletRequestAttributes)
		            RequestContextHolder.getRequestAttributes())
		            .getRequest().getHeader("Authorization");

		    validateTrackingOwnerShip(tracking, token);
		
		List<TrackingHistory> trackingHistories = trackingHistoryRepository.findByTracking_TrackingId(trackingId);
		if(!trackingHistories.isEmpty()) {
		List<TrackingHistoryResponseDTO> responseList = new ArrayList<TrackingHistoryResponseDTO>();
		for(TrackingHistory trackingHistory : trackingHistories) {
			TrackingHistoryResponseDTO responseDTO = new TrackingHistoryResponseDTO();
			BeanUtils.copyProperties(trackingHistory, responseDTO);
			responseList.add(responseDTO);
		}
		
		return responseList;
	}
		throw new TrackingHistoryNotFoundException("No tracking history found with the given trackingId : " + trackingId);
	}

	@Override
	public List<TrackingLocationResponseDTO> getTrackingLocations(Long trackingId) {
		Tracking tracking = trackingRepository.findById(trackingId).orElseThrow(() -> new
				TrackingNotFoundException("No trackings have been found with given trackingId : " + trackingId));
		String token = ((ServletRequestAttributes)RequestContextHolder.getRequestAttributes()).getRequest().getHeader("Authorization");
	    validateTrackingOwnerShip(tracking, token);
		
		List<TrackingLocation> trackingLocation = trackingLocationrepository.findByTracking_TrackingId(trackingId);
		if(!trackingLocation.isEmpty()) {
		List<TrackingLocationResponseDTO> responseList = new ArrayList<TrackingLocationResponseDTO>();
		for(TrackingLocation trackings : trackingLocation) {
			TrackingLocationResponseDTO responseDTO = new TrackingLocationResponseDTO();
			BeanUtils.copyProperties(trackings, responseDTO);
			responseList.add(responseDTO);
		}
		
		return responseList;
	}
		throw new TrackingLocationNotFoundException("No trackings are found with given tracking id : " + trackingId);
	}

	@Override
	public List<TrackingResponseDTO> getAllTrackings() {
		
		List<Tracking> allTrackings = trackingRepository.findAll();
		
		if(!allTrackings.isEmpty()) {
			
			List<TrackingResponseDTO> responseList = new ArrayList<TrackingResponseDTO>();
			for(Tracking trackings : allTrackings) {
				TrackingResponseDTO responseDTO = new TrackingResponseDTO();
				BeanUtils.copyProperties(trackings, responseDTO);
				responseList.add(responseDTO);
			}
			return responseList;
		}
		throw new TrackingNotFoundException("No Trackings found");
	

	}

	@Override
	public String deleteTrackingById(Long trackingId) {
		Tracking tracking = trackingRepository.findById(trackingId).orElseThrow(() -> new
				TrackingNotFoundException("No trackings have been found with given trackingId : " + trackingId));
		trackingRepository.delete(tracking);	
		return "Tracking have been deleted Sucessfully with given trackingId : " + trackingId;
	}

	@Override
	public TrackingResponseDTO getByTrackingId(Long trackingId) {
		Tracking tracking = trackingRepository.findById(trackingId).orElseThrow(() -> new
				TrackingNotFoundException("No trackings have been found with given trackingId : " + trackingId));
	   String token = ((ServletRequestAttributes)RequestContextHolder.getRequestAttributes()).getRequest().getHeader("Authorization");
	   validateTrackingOwnerShip(tracking, token);
		
		TrackingResponseDTO responseDTO = new TrackingResponseDTO();
		BeanUtils.copyProperties(tracking, responseDTO);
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
	
	private void validateTrackingOwnerShip(ShipmentResponseDTO shipment) {
		Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
		UserPrincipal userPrincipal = (UserPrincipal) authentication.getPrincipal();
		
		boolean isAdmin = authentication.getAuthorities().stream()
							.anyMatch(authority -> authority.getAuthority().equals("ROLE_ADMIN"));
		if(!isAdmin && !userPrincipal.userId().equals(shipment.getSenderId())) {
			throw new AccessDeniedException("You cannot create tracking for anothers user's shipment");
		}
	}

	@Override
	public TrackingResponseDTO getTrackingByShipmentNumberInternal(String shipmentNumber) {

	    Tracking tracking = trackingRepository.findByShipmentNumber(shipmentNumber)
	            .orElseThrow(() -> new TrackingNotFoundException("No trackings have been found with given shipmentNumber : " + shipmentNumber));

	    TrackingResponseDTO responseDTO = new TrackingResponseDTO();
	    BeanUtils.copyProperties(tracking, responseDTO);

	    return responseDTO;
	}
	
}
