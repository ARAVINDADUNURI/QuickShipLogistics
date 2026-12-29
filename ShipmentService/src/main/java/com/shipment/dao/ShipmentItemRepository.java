package com.shipment.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.shipment.model.ShipmentItem;

@Repository
public interface ShipmentItemRepository extends JpaRepository<ShipmentItem, Long> {
	
	public List<ShipmentItem> findByShipment_ShipmentId(Long id);
	
	public void deleteByShipment_ShipmentId(Long id);
	

}
