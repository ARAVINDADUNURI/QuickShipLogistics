package com.shipment.dao;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.shipment.dto.ShipmentStatusUpdateDTO;
import com.shipment.model.Shipment;
import com.shipment.model.ShipmentItem;
import com.shipment.util.ShipmentStatus;

@Repository
public interface ShipmentRepository extends JpaRepository<Shipment, Long> {
	
	public Optional<Shipment> findByShipmentNumber(String shipmentNumber);
	
	public List<Shipment> findBySenderId(Long senderId);
	
	public List<Shipment> findShipmentByShipmentStatus(ShipmentStatus shipmentStatus);
	
	public boolean existsByShipmentNumber(String shipmentNumber);


	
	
	

}
