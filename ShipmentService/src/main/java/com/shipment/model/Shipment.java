package com.shipment.model;


import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

import com.shipment.util.DeliveryType;
import com.shipment.util.PackageType;
import com.shipment.util.ShipmentStatus;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "shipment")
@Builder
public class Shipment {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "shipmentId")
	private Long shipmentId;
	
	@Column(name = "shipment_Number", nullable = false)
	private String shipmentNumber;
	
	@Column(name = "sender_Id")
	private Long senderId;
	
	@Column(name = "reciver_Name")
	private String reciverName;
	
	@Column(name = "receiver_Phone", unique = true)
	private String receiverPhone;
	
	@Column(name = "receiver_Email", unique = true)
	private String receiverEmail;
	
	@Column(name = "pickup_Address",nullable = false)
	private String pickupAddress;
	
	@Column(name = "pickup_city", nullable = false)
	private String pickUpCity;
	
	@Column(name = "pickup_State", nullable = false)
	private String pickupState;
	
	@Column(name = "pickup_Pincode")
	private String pickupPincode;
	
	@Column(name = "delivery_Address", nullable = false)
	private String deliveryAddress;
	
	@Column(name = "delivery_City", nullable = false)
	private String deliveryCity;
	
	@Column(name = "delivery_State")
	private String deliveryState;
	
	@Column(name = "delivery_Pincode")
	private String deliveryPincode;
	
	@Column(name = "package_Type")
	@Enumerated(EnumType.STRING)
	private PackageType packageType;
	
	@Column(name = "delivery_Type")
	@Enumerated(EnumType.STRING)
	private DeliveryType deliveryType; 
	
	@Column(name = "total_weight")
	private BigDecimal totalWeight;
	
	@Column(name = "total_Price")
	private BigDecimal totalPrice;
	
	@Column(name = " shipmentStatus")
	@Enumerated(EnumType.STRING)
	private ShipmentStatus shipmentStatus;
	
	@Column(name = "expectedDelivery_Date")
	private LocalDate expectedDeliveryDate;
	
	@Column(name = "createdAt")
	private LocalDateTime createdAt;
	
	@Column(name = "updatedAt")
	private LocalDateTime updatedAt;
	
	@Column(name = "remarks")
	private String Remarks;
	
	@OneToMany(mappedBy = "shipment", cascade = CascadeType.ALL)
	private List<ShipmentItem> items;
	
}
