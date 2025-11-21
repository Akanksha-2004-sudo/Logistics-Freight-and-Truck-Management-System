package com.alpha.Logistics.exception;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.validation.ObjectError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.alpha.Logistics.DTO.ResponseStructure;

@RestControllerAdvice
public class GlobalException {
	
	@ExceptionHandler(CarrierNotFound.class)
	public ResponseEntity<ResponseStructure<String>> CarrierNotfound() {
		ResponseStructure<String> respstr = new ResponseStructure<String>();
		respstr.setStatuscode(HttpStatus.NOT_FOUND.value());
		respstr.setMessage("Carrier Not Found");
		respstr.setData("Not Found");
		
		return new ResponseEntity<ResponseStructure<String>>(respstr,HttpStatus.FOUND);
	}
	
	@ExceptionHandler(CarrierAlreadyPresent.class)
	public ResponseEntity<ResponseStructure<String>> CarrierAlreadyPresent() {
		ResponseStructure<String> respstr = new ResponseStructure<String>();
		respstr.setStatuscode(HttpStatus.ALREADY_REPORTED.value());
		respstr.setMessage("Carrier Already Present");
		respstr.setData("Already Present");
		
		return new ResponseEntity<ResponseStructure<String>>(respstr,HttpStatus.FOUND);
	}
	
	@ExceptionHandler(TruckNotFound.class)
	public ResponseEntity<ResponseStructure<String>> TruckNotfound() {
		ResponseStructure<String> respstr = new ResponseStructure<String>();
		respstr.setStatuscode(HttpStatus.NOT_FOUND.value());
		respstr.setMessage("Truck Not Found");
		respstr.setData("Not Found");
		
		return new ResponseEntity<ResponseStructure<String>>(respstr,HttpStatus.FOUND);
	}
	
	@ExceptionHandler(TruckAlreadyPresent.class)
	public ResponseEntity<ResponseStructure<String>> TruckAlreadyPresent() {
		ResponseStructure<String> respstr = new ResponseStructure<String>();
		respstr.setStatuscode(HttpStatus.ALREADY_REPORTED.value());
		respstr.setMessage("Truck Already Present");
		respstr.setData("Already Present");
		
		return new ResponseEntity<ResponseStructure<String>>(respstr,HttpStatus.FOUND);
	}
	
	@ExceptionHandler(DriverNotFound.class)
	public ResponseEntity<ResponseStructure<String>> DriverNotfound() {
		ResponseStructure<String> respstr = new ResponseStructure<String>();
		respstr.setStatuscode(HttpStatus.NOT_FOUND.value());
		respstr.setMessage("Driver Not Found");
		respstr.setData("Not Found");
		
		return new ResponseEntity<ResponseStructure<String>>(respstr,HttpStatus.FOUND);
	}
	
	@ExceptionHandler(DriverAlreadyPresent.class)
	public ResponseEntity<ResponseStructure<String>> DriverAlreadyPresent() {
		ResponseStructure<String> respstr = new ResponseStructure<String>();
		respstr.setStatuscode(HttpStatus.ALREADY_REPORTED.value());
		respstr.setMessage("Driver Already Present");
		respstr.setData("Already Present");
		
		return new ResponseEntity<ResponseStructure<String>>(respstr,HttpStatus.FOUND);
	}
	
	@ExceptionHandler(AddressNotFound.class)
	public ResponseEntity<ResponseStructure<String>> AddressNotfound() {
		ResponseStructure<String> respstr = new ResponseStructure<String>();
		respstr.setStatuscode(HttpStatus.NOT_FOUND.value());
		respstr.setMessage("Address Not Found");
		respstr.setData("Not Found");
		
		return new ResponseEntity<ResponseStructure<String>>(respstr,HttpStatus.FOUND);
	}
	
	@ExceptionHandler(AddressAlreadyPresent.class)
	public ResponseEntity<ResponseStructure<String>> AddressAlreadyPresent() {
		ResponseStructure<String> respstr = new ResponseStructure<String>();
		respstr.setStatuscode(HttpStatus.ALREADY_REPORTED.value());
		respstr.setMessage("Address Already Present");
		respstr.setData("Already Present");
		
		return new ResponseEntity<ResponseStructure<String>>(respstr,HttpStatus.FOUND);
	}
	
	@ExceptionHandler(OrderNotFound.class)
	public ResponseEntity<ResponseStructure<String>> OrderNotFound() {
		ResponseStructure<String> respstr = new ResponseStructure<String>();
		respstr.setStatuscode(HttpStatus.NOT_FOUND.value());
		respstr.setMessage("Address Not Found");
		respstr.setData("Not Found");
		
		return new ResponseEntity<ResponseStructure<String>>(respstr,HttpStatus.FOUND);
		
	}
	
	
	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ResponseEntity<ResponseStructure<Map<String, String>>> handleMethodArgumentNotValidException(MethodArgumentNotValidException ex)
	{
		List<ObjectError> errors = ex.getAllErrors();
		Map<String, String> errorMap = new HashMap<String, String>();
		for(ObjectError objectError : errors) {
			FieldError fieldError = (FieldError) objectError;
			errorMap.put(fieldError.getField(), objectError.getDefaultMessage());
		}
		
		ResponseStructure<Map<String, String>> responseStructure = new ResponseStructure<Map<String, String>>();
		responseStructure.setStatuscode(HttpStatus.NOT_ACCEPTABLE.value());
		responseStructure.setMessage("INVALID DATA ENTERED");
		responseStructure.setData(errorMap);
		
		return new  ResponseEntity <ResponseStructure<Map<String, String>>>(responseStructure,HttpStatus.OK);
	}
	

}
