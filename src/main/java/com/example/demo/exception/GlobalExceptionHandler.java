package com.example.demo.exception;

import java.time.LocalDateTime;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import com.example.demo.dto.ErrorResponse;

import jakarta.servlet.http.HttpServletRequest;




@ControllerAdvice
public class GlobalExceptionHandler {
	
	//ResourceNotFoundException -> 404
	@ExceptionHandler(ResourceNotFoundException.class)
	public ResponseEntity<ErrorResponse> resourceNotFound(ResourceNotFoundException ex, HttpServletRequest request){
		return buildErrorResponse(HttpStatus.NOT_FOUND, ex.getMessage(), request.getRequestURI());
	}
	
	//BadRequestException -> 400
	@ExceptionHandler(BadRequestException.class)
	public ResponseEntity<ErrorResponse> badRequest(BadRequestException ex, HttpServletRequest request){
		return buildErrorResponse(HttpStatus.BAD_REQUEST, ex.getMessage(), request.getRequestURI());
	}
	
	//Unauthorized -> 401
	@ExceptionHandler(UnauthorizedException.class)
	public ResponseEntity<ErrorResponse> unauthorized(UnauthorizedException ex, HttpServletRequest request){
		return buildErrorResponse(HttpStatus.UNAUTHORIZED, ex.getMessage(), request.getRequestURI());
	}
	
	//Conflict -> 409
	public ResponseEntity<ErrorResponse> alreadyExistsException(ConflictException ex, HttpServletRequest request){
		return buildErrorResponse(HttpStatus.CONFLICT, ex.getMessage(), request.getRequestURI());
	}
	
	//Internal server error -> 500
	@ExceptionHandler(Exception.class)
	public ResponseEntity<ErrorResponse> exception(Exception ex, HttpServletRequest request){
		return buildErrorResponse(HttpStatus.INTERNAL_SERVER_ERROR, "Something went wrong", request.getRequestURI());
	}
	
	//Private Methond to construct body
	private ResponseEntity<ErrorResponse> buildErrorResponse(HttpStatus status, String message, String path){
		ErrorResponse response = new ErrorResponse(LocalDateTime.now(), status.value(), status.getReasonPhrase(), message, path);
		return new ResponseEntity<ErrorResponse>(response, status);
	}
	
/* Another way of sending exception messages with body */
	
//    @ExceptionHandler(CustomException.class)
//    public ResponseEntity<Map<String, Object>> handleResponseStatusException(CustomException ex) {
//        Map<String, Object> body = new HashMap<>();
//        body.put("timestamp", LocalDateTime.now());
//        body.put("status", 400);
//        body.put("error", ex.getMessage());
//        return new ResponseEntity<>(body, HttpStatus.BAD_REQUEST);
//    }
//
//    @ExceptionHandler(Exception.class)
//    public ResponseEntity<Map<String, Object>> handleGenericException(Exception ex) {
//        Map<String, Object> body = new HashMap<>();
//        body.put("timestamp", LocalDateTime.now());
//        body.put("error", "Internal Server Error");
//        body.put("status", HttpStatus.INTERNAL_SERVER_ERROR.value());
//        return new ResponseEntity<>(body, HttpStatus.INTERNAL_SERVER_ERROR);
//    }
	

}
