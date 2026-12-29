package com.notification.model;

import java.time.LocalDateTime;

import com.notification.utils.NotificationStatus;
import com.notification.utils.NotificationType;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

	

@Entity
@Table(name = "notification")
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Notification {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "notification_id")
	private Long notificationId;
	
	@Column(name = "shipment_Id")
	private Long shipmentId;
	
	@Column(name = "tracking_id")
	private Long trackingId;
	
	@Column(name = "recipient_name")
	private String recipientName;
	
	@Column(name = "recipient_email", unique = true)
	private String recipientEmail;
	
	@Column(name = "recipient_phone", unique = true)
	private String recipientPhone;
	
	@Column(name = "notification_type")
	@Enumerated(EnumType.STRING)
	private NotificationType notificationType;
	
	@Column(name = "subject")
	private	String	Subject;
	
	@Column(name = "message")
	private String message;
	
	@Column(name = "notification_status")
	@Enumerated(EnumType.STRING)
	private NotificationStatus notificationStatus;
	
	@Column(name ="failure_reason")
	private String failureReason;
	
	@Column(name = "sent_at")
	private LocalDateTime sentAt;
	
	@Column(name = "created_at")
	private LocalDateTime createdAt;
	
	@Column(name = "updated_at")
	private LocalDateTime updatedAt;
	

}
