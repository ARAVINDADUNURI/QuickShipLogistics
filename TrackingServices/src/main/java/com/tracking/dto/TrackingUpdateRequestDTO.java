package com.tracking.dto;

import com.tracking.utils.TrackingStatus;

public class TrackingUpdateRequestDTO {
	
	private TrackingStatus currentStatus;
	
	private String currentCity;
	
	private String currentState;
	
	private String remarks;
	
	public TrackingUpdateRequestDTO() {
		
	}

	public TrackingUpdateRequestDTO(TrackingStatus currentStatus, String currentCity, String currentState,
			String remarks) {
		super();
		this.currentStatus = currentStatus;
		this.currentCity = currentCity;
		this.currentState = currentState;
		this.remarks = remarks;
	}

	public TrackingStatus getCurrentStatus() {
		return currentStatus;
	}

	public void setCurrentStatus(TrackingStatus currentStatus) {
		this.currentStatus = currentStatus;
	}

	public String getCurrentCity() {
		return currentCity;
	}

	public void setCurrentCity(String currentCity) {
		this.currentCity = currentCity;
	}

	public String getCurrentState() {
		return currentState;
	}

	public void setCurrentState(String currentState) {
		this.currentState = currentState;
	}

	public String getRemarks() {
		return remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}
	
	
}
