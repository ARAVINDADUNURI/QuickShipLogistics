package com.notification.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {
	
	@ExceptionHandler(NotificationNotFoundException.class)
	public ResponseEntity<String> handleNotificationNotFoundException(NotificationNotFoundException notificationNotFoundException){
		return new ResponseEntity<>(notificationNotFoundException.getMessage(),HttpStatus.NOT_FOUND);
	}
	
	@ExceptionHandler(NotificationHistoryNotFoundException.class)
	public ResponseEntity<String> handleNotificationHistoryNotFoundException(NotificationHistoryNotFoundException historyNotFoundException){
		return new ResponseEntity<>(historyNotFoundException.getMessage(), HttpStatus.NOT_FOUND);
	}

}
