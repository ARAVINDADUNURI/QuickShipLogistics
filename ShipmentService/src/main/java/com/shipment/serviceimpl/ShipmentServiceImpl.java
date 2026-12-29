package com.shipment.serviceimpl;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import com.quickship.commonsecurity.model.UserPrincipal;
import com.shipment.builder.ShipmentBuilder;
import com.shipment.builder.ShipmentItemBuilder;
import com.shipment.dao.ShipmentRepository;
import com.shipment.dto.ShipmentItemRequestDTO;
import com.shipment.dto.ShipmentItemResponseDTO;
import com.shipment.dto.ShipmentRequestDTO;
import com.shipment.dto.ShipmentResponseDTO;
import com.shipment.dto.ShipmentStatusUpdateDTO;
import com.shipment.dto.ShipmentTrackingResponseDTO;
import com.shipment.dto.UpdateShipmentRequestDTO;
import com.shipment.exception.ShipmentNotFoundException;
import com.shipment.model.Shipment;
import com.shipment.model.ShipmentItem;
import com.shipment.service.ShipmentService;
import com.shipment.util.DeliveryType;
import com.shipment.util.ShipmentStatus;
@Service
public class ShipmentServiceImpl  implements ShipmentService{
	
	private static final Logger log = LoggerFactory.getLogger(ShipmentService.class);
	
	@Autowired
	ShipmentRepository shipmentRepository;
	
	@Override
	public ShipmentResponseDTO createShipment(ShipmentRequestDTO shipmentRequestDTO) {

	    // Create Shipment
	    Shipment shipment = ShipmentBuilder.buildCreateShipmentFromShipmentRequestDTO(shipmentRequestDTO);
	    Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
	    UserPrincipal userPrincipal = (UserPrincipal) authentication.getPrincipal();
		shipment.setSenderId(userPrincipal.userId());
	    // Create ShipmentItems
	    List<ShipmentItem> shipmentItems = new ArrayList<>();

	    for (ShipmentItemRequestDTO itemDTO : shipmentRequestDTO.getItems()) {
	    	log.debug("Getting the data from shipmentBuilder");
	        ShipmentItem shipmentItem = ShipmentItemBuilder.buildCreateShipmentItemFromShipmentRequestDTO(itemDTO);

	        shipmentItem.setShipment(shipment);
	        shipmentItems.add(shipmentItem);
	    }
	    // Set ShipmentItems
	    log.info("Setting the required shipment values");
	    shipment.setItems(shipmentItems);
	    shipment.setDeliveryType(DeliveryType.EXPRESS);
	    shipment.setExpectedDeliveryDate(LocalDate.now());
	    BigDecimal totalPrice = calculateTotalPrice(shipment);
	    shipment.setTotalPrice(totalPrice);

	    // Save Shipment
	   Shipment savedShipment = shipmentRepository.save(shipment);
	   
	   // Map Shipment Response
	    ShipmentResponseDTO responseDTO = new ShipmentResponseDTO();
	    BeanUtils.copyProperties(savedShipment, responseDTO);

	    // Map ShipmentItem Responses
	    List<ShipmentItemResponseDTO> responseList = new ArrayList<>();
	    for (ShipmentItem item : savedShipment.getItems()) {

	        ShipmentItemResponseDTO itemResponseDTO = new ShipmentItemResponseDTO();

	        BeanUtils.copyProperties(item, itemResponseDTO);

	        responseList.add(itemResponseDTO);
	    }
	    responseDTO.setItems(responseList);

	    return responseDTO;
	}
	
	
	@Override
	public ShipmentResponseDTO getShipmentById(Long shipmentId) {
		
		Shipment shipment =  shipmentRepository.findById(shipmentId)
				.orElseThrow(() -> {
				log.warn("Shipment not found with shipmentId :{}", shipmentId);
				return new ShipmentNotFoundException("Shipment not found with the provided id " + shipmentId);
				});
		
		validateShipmentOwnership(shipment);
		ShipmentResponseDTO responseDTO = new ShipmentResponseDTO();
		
		BeanUtils.copyProperties(shipment, responseDTO);
		
		List<ShipmentItemResponseDTO> shipmentItemResponseDTO = new ArrayList<ShipmentItemResponseDTO>();
		responseDTO.setItems(shipmentItemResponseDTO);
		for(ShipmentItem shipmentItem : shipment.getItems()) {
			ShipmentItemResponseDTO itemResponseDTO = new ShipmentItemResponseDTO();
			BeanUtils.copyProperties(shipmentItem, itemResponseDTO);
			shipmentItemResponseDTO.add(itemResponseDTO);
			
		}
		
		return responseDTO;
	}

	@Override
	public ShipmentResponseDTO getShipmentByNumber(String shipmentNumber) {

		Shipment shipment = shipmentRepository.findByShipmentNumber(shipmentNumber)
				.orElseThrow(() -> {
					log.warn("Shipment not found with shipmnet number:{}", shipmentNumber);
					return new ShipmentNotFoundException("No shipment have found with given ShipmentNumber" + shipmentNumber);
				});
		
		validateShipmentOwnership(shipment);
		ShipmentResponseDTO responseDTO = new ShipmentResponseDTO();
		BeanUtils.copyProperties(shipment, responseDTO);
		
		List<ShipmentItemResponseDTO> itemResponseDTO = new ArrayList<ShipmentItemResponseDTO>();
		responseDTO.setItems(itemResponseDTO);
		for(ShipmentItem shipmentItem : shipment.getItems()) {
			ShipmentItemResponseDTO itemsResponseDTO = new ShipmentItemResponseDTO();
			BeanUtils.copyProperties(shipmentItem, itemsResponseDTO);
			itemResponseDTO.add(itemsResponseDTO);	
		}
		
		return responseDTO;
	}

	@Override
	public List<ShipmentResponseDTO> getShipmentsBySenderId(Long senderId) {
		
		List<Shipment> shipment = shipmentRepository.findBySenderId(senderId);
		validateShipmentOwnership(senderId);

		if(shipment.isEmpty()) {
			throw new ShipmentNotFoundException("Shipmnets Not found For this sender Id : " + senderId);
		}
		
		List<ShipmentResponseDTO> shipmentsList = new ArrayList<ShipmentResponseDTO>();
		for (Shipment shipments : shipment) {
			ShipmentResponseDTO responseDTO = new ShipmentResponseDTO();
			BeanUtils.copyProperties(shipments, responseDTO);
			
			List<ShipmentItem> items = shipments.getItems();
			List<ShipmentItemResponseDTO> itemresponseDTO = new ArrayList<ShipmentItemResponseDTO>();
			responseDTO.setItems(itemresponseDTO);
			
			for(ShipmentItem itemsList : items) {
				ShipmentItemResponseDTO responseDTOs = new ShipmentItemResponseDTO();
				BeanUtils.copyProperties(itemsList, responseDTOs);
				itemresponseDTO.add(responseDTOs);
				
			}
			shipmentsList.add(responseDTO);
		}
		return shipmentsList;

	}

	@Override
	public List<ShipmentResponseDTO> getAllShipments() {
		
			log.debug("fetching the data from the database");
			List<Shipment> shipment = shipmentRepository.findAll();
			
			if(shipment.isEmpty()) {
				log.warn("Shipments not found");
				throw new ShipmentNotFoundException("Shipments Not found");
			}
			
			List<ShipmentResponseDTO> shipmentList = new ArrayList<ShipmentResponseDTO>();
			
			for(Shipment shipments : shipment) {
				ShipmentResponseDTO responseDTO = new ShipmentResponseDTO();
				BeanUtils.copyProperties(shipments, responseDTO);
				
				List<ShipmentItem> items = shipments.getItems();
				List<ShipmentItemResponseDTO> itemresponseDTO = new ArrayList<ShipmentItemResponseDTO>();
				responseDTO.setItems(itemresponseDTO);
				
				for(ShipmentItem itemsList : items) {
					ShipmentItemResponseDTO responseDTOs = new ShipmentItemResponseDTO();
					BeanUtils.copyProperties(itemsList, responseDTOs);
					itemresponseDTO.add(responseDTOs);
					
				}
				shipmentList.add(responseDTO);
			}
			return shipmentList;
			
	}

	@Override
	public ShipmentResponseDTO updateShipmentStatusbyId(Long shipmentId, ShipmentStatusUpdateDTO statusUpdateDTO) {
			
		Shipment shipment = shipmentRepository.findById(shipmentId).orElseThrow(() ->{
			log.warn("Shipment not found :{}", shipmentId);
			return new ShipmentNotFoundException("Shipment not found with the provided Id : " + shipmentId);
		});
		
		ShipmentStatusUpdateDTO  updateDTO = new ShipmentStatusUpdateDTO();
		updateDTO.setShipmentStatus(ShipmentStatus.CONFIRMED);
		updateDTO.setRemarks("Informal Address Type please provide formal");
		ShipmentBuilder.UpdateShipmentStatus(statusUpdateDTO, shipment);
		shipmentRepository.save(shipment);
		log.info("data saved into database..!!");
		
		ShipmentResponseDTO responseDTO = new ShipmentResponseDTO();
		BeanUtils.copyProperties(shipment, responseDTO);
		return responseDTO;
		
	}

	@Override
	public String cancelShipmentById(Long shipmentId) {
		
		Shipment shipment = shipmentRepository.findById(shipmentId).orElseThrow(() -> {
			log.warn("shipment not found :{}", shipmentId);
			return new ShipmentNotFoundException("Shipment Not found with the provided id : " + shipmentId);});
		
			validateShipmentOwnership(shipment);
			if(shipment.getShipmentStatus() == ShipmentStatus.CANCELLED ||shipment.getShipmentStatus() == ShipmentStatus.DELIVERED) {
				
			log.warn("Shipment cannot be cancelled because its current status is: {}", shipment.getShipmentStatus());	
			throw new ShipmentNotFoundException("Shipment is already " + shipment.getShipmentStatus() +" with provided shipment Id : " + shipmentId);
		}
		
		ShipmentStatusUpdateDTO statusUpdateDTO = new ShipmentStatusUpdateDTO();
		statusUpdateDTO.setShipmentStatus(ShipmentStatus.CANCELLED);
		ShipmentBuilder.UpdateShipmentStatus(statusUpdateDTO, shipment);
		shipmentRepository.save(shipment);
		
		log.info("Data saved into database");
		
		ShipmentResponseDTO responseDTO = new ShipmentResponseDTO();
		BeanUtils.copyProperties(statusUpdateDTO, responseDTO);
		return "Shimpment Cancelled Sucessfull with the provided Id : " + shipmentId;
	}

	@Override
	public ShipmentTrackingResponseDTO getShipmentTrackingById(Long shipmentId) {
			
		Shipment shipment = shipmentRepository.findById(shipmentId).orElseThrow(() -> {
			log.warn("Shipment not found for tracking request. ShipmentId: {}", shipmentId);
			return new ShipmentNotFoundException("Shipment Not found with provided ShipmentId : " + shipmentId);
		});
		
		validateShipmentOwnership(shipment);
		ShipmentTrackingResponseDTO responseDTO = new ShipmentTrackingResponseDTO();
		BeanUtils.copyProperties(shipment, responseDTO);
		return responseDTO;
		
	}

	@Override
	public ShipmentResponseDTO getShipmentByNumberInternal(String shipmentNumber) {

	    Shipment shipment = shipmentRepository.findByShipmentNumber(shipmentNumber)
	            .orElseThrow(() -> {
	                log.warn("Shipment not found with shipment number: {}", shipmentNumber);
	                return new ShipmentNotFoundException("No shipment found with given ShipmentNumber: " + shipmentNumber);
	            });

	    ShipmentResponseDTO responseDTO = new ShipmentResponseDTO();
	    BeanUtils.copyProperties(shipment, responseDTO);

	    List<ShipmentItemResponseDTO> itemResponseDTO = new ArrayList<>();
	    responseDTO.setItems(itemResponseDTO);

	    for (ShipmentItem shipmentItem : shipment.getItems()) {
	        ShipmentItemResponseDTO itemsResponseDTO = new ShipmentItemResponseDTO();
	        BeanUtils.copyProperties(shipmentItem, itemsResponseDTO);
	        itemResponseDTO.add(itemsResponseDTO);
	    }

	    return responseDTO;
	}
	@Override
	public ShipmentResponseDTO updateShipment(Long shipmentId, UpdateShipmentRequestDTO updateShipmentRequestDTO) {
			
		Shipment shipment = shipmentRepository.findById(shipmentId).orElseThrow(() ->{
			log.warn("No shipments not found :{}", shipmentId);
			return new ShipmentNotFoundException("No Shipments has been found with the provided shipmentId : " + shipmentId);
		});
		
		validateShipmentOwnership(shipment);
		ShipmentBuilder.UpdateShipmentBuilder(updateShipmentRequestDTO, shipment);
		shipment.setDeliveryAddress(updateShipmentRequestDTO.getDeliveryAddress());
		shipment.setReceiverPhone(updateShipmentRequestDTO.getReciverPhone());
		shipment.setTotalWeight(updateShipmentRequestDTO.getTotalWeight());
	
		shipmentRepository.save(shipment);
		log.info("data saved sucessfully in dastabase");
		ShipmentResponseDTO responseDTO = new ShipmentResponseDTO();
		BeanUtils.copyProperties(shipment, responseDTO);
		return  responseDTO;
	}
	
	public BigDecimal calculateTotalPrice(Shipment shipment) {
		
		BigDecimal baseCharge = BigDecimal.valueOf(50);
		BigDecimal totalWeight = shipment.getTotalWeight();
		BigDecimal amount = totalWeight.multiply(BigDecimal.valueOf(20));
		
		BigDecimal deliveryCharge =  switch(shipment.getDeliveryType()) {
									case STANDARD -> BigDecimal.ZERO;
									case EXPRESS -> BigDecimal.valueOf(50);
									case SAME_DAY -> BigDecimal.valueOf(100);
									case OVER_NIGHT -> BigDecimal.valueOf(75);
			
		};
		
		BigDecimal totalPrice = baseCharge.add(amount).add(deliveryCharge);
		return totalPrice;
		
	}
	private void validateShipmentOwnership(Shipment shipment) {

	    Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
	    UserPrincipal userPrincipal = (UserPrincipal) authentication.getPrincipal();
	    boolean isAdmin = authentication.getAuthorities().stream()
	    				.anyMatch(authority ->
	                    authority.getAuthority().equals("ROLE_ADMIN"));

	    if (!isAdmin && !userPrincipal.userId().equals(shipment.getSenderId())) {
	        throw new AccessDeniedException("You cannot access another user's shipment");
	    }
	}
	
	private void validateShipmentOwnership(Long senderId) {

	    Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
	    UserPrincipal userPrincipal = (UserPrincipal) authentication.getPrincipal();
	    boolean isAdmin = authentication.getAuthorities().stream()
	            			.anyMatch(authority -> authority.getAuthority().equals("ROLE_ADMIN"));

	    if (!isAdmin && !userPrincipal.userId().equals(senderId)) {
	        throw new AccessDeniedException("You cannot access another user's shipments");
	    }
	}

}

