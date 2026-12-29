package com.shipment.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {
	
	@ExceptionHandler(ShipmentNotFoundException.class)
	public ResponseEntity<String> handleShipmentNotFoundException(ShipmentNotFoundException shipmentNotFoundException){
		return new ResponseEntity<>(shipmentNotFoundException.getMessage(), HttpStatus.NOT_FOUND);
	}
	
	@ExceptionHandler(ShipmentItemsNotFoundException.class)
	public ResponseEntity<String> handleShipmentItemsNotFoundException(ShipmentItemsNotFoundException shipmentItemsNotFoundException){
		return new ResponseEntity<>(shipmentItemsNotFoundException.getMessage(), HttpStatus.NOT_FOUND);
	}

}
