package com.eazybytes.accounts.exception;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.jspecify.annotations.Nullable;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.validation.ObjectError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

import com.eazybytes.accounts.dto.ErrorResponseDto;

@ControllerAdvice

public class GlobalExceptionHandler extends ResponseEntityExceptionHandler{
	//by using webrequest.getDescription(False) gives only api info
	@ExceptionHandler(CustomerAlreadyExistsException.class)
	public ResponseEntity<ErrorResponseDto> handleCustomerAlreadyExistsException(CustomerAlreadyExistsException exception,WebRequest webrequest){
		
		ErrorResponseDto errorResponseDto=new ErrorResponseDto(
				webrequest.getDescription(false),
				HttpStatus.BAD_REQUEST,
				exception.getMessage(),
				LocalDateTime.now()
				
				);
		return new ResponseEntity<>(errorResponseDto,HttpStatus.BAD_REQUEST);
	}
	@ExceptionHandler(ResourceNotFoundException.class)
	public ResponseEntity<ErrorResponseDto> handleResourceNotFoundException(ResourceNotFoundException exception,WebRequest webrequest){
		
		ErrorResponseDto errorResponseDto=new ErrorResponseDto(
				webrequest.getDescription(false),
				HttpStatus.NOT_FOUND,
				exception.getMessage(),
				LocalDateTime.now()
				
				);
		return new ResponseEntity<>(errorResponseDto,HttpStatus.BAD_REQUEST);
	}
	
	 @ExceptionHandler(Exception.class)
	    public ResponseEntity<ErrorResponseDto> handleGlobalException(Exception exception,
	            WebRequest webRequest) {
	        ErrorResponseDto errorResponseDTO = new ErrorResponseDto(
	                webRequest.getDescription(false),
	                HttpStatus.INTERNAL_SERVER_ERROR,
	                exception.getMessage(),
	                LocalDateTime.now()
	        );
	        return new ResponseEntity<>(errorResponseDTO, HttpStatus.INTERNAL_SERVER_ERROR);
	    }
	 //this method is for we just send error msg and field value in dto validation for to send to client we need this method it will populate all the fileds and error msgs into map and send as response to outout
	 @Override
	protected  ResponseEntity<Object> handleMethodArgumentNotValid(
				MethodArgumentNotValidException ex, HttpHeaders headers, HttpStatusCode status, WebRequest request) {
		 Map<String,String> validationErrors=new HashMap<>();
		 //this line gives all the validaation error that i mentioned one by one for each error here validation fails and error msg
		 
		 List<ObjectError> validationErrorList=ex.getBindingResult().getAllErrors();
		 validationErrorList.forEach((error)->{
			 String fieldName=((FieldError)error).getField();
			 String validationMsg=error.getDefaultMessage();
			 validationErrors.put(fieldName, validationMsg);
		 });

			return new ResponseEntity<>(validationErrors, HttpStatus.BAD_REQUEST);
		}
	
	    

}
