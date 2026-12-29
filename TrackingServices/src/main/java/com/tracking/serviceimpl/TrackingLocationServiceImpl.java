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
import com.tracking.builder.TrackingLocationBuilder;
import com.tracking.client.ShipmentClient;
import com.tracking.dao.TrackingLocationrepository;
import com.tracking.dao.TrackingRepository;
import com.tracking.dto.ShipmentResponseDTO;
import com.tracking.dto.TrackingLocationRequestDTO;
import com.tracking.dto.TrackingLocationResponseDTO;
import com.tracking.exception.TrackingLocationNotFoundException;
import com.tracking.exception.TrackingNotFoundException;
import com.tracking.model.Tracking;
import com.tracking.model.TrackingLocation;
import com.tracking.service.TrackingLocationService;

import io.swagger.v3.oas.models.OpenAPI;

@Service
public class TrackingLocationServiceImpl implements TrackingLocationService {

	private final OpenAPI customOpenAPI;

	@Autowired
	TrackingRepository trackingRepository;
	
	@Autowired
	TrackingLocationrepository trackingLocationrepository;
	
	@Autowired
	ShipmentClient shipmentClient;

	TrackingLocationServiceImpl(OpenAPI customOpenAPI) {
		this.customOpenAPI = customOpenAPI;
	}
	
	@Override
	public TrackingLocationResponseDTO createTrackingLocation(TrackingLocationRequestDTO locationRequestDTO) {
		
		TrackingLocation buildTrackingLocation = TrackingLocationBuilder.buildCreateTrackingLocationFromTracingLocationRequesrtDTO(locationRequestDTO);
		Tracking tracking = trackingRepository.findById(locationRequestDTO.getTrackingId())
			    								.orElseThrow(() -> new TrackingNotFoundException("Tracking not found"));
		String token = ((ServletRequestAttributes)RequestContextHolder.getRequestAttributes()).getRequest().getHeader("Authorization");
		validateTrackingOwnerShip(tracking, token);
		
		buildTrackingLocation.setTracking(tracking);
		TrackingLocation savedLocations = trackingLocationrepository.save(buildTrackingLocation);
		TrackingLocationResponseDTO responseDTO = new TrackingLocationResponseDTO();
		BeanUtils.copyProperties(savedLocations, responseDTO);
		return responseDTO;
	}

	@Override
	public List<TrackingLocationResponseDTO> getTrackingLocationsByTrackingId(Long trackingId) {
	
	Tracking tracking =	trackingRepository.findById(trackingId).orElseThrow(() -> new 
			  		TrackingNotFoundException("No trackings are found with given trackingId : " + trackingId));
	String token = ((ServletRequestAttributes)RequestContextHolder.getRequestAttributes()).getRequest().getHeader("Authorization");
	validateTrackingOwnerShip(tracking, token);
	
	List<TrackingLocation> trackingLocation = trackingLocationrepository.findByTracking_TrackingId(trackingId);
	if(!trackingLocation.isEmpty()) {
	
	List<TrackingLocationResponseDTO> responseList = new ArrayList<TrackingLocationResponseDTO>();
	for(TrackingLocation location : trackingLocation) {
		TrackingLocationResponseDTO responseDTO = new TrackingLocationResponseDTO();
		BeanUtils.copyProperties(location, responseDTO);
		responseList.add(responseDTO);
		
	}
		return responseList;
	}
	throw new TrackingLocationNotFoundException("no tracking locations found with given tracking id : " + trackingId);
	}

	@Override
	public TrackingLocationResponseDTO getTrackingByLocationId(Long locationId) {


		TrackingLocation trackingLocation = trackingLocationrepository.findById(locationId).orElseThrow(() -> new 
									TrackingLocationNotFoundException("No trackings found for provided locationId : " + locationId));
		Tracking tracking = trackingRepository.findById(trackingLocation.getTracking().getTrackingId()).orElseThrow(() -> new 
									TrackingNotFoundException("Tracking not found"));
		String token = ((ServletRequestAttributes)RequestContextHolder.getRequestAttributes()).getRequest().getHeader("Authorization");
		validateTrackingOwnerShip(tracking, token);
				
		TrackingLocationResponseDTO responseDTO =  new TrackingLocationResponseDTO();
		BeanUtils.copyProperties(trackingLocation, responseDTO);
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
