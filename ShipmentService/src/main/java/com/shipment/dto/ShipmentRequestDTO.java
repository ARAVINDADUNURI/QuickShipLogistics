package com.shipment.dto;

import java.math.BigDecimal;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.shipment.util.DeliveryType;
import com.shipment.util.PackageType;

import jakarta.validation.Valid;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ShipmentRequestDTO {
	
		
	@NotNull(message = "shipment number not be empty")
	private String shipmentNumber;
	
	@NotBlank @Size(max = 100)
	private String reciverName;
	
	@NotBlank(message = "reciver Number is required")
	@Pattern(regexp = "^[6-9]\\d{9}$", message = "Enter a valid 10-digit Indian mobile number")
	private String reciverPhone;
	
	@Email
	@NotBlank(message = "reciver Email is required")
	private String reciverEmail;
	
	@NotBlank(message = "pickup address is mandatory")
	private String pickUpAddress;
	
	@NotBlank(message = "pickupcity is required")
	private String pickupCity;
	
	@NotBlank(message = "stete is required")
	private String pickupState;
	
	@NotBlank(message = "pincode is requied")
	private String pickupPincode;
	
	@NotBlank(message = "deliveryState required")
	private String deliveryState;
	
	@NotBlank(message = "delivery address required")
	private String deliveryAddress;
	
	@NotBlank(message = "city required")
	private String deliveryCity;
	
	@NotBlank(message = "delivery pincode Required")
	@Pattern(regexp = "^[1-9][0-9]{5}$", message = "Enter a valid 6-digit delivery pincode")
	private String deliveryPincode;
	
	@NotNull(message = "package not to be empty")
	private PackageType packageType;
	
	@NotNull
	private DeliveryType deliveryType;
	
	@NotNull
	@DecimalMin("0.01")
	private BigDecimal totalWeight;
	
	private String specialInstructions;

	@NotEmpty
	@Valid
	@JsonProperty("items")
	private List<ShipmentItemRequestDTO> items;
}
