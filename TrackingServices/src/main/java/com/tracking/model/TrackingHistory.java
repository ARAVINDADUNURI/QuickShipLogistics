package com.tracking.model;

import java.time.LocalDateTime;

import com.tracking.utils.TrackingStatus;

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
@Entity
@Table(name = "tracking_History")
@Builder
public class TrackingHistory {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "history_id")
	private Long historyId;
	
	@Column(name = "previous_state")
	@Enumerated(EnumType.STRING)
	private  TrackingStatus previousStatus;
	
	@Column(name = "current_status")
	@Enumerated(EnumType.STRING)
	private TrackingStatus currentStatus;
	
	@Column(name = "current_city")
	private String currentCity;
	
	@Column(name = "current_state")
	private String currentState;
	
	@Column(name = "remarks")
	private String remarks;
	
	@Column(name = "updated_At")
	private LocalDateTime updatedAt;
	
	@ManyToOne
	@JoinColumn(name = "tracking_id")
	private Tracking tracking;

}
