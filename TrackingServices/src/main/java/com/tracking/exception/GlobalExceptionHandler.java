package com.tracking.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {
	
	@ExceptionHandler(TrackingNotFoundException.class)
	public ResponseEntity<String> handleTrackingNotFoundException(TrackingNotFoundException trackingNotFoundException){
		return new ResponseEntity<>(trackingNotFoundException.getMessage(), HttpStatus.NOT_FOUND);
	}
	
	@ExceptionHandler(TrackingHistoryNotFoundException.class)
	public ResponseEntity<String> handleTrackingHistoryNotFoundException(TrackingHistoryNotFoundException historyNotFoundException){
		return new ResponseEntity<>(historyNotFoundException.getMessage(), HttpStatus.NOT_FOUND);
	}
	
	@ExceptionHandler(TrackingLocationNotFoundException.class)
	public ResponseEntity<String> handleTrackingLocationNotFoundEcseption(TrackingLocationNotFoundException locationNotFoundException){
		return new ResponseEntity<>(locationNotFoundException.getMessage(), HttpStatus.NOT_FOUND);
	}

}
