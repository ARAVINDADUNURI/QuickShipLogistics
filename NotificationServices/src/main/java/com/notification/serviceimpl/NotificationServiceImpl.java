package com.notification.serviceimpl;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.notification.builder.NotificationBuilder;
import com.notification.client.ShipmentClient;
import com.notification.client.TrackingClient;
import com.notification.dao.NotificationHistoryRepository;
import com.notification.dao.NotificationRepository;
import com.notification.dto.NotificationHistoryResponseDTO;
import com.notification.dto.NotificationRequestDTO;
import com.notification.dto.NotificationResponseDTO;
import com.notification.dto.NotificationUpdateRequestDTO;
import com.notification.dto.ShipmentResponseDTO;
import com.notification.dto.TrackingResponseDTO;
import com.notification.exception.NotificationHistoryNotFoundException;
import com.notification.exception.NotificationNotFoundException;
import com.notification.model.Notification;
import com.notification.model.NotificationHistory;
import com.notification.service.EmailService;
import com.notification.service.NotificationService;
import com.notification.service.SmsService;
import com.notification.utils.NotificationStatus;
import com.notification.utils.NotificationType;

import feign.FeignException;


@Service
public class NotificationServiceImpl implements NotificationService{
	
	private static final Logger log = LoggerFactory.getLogger(NotificationService.class);

	@Value("${internal.api-key}")
	private String internalApiKey;
	
	@Autowired
	NotificationRepository notificationRepository;
	
	@Autowired
	NotificationHistoryRepository historyRepository;
	
	private final EmailService emailService;
	
	private final SmsService smsService;
	
	private final ShipmentClient shipmentClient;
	
	private final TrackingClient trackingClient;
	
	public NotificationServiceImpl(EmailService emailService, SmsService smsService, ShipmentClient shipmentClient, TrackingClient trackingClient) {
		this.emailService = emailService;
		this.smsService = smsService;
		this.shipmentClient = shipmentClient;
		this.trackingClient = trackingClient;
	}
		
	@Override
	public NotificationResponseDTO createNotification(NotificationRequestDTO notificationRequestDTO) {
			
		log.debug("createNotification method in NotificationService : {}", notificationRequestDTO != null ? notificationRequestDTO.getShipmentNumber():null);
		
	    ShipmentResponseDTO shipmentResponseDTO;
	    TrackingResponseDTO trackingResponseDTO;

	    try {
	        shipmentResponseDTO = shipmentClient.getShipmentByShipmentNumber(internalApiKey,notificationRequestDTO.getShipmentNumber());
	        log.info("Shipment details retrieved successfully for shipmentNumber: {}",notificationRequestDTO.getShipmentNumber());

	    } catch (FeignException.NotFound e) {
	    	log.warn("notificationNotfound for shipmentNumber");
	    
	        throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Shipment not found with given shipmentNumber");
	    }

	    try {
	    	trackingResponseDTO = trackingClient.getTrackingByShipmentNumber(internalApiKey,notificationRequestDTO.getShipmentNumber());

	    	log.info("Tracking details retrived sucessfully for shipmentNumber: {}", notificationRequestDTO.getShipmentNumber());

	        if (!shipmentResponseDTO.getShipmentId().equals(trackingResponseDTO.getShipmentId())) {
	        	log.warn("Tracking shipmentNumber is not matched to shipment Service shipmentId");
	            throw new ResponseStatusException( HttpStatus.BAD_REQUEST,"Tracking does not belong to the given shipment");
	        }

	    } catch (FeignException.NotFound e) {
	    	log.warn("Tracking details not found for shipmentNumber : {}", notificationRequestDTO.getShipmentNumber());
	        throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Tracking not found with given shipmentNumber");
	    }
	    
	    log.info("Shipment and Tracking validation completed successfully for shipmentNumber: {}",
	            notificationRequestDTO.getShipmentNumber());
	    log.info("getting data from notificationbuilder");
	    
	    Notification notification = NotificationBuilder.buildCreateNotificationFromNotificationRequestDTO
	    		(notificationRequestDTO,shipmentResponseDTO.getShipmentId(),trackingResponseDTO.getTrackingId());

	    if (notification.getNotificationType() == NotificationType.EMAIL) {

	        boolean emailSent = emailService.sendEmail(
	                notificationRequestDTO.getRecipientEmail(),
	                notificationRequestDTO.getSubject(),
	                notificationRequestDTO.getMessage());

	        if (emailSent) {
	            notification.setNotificationStatus(NotificationStatus.SENT);
	            notification.setSentAt(LocalDateTime.now()); 
	            log.info("Email sent successfully. Notification ID: {}", notification.getNotificationId());
	            
	        } else {
	        	
	        	log.error("Email notification delivery failed. Notification ID: {}",notification.getNotificationId());		 
	            notification.setNotificationStatus(NotificationStatus.FAILED);
	            notification.setFailureReason("Email sending failed due to technical issue");
	        }

	    } else {

	        boolean smsSent = smsService.sendsms(
	                notificationRequestDTO.getRecipientPhone(),
	                notificationRequestDTO.getMessage());
	        
	        if (smsSent) {
	            notification.setNotificationStatus(NotificationStatus.SENT);
	            notification.setSentAt(LocalDateTime.now());  
		        log.info("SMS sent sucessfully for registered mobileno : {}", notification.getNotificationId());
	            
	        } else {
	        	
	        	log.error("SMS notification delivery failed. NotificationId : {}", notification.getNotificationId());
	            notification.setNotificationStatus(NotificationStatus.FAILED);
	            notification.setFailureReason("SMS sending failed due to technical issue");
	        }
	    }

	    notification.setUpdatedAt(LocalDateTime.now());
	   
	    notification = notificationRepository.save(notification); 
	    NotificationHistory history = new NotificationHistory();
	    history.setNotificationId(notification.getNotificationId());
	    history.setNotificationStatus(notification.getNotificationStatus());
	    history.setRemarks(notification.getFailureReason() != null
	            ? notification.getFailureReason()
	            : "Notification " + notification.getNotificationStatus());
	    history.setAttemptedAt(LocalDateTime.now());

	    historyRepository.save(history);

	    NotificationResponseDTO responseDTO = new NotificationResponseDTO();
	    BeanUtils.copyProperties(notification, responseDTO);

	    return responseDTO;
	}

	@Override
	public NotificationResponseDTO getNotificationById(Long notificationId) {
		
		Notification notification =  notificationRepository.findById(notificationId).orElseThrow(() ->  {
			log.warn("Notification not found for id :{}", notificationId);
			return new	NotificationNotFoundException("No notification found with given notification Id : " + notificationId);
		});
		
		log.info("notification found sucessfully with :{}", notificationId);
		NotificationResponseDTO responseDTO = new NotificationResponseDTO();
		BeanUtils.copyProperties(notification, responseDTO);
		return responseDTO;
	}

	@Override
	public List<NotificationResponseDTO> getAllNotifications() {
		
		List<Notification> allNotifications = notificationRepository.findAll();
		log.info("Total Notifications retrived");
		if(!allNotifications.isEmpty()){
			
			List<NotificationResponseDTO> responseList = allNotifications.stream()
				    .map(notification -> {
				        NotificationResponseDTO responseDTO = new NotificationResponseDTO();
				        BeanUtils.copyProperties(notification, responseDTO);
				        return responseDTO;
				    })
				    .collect(Collectors.toList());
					return responseList;
		}
//			List<NotificationResponseDTO> responseList = new ArrayList<NotificationResponseDTO>();
//			for(Notification notifications : allNotifications) {
//				NotificationResponseDTO responseDTO = new NotificationResponseDTO();
//				BeanUtils.copyProperties(notifications, responseDTO);
//				responseList.add(responseDTO);
//			}
//			return responseList;	
//		}
		throw new NotificationNotFoundException("No Notifications found");
	}

	@Override
	public NotificationResponseDTO updateNotification(Long notificationId,NotificationUpdateRequestDTO notificationUpdateRequestDTO) {
		
	log.debug("NotificationId beign updated :{}", notificationId);
		
		Notification notification =  notificationRepository.findById(notificationId).orElseThrow(() -> {
			log.warn("Requested notificstionId unavailabe");
			return new NotificationNotFoundException("Notification not found with give notificationId : " + notificationId);
		});
		
	NotificationUpdateRequestDTO updateRequestDTO = new NotificationUpdateRequestDTO();
	updateRequestDTO.setRecipientName(notificationUpdateRequestDTO.getRecipientName());
	updateRequestDTO.setRecipientEmail(notificationUpdateRequestDTO.getRecipientEmail());
	updateRequestDTO.setRecipientPhone(notificationUpdateRequestDTO.getRecipientPhone());
	updateRequestDTO.setNotificationType(notificationUpdateRequestDTO.getNotificationType());
	updateRequestDTO.setSubject(notificationUpdateRequestDTO.getSubject());
	updateRequestDTO.setMessage(notificationUpdateRequestDTO.getMessage());
	updateRequestDTO.setNotificationStatus(notificationUpdateRequestDTO.getNotificationStatus());
	updateRequestDTO.setFailureReason(notificationUpdateRequestDTO.getFailureReason());
	
	NotificationBuilder.updateNotification(updateRequestDTO, notification);
	notificationRepository.save(notification);
	log.info("Notification updated sucessfully :{}", notificationId);
	
	NotificationResponseDTO responseDTO = new NotificationResponseDTO();
	BeanUtils.copyProperties(notification, responseDTO);
	return responseDTO;
	
	}

	@Override
	public String deleteNotificationById(Long notificationId) {
		
		log.debug("Delete operation started");
		Notification notification =  notificationRepository.findById(notificationId).orElseThrow(() -> {
			log.warn("Requested Id unavailable :{}", notificationId); 
		return new NotificationNotFoundException("No Notifications found with the given notificationId  " + notificationId);
		});
		
		notificationRepository.delete(notification);
		log.info("Notification deleted sucessfully :{}", notificationId);
		return "Notification deleted successfully with notificationId : " + notificationId;
	}

	@Override
	public List<NotificationResponseDTO> getNotificationsByShipmentId(Long shipmentId) {
		
		log.debug("ShipmentId beugn searched :{}", shipmentId);

		List<Notification> shipmentList = notificationRepository.findByShipmentId(shipmentId);
		if(!shipmentList.isEmpty()) {
			List<NotificationResponseDTO> responseList = shipmentList.stream()
					.map(shipment -> {
						NotificationResponseDTO responseDTO = new NotificationResponseDTO();
						BeanUtils.copyProperties(shipment, responseDTO);
						return responseDTO;
					})
						.collect(Collectors.toList());
			return responseList;
		}
		log.warn("Notification not found by shipmentId :{}", shipmentId);
		throw new NotificationNotFoundException("Notifications are not found with given ShipmentId : " +  shipmentId);
	}

	@Override
	public List<NotificationHistoryResponseDTO> getNotificationHistoryByNotificationId(Long notificationId) {
		Notification notification = notificationRepository.findById(notificationId)
		        .orElseThrow(() -> new NotificationNotFoundException("Notification not found with ID: " + notificationId));
		
		List<NotificationHistory> notificationHistoryList = historyRepository.findByNotificationId(notificationId);
					if(!notificationHistoryList.isEmpty()) {
			
			List<NotificationHistoryResponseDTO> responseList = notificationHistoryList.stream()
					.map(history -> {
						NotificationHistoryResponseDTO responseDTO = new NotificationHistoryResponseDTO();
						BeanUtils.copyProperties(history, responseDTO);
						return responseDTO;
					})
					.collect(Collectors.toList());
					return responseList;
		}
		log.warn("Invalid notification Id :{}", notificationId);
		throw new NotificationHistoryNotFoundException("No NotificationHistory found for the given notificationId : " + notificationId);
	}
	
}
