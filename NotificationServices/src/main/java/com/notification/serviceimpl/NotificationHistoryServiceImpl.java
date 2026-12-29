package com.notification.serviceimpl;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.notification.builder.NotificationHistoryBuilder;
import com.notification.client.ShipmentClient;
import com.notification.dao.NotificationHistoryRepository;
import com.notification.dao.NotificationRepository;
import com.notification.dto.NotificationHistoryRequestDTO;
import com.notification.dto.NotificationHistoryResponseDTO;
import com.notification.exception.NotificationHistoryNotFoundException;
import com.notification.model.NotificationHistory;
import com.notification.service.NotificationHistoryService;

@Service
public class NotificationHistoryServiceImpl implements NotificationHistoryService {
	
	private static final Logger log = LoggerFactory.getLogger(NotificationHistoryService.class);
	
		@Autowired
		NotificationHistoryRepository notificationHistoryRepository;
		
		@Autowired
		NotificationRepository notificationRepository;
		
		@Autowired
		ShipmentClient shipmentClient;

	@Override
	public NotificationHistoryResponseDTO createNotificationHistory(NotificationHistoryRequestDTO notificationHistoryRequestDTO){
		
	   NotificationHistory notificationHistory = NotificationHistoryBuilder.buildcreateNotificationHistoryByNotificationHistoryRequestDTO(notificationHistoryRequestDTO);
	   log.info("Retrived data from notificationBuilder");
	  	   
	   notificationHistory = notificationHistoryRepository.save(notificationHistory);
	   log.info("NotificationHistory created Sucessfully in database" );
	   
	   NotificationHistoryResponseDTO  historyResponseDTO = new NotificationHistoryResponseDTO();
	   BeanUtils.copyProperties(notificationHistory, historyResponseDTO);
		return historyResponseDTO;
	}

	@Override
	public NotificationHistoryResponseDTO getNotificationHistoryById(Long historyId) {
				
				NotificationHistory notificationHistory = notificationHistoryRepository.findById(historyId).orElseThrow(() -> {
					log.warn("NotificationHistory not found with historyId :{}", historyId);
					return new NotificationHistoryNotFoundException("History not found with thw provided historyId : " + historyId);
				});
				
				NotificationHistoryResponseDTO historyResponseDTO = new NotificationHistoryResponseDTO();
				BeanUtils.copyProperties(notificationHistory, historyResponseDTO);
				return historyResponseDTO;
		
	}

	@Override
	public List<NotificationHistoryResponseDTO> getNotificationHistoryByNotificationId(Long notificationId) {
		
	List<NotificationHistory> notificationHistoryList = notificationHistoryRepository.findByNotificationId(notificationId);
	log.info("notification history fetchd by notificationId :{}", notificationId);
	if(!notificationHistoryList.isEmpty()) {
		
		List<NotificationHistoryResponseDTO> responseList = notificationHistoryList.stream()
				.map(history -> {
					NotificationHistoryResponseDTO historyResponseDTO = new NotificationHistoryResponseDTO();
					BeanUtils.copyProperties(history, historyResponseDTO);
					return historyResponseDTO;
				})
				.collect(Collectors.toList());
				return responseList;
	}
		log.warn("Notification history not found by notificationId :{}", notificationId);
		throw new NotificationHistoryNotFoundException("No notificationHistory found with provided notificationId : " + notificationId);
	}

	@Override
	public List<NotificationHistoryResponseDTO> getAllNotificationHistory() {
		
		List<NotificationHistory> notificationHistoryList = notificationHistoryRepository.findAll();
		log.info("Data fetchd sucessfully from database..!!");
		
		if(notificationHistoryList != null && !notificationHistoryList.isEmpty()) {
			
			List<NotificationHistoryResponseDTO> responseList = new ArrayList<NotificationHistoryResponseDTO>();
			
			for(NotificationHistory history : notificationHistoryList) {
				NotificationHistoryResponseDTO historyResponseDTO = new NotificationHistoryResponseDTO();
				BeanUtils.copyProperties(history, historyResponseDTO);
				responseList.add(historyResponseDTO);
			}
			return responseList;
		}
		log.warn("No notification history not found");
		throw new NotificationHistoryNotFoundException("No Notification history have been found..!!");
	}
	
}

