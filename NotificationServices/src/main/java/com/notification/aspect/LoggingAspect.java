package com.notification.aspect;

import java.util.Arrays;
import java.util.List;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

import com.notification.controller.NotificationController;
import com.notification.dto.NotificationResponseDTO;

@Aspect
@Component
public class LoggingAspect {
	
	private final NotificationController notificationController;
	private static final Logger log = LoggerFactory.getLogger(LoggingAspect.class);
	
	LoggingAspect(NotificationController notificationController){
		this.notificationController = notificationController;
	}
	
	@EventListener(ApplicationReadyEvent.class)
	public void onApplicationReady() {
		log.info("Notification Service is started sucessfully and ready to take the requests..!!");
	}
	
	@Before("execution(*com.notification.controller..*.*(..))")
	public void requestRecived(JoinPoint joinPoint) {
		log.info("Request recived :{}", joinPoint.getSignature().getName());
	}
	
	@Before("execution(*com.notification.controller..*.*(..))")
	public void logBefore(JoinPoint joinpoint) {
		log.info("Entered into method : {}", joinpoint.getSignature().getName());
	}
	
	@AfterReturning("execution(*com.notification.controller..*.*(..))")
	public void logAfterMethodComplete(JoinPoint joinPoint) {
		log.info("Method Completed Sucessfully : {}", joinPoint.getSignature().getName());
	}
	
	@AfterReturning("execution(*com.notification.controller..*.*(..))")
	public void logRecordSavedSucessfully(JoinPoint joinPoint) {
		log.info("Recored saved sucessfully..!! : {}", joinPoint.getSignature().getName());
	}
	
	@After("execution(*com.notification.controller..*.*(..))")
	public void logAfter(JoinPoint joinpoint) {
		log.info("Rerurning From method : {}", joinpoint.getSignature().getName());
	}
	
	@AfterReturning("execution(* com.notification.controller..*.*(..))")
	public void logAfterUpdated(JoinPoint joinPoint) {
		log.info("notification details Updated Sucessfully");
	}
	
	@After("execution(* com.notification.controller..*.*(..))")
	public void logExcecutionTimeCompleted(JoinPoint executionTime) {
		log.info("ExcecutionCompleted in {} ms ", executionTime);
	}
	
//	Debugging Levels starts from here
	
	@Before("execution(* com.notification.controller..*.*(..))")
	public void logMethodArguments(JoinPoint joinPoint) {
		log.debug("Method Arguments :{}", Arrays.toString(joinPoint.getArgs()));
	}
	
	@AfterReturning("execution(* com.notification.controller..*.*(..))")
	public void logFetchingDatafromDatabase(JoinPoint joinPoint) {
		log.debug("Fetching the details from the database..!!");
	}
	
	@Before("execution(* com.notification.controller..*.*(..))")
	public void logValidatingRequest(JoinPoint joinPoint) {
		log.debug("Validating the request:{}", joinPoint.getSignature().getName());
	}
	
	@Before("execution(* com.notification.controller..*.*(..))")
	public void logSavingTheData(JoinPoint joinPoint) {
	log.debug("Saving the data into the database");
	}
	
	@AfterReturning(
			pointcut = "execution(* com.notification.controller..*.*(..)",
			returning = "responseList"
			)
	public void logAfterDataRetrived(JoinPoint joinPoint, List<NotificationResponseDTO> responseList) {
		log.debug("Retrived Transactions from database{}", responseList.size());
	}
	
	@After("execution(* com.notification.controller..*.*(..)")
	public void logAfterCompletion(JoinPoint joinPoint) {
		log.debug("DataBase Operation Completed  Sucessfully");
	}
	
//	Warn Level from here
	
	@AfterThrowing("execution(* com.notification.controller..*.*(..))")
	public void logDataNotFound(JoinPoint joinPoint) {
		log.warn("No Data found for the request ", joinPoint.getSignature().getName());
	}
	
	@AfterThrowing("execution(* com.notification.controller..*.*(..)")
	public void logInvalifInput(JoinPoint joinPoint) {
		log.warn("Invalid Input Recived");
	}
	
	@Before("execution(* com.notification.controller..*.*(..)")
	public void logDepricatedAPIUsage(JoinPoint joinPoint) {
		log.warn("Deprcated Endpoint Invoked");
	}
	
//	Error Levels from here..!!
	
	@AfterThrowing(pointcut = "execution(* com.notification.serviceimpl..*.*(..)",
			throwing = "exception"
			)
	public void handleException(Exception exception) {
		log.error("Encountered Exception : {}", exception.getMessage());
	}
	
	@AfterThrowing(
			pointcut = "execution(* com.notification.serviceimpl..*.*(..)",
			throwing = "exception"
			)
	public void handleDataBaseException(Exception exception) {
		log.error("Encountered Exception : {}", exception.getMessage());
	}
}
