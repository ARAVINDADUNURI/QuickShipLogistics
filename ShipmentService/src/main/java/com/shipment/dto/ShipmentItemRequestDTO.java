package com.shipment.dto;

import java.math.BigDecimal;

import com.shipment.util.PackageType;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ShipmentItemRequestDTO {
	
	@NotBlank(message =  "itemname required")
	private String itemName;

	@Size(max = 1000)
	private String description;
	
	@NotNull(message = "quantity is required")
	@Min(value = 1, message = "Quantity must be atleast one")
	private Integer quantity;
	
	@NotNull(message = "Weight  is required")
	@DecimalMin(value = "0.01", message = "weight must be greater than 0")
	private BigDecimal weight;
	
	@NotNull(message = "declared value is required")
	@DecimalMin(value = "0.01", message = "declared value greater than 0")
	private BigDecimal declaredValue;
	
	@NotNull(message = "package type is required")
	private PackageType packageType;
	
	private Long shipmentId;

}
