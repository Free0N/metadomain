package org.samearch.metadomain.service.controller;

import lombok.extern.slf4j.Slf4j;
import org.samearch.util.service.api.dto.ErrorMessage;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
@Slf4j
public class ErrorHandler {
	@ExceptionHandler
	public ResponseEntity<ErrorMessage> handleError(Exception e) {
		log.error("Catch error: {}", e.getMessage(), e);
		return ResponseEntity
			.status(500)
			.body(new ErrorMessage(e.getMessage()));
	}
}
