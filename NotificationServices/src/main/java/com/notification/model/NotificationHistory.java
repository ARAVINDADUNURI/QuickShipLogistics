package com.notification.model;

import java.time.LocalDateTime;

import com.notification.utils.NotificationStatus;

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
@Table(name = "notification_history")
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class NotificationHistory {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = " history_id")
	private Long historyId;
	
	@Column(name = "notification_Id")
	private Long notificationId;
	
	@Column(name = "notification_status")
	@Enumerated(EnumType.STRING)
	private NotificationStatus notificationStatus;
	
	@Column(name = "remarks")
	private String remarks;
	
	@Column(name = "attempted_at")
	private LocalDateTime attemptedAt;

}
