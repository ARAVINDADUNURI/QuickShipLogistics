package com.shipment.model;

import java.math.BigDecimal;

import com.shipment.util.PackageType;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Entity
@Table(name = "shipmentItem")
public class ShipmentItem {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id")
	private Long id;
	
	@Column(name = "item_Name", nullable = false)
	private String itemName;
	
	@Column(name = "description", length = 1000)
	private String description;
	
	@Column(name = "quantity")
	private Integer quantity;
	
	@Column(name = "weight")
	private BigDecimal weight;
	
	@Column(name = "declared_value")
	private BigDecimal declaredValue;
	
	@Column(name = "package_type")
	@Enumerated(EnumType.STRING)
	private PackageType packageType;
	
	@ManyToOne
	@JoinColumn(name = "shipment_id")
	private Shipment shipment;
	

//	public ShipmentItem(Long id, Shipment shipment, String itemName, String description, Integer quantity,BigDecimal weight,
//			BigDecimal declaredValue, PackageType packageType){
//		
//		this.id = id;
//		this.shipment = shipment;
//		this.itemName = itemName;
//		this.description = description;
//		this.quantity = quantity;
//		this.weight = weight;
//		this.declaredValue = declaredValue;
//		this.packageType = packageType;
//	}
//	
//	public ShipmentItem() {
//		
//	}

}
