package com.in28minutes.restwebservices.restful_web_services.exception;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class ErrorDetails {
   private LocalDateTime timstamp;
   private String message;
   private String details;
   
   public ErrorDetails(LocalDateTime timestamp, String message, String details) {
	   super();
	   this.timstamp = timestamp;
	   this.message = message;
	   this.details = details;
   }

public LocalDateTime getTimstamp() {
	return timstamp;
}

public String getMessage() {
	return message;
}

public String getDetails() {
	return details;
}
   
}
