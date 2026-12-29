package com.notification.dto;

import org.antlr.v4.runtime.misc.NotNull;

import com.notification.utils.NotificationType;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class NotificationRequestDTO {
	
	@NotNull
	private String shipmentNumber;
	
	@NotBlank
	private String recipientName;
	
	@Email
	private String recipientEmail;
	
	@Pattern(regexp = "^[6-9]\\d{9}$",message = "Enter a valid 10-digit mobile number")
	private String recipientPhone;

	@NotNull
	private NotificationType notificationType;
	
	@NotBlank
	private String subject;
	
	@NotBlank
	private String message;

}
