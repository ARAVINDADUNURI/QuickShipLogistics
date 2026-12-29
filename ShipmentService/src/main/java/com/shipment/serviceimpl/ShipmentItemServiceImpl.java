package com.shipment.serviceimpl;


import java.util.ArrayList;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import com.quickship.commonsecurity.model.UserPrincipal;
import com.shipment.builder.ShipmentItemBuilder;
import com.shipment.dao.ShipmentItemRepository;
import com.shipment.dao.ShipmentRepository;
import com.shipment.dto.ShipmentItemRequestDTO;
import com.shipment.dto.ShipmentItemResponseDTO;
import com.shipment.exception.ShipmentItemsNotFoundException;
import com.shipment.exception.ShipmentNotFoundException;
import com.shipment.model.Shipment;
import com.shipment.model.ShipmentItem;
import com.shipment.service.ShipmentItemService;

@Service
public class ShipmentItemServiceImpl implements ShipmentItemService {
	
	private static final Logger log = LoggerFactory.getLogger(ShipmentItemService.class);
	
	@Autowired
	ShipmentItemRepository shipmentItemRepository;
	
	@Autowired
	ShipmentRepository shipmentRepository;

	@Override
	public ShipmentItemResponseDTO addShipmentItems(ShipmentItemRequestDTO shipmentItemRequestDTO) {

	    Shipment shipment = shipmentRepository.findById(shipmentItemRequestDTO.getShipmentId())
	            .orElseThrow(() ->{
	            log.warn("Shipments Items not found");
	           	return new ShipmentNotFoundException("Shipment not found with id: " + shipmentItemRequestDTO.getShipmentId());
	            });
	    validateShipmentOwnership(shipment);
	    log.debug("Getting the data from the shipomentBuilder");
	    ShipmentItem shipmentItem = ShipmentItemBuilder.buildCreateShipmentItemFromShipmentRequestDTO(shipmentItemRequestDTO);

	    shipmentItem.setShipment(shipment);
	   

	    ShipmentItem savedItem = shipmentItemRepository.save(shipmentItem);

	    ShipmentItemResponseDTO responseDTO = new ShipmentItemResponseDTO();

	    BeanUtils.copyProperties(savedItem, responseDTO);

	    return responseDTO;
	}

	@Override
	public List<ShipmentItemResponseDTO> getShipmentItemsByShipmentId(Long shipmentId) {
		Shipment shipment = shipmentRepository.findById(shipmentId).orElseThrow(() -> { 
			log.warn("shipments not found with provided ShipmentId :{}", shipmentId);
			return new ShipmentNotFoundException("Shipment not found with provided shipmentId : " + shipmentId);
		});
		validateShipmentOwnership(shipment);
		List<ShipmentItem> itemsList = shipment.getItems();
		
		if(itemsList.isEmpty()) {
			log.warn("Shipments are not found");
			throw new ShipmentItemsNotFoundException("No ShipmentItems are not found with the provided ShipmentId : " + shipmentId);
		}
		List<ShipmentItemResponseDTO> responseList = new ArrayList<ShipmentItemResponseDTO>();
		for (ShipmentItem item : itemsList) {
		ShipmentItemResponseDTO responseDTO = new ShipmentItemResponseDTO();
		BeanUtils.copyProperties(item, responseDTO);
		responseList.add(responseDTO);
		}
		return responseList;
	}

	@Override
	public ShipmentItemResponseDTO getShipmentByItemId(Long id) {
		
		ShipmentItem shipmentItem =  shipmentItemRepository.findById(id).orElseThrow(() -> {
			log.warn("shipments not found with provided shipmentId : {}", id);
			return new ShipmentNotFoundException("No shipments have been found with trhe provided itemId : " + id);
		});
		validateShipmentOwnership(shipmentItem.getShipment());
		ShipmentItemResponseDTO responseDTO = new ShipmentItemResponseDTO();
		BeanUtils.copyProperties(shipmentItem, responseDTO);
		return responseDTO;
		
	}
	
	private void validateShipmentOwnership(Shipment shipment) {

	    UserPrincipal userPrincipal = (UserPrincipal) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

	    boolean isAdmin = userPrincipal.role().equals("ADMIN");

	    if (!isAdmin && !shipment.getSenderId().equals(userPrincipal.userId())) {
	        throw new AccessDeniedException("You are not allowed to access this shipment");
	    }
	}
	

}
