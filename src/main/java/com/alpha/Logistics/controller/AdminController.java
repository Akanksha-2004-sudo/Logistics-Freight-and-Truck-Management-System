package com.alpha.Logistics.controller;

import java.sql.Date;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.alpha.Logistics.DTO.LoadingDTO;
import com.alpha.Logistics.DTO.OrdersDTO;
import com.alpha.Logistics.DTO.ResponseStructure;
import com.alpha.Logistics.DTO.UnloadingDTO;
import com.alpha.Logistics.entity.Address;
import com.alpha.Logistics.entity.Carrier;
import com.alpha.Logistics.entity.Driver;
import com.alpha.Logistics.entity.Orders;
import com.alpha.Logistics.entity.Truck;
import com.alpha.Logistics.service.AddressService;
import com.alpha.Logistics.service.Carrierservice;
import com.alpha.Logistics.service.Driverservice;
import com.alpha.Logistics.service.OrderService;
import com.alpha.Logistics.service.Truckservice;

import jakarta.validation.Valid;

@RestController
public class AdminController {
	
	
	
	@Autowired
	private Carrierservice carserv;
	
	@PostMapping("/savecarrier")
	public ResponseEntity<ResponseStructure<Carrier>> saveCarrier( @RequestBody @Valid Carrier carrier) {	
		 return carserv.SaveCarrier(carrier);
	}
	
	@GetMapping("/findbycarid/{carrierid}")
	public ResponseEntity<ResponseStructure<Carrier>> findbycarid(@PathVariable int carrierid)
	{
		return carserv.findbyid(carrierid);
	}
	
	@GetMapping("/deletecarid/{carrierid}")
	public ResponseEntity<ResponseStructure<Carrier>> deletebyid(@PathVariable int carrierid) {
		return carserv.deletebyid(carrierid);
	}
	
	
	
	
	
	@Autowired
	private Driverservice driserv;
	
	@PostMapping("/savedriver")
	public ResponseEntity<ResponseStructure<Driver>> savedriver( @RequestBody @Valid Driver driver)
	{
		return driserv.SaveDriver(driver);
	}
	
	@GetMapping("/findbydrivid/{driverid}")
	public ResponseEntity<ResponseStructure<Driver>> findbydrivid(@PathVariable  int driverid) {
		return driserv.findbyid(driverid);	
	}
	
	@GetMapping("/deletebydrivid/{driverid}")
	public ResponseEntity<ResponseStructure<Driver>> deletebydrivid(@PathVariable int driverid) {
		return driserv.deletebyid(driverid);	
	}
	
	@GetMapping("updatedriverbytruckcarrier/{driverid}/{truckid}/{carrierid}")
	public ResponseEntity<ResponseStructure<Driver>> updatedriverbytruckcarrier(@PathVariable int driverid, @PathVariable int truckid, @PathVariable int carrierid) {
		return driserv.updatedriverbytruckcarrier(driverid, truckid, carrierid);
	}
	
	
	
	@Autowired
	private Truckservice truserv;
	@PostMapping("/savetruck")
	public ResponseEntity<ResponseStructure<Truck>> savetruck(@RequestBody @Valid Truck truck)
	{
		return truserv.SaveTruck(truck);
	}
	
	@GetMapping("/findbytruid/{truckid}")
	public ResponseEntity<ResponseStructure<Truck>> findbytruid(@PathVariable int truckid) {
		return truserv.findbyid(truckid);
	}
	
	@GetMapping("/deletebytruid/{truckid}")
	public ResponseEntity<ResponseStructure<Truck>> deletebytruid(@PathVariable int truckid) {
		return truserv.deletebyid(truckid);
	}
	
	@GetMapping("/updatetruckbycarrier/{truckid}/{carrierid}")
	public ResponseEntity<ResponseStructure<Truck>> updatetruckbycarrier(@PathVariable int truckid, @PathVariable int carrierid) {
		return truserv.updatetruckbycarrier(truckid, carrierid);
	}
	
	
	
	@Autowired
	private AddressService adserv;
	@PostMapping("/saveAddress")
	public ResponseEntity<ResponseStructure<Address>> saveaddress(@RequestBody @Valid Address address) {
		return adserv.SaveAddress(address);
	}
	
	@GetMapping("/findbyadid/{Addid}")
	public ResponseEntity<ResponseStructure<Address>> findbyadid(@PathVariable int Addid) {
		return adserv.findbyid(Addid);
	}
	
	@GetMapping("/deletebyadid/{Addid}")
	public ResponseEntity<ResponseStructure<Address>> deletebyadid(@PathVariable int Addid) {
		return adserv.deletebyid(Addid);
	}
	
	
	
	
	@Autowired
	private OrderService orderserv;
	
	@GetMapping("/updateorderbytruckid/{orderid}/{truckid}")
	public ResponseEntity<ResponseStructure<Orders>> updateorderbytruckid(@PathVariable int orderid, @PathVariable int truckid) {
		return orderserv.UpdateOrderByAssigningCarrier(orderid, truckid);
	}
	
	@GetMapping("/updateorderbyloaddatetime/{orderid}")
	public ResponseEntity<ResponseStructure<Orders>> updateorderbyloaddatetime(@PathVariable int orderid, @RequestBody @Valid LoadingDTO loaddto ) {
		return orderserv.UpdateOrderByLoadingDateTime(orderid, loaddto);
		
	}
	
	@GetMapping("/updateorderbyunloaddatetime/{orderid}")
	public ResponseEntity<ResponseStructure<Orders>> updateorderbyunloaddatetime(@PathVariable int orderid,@RequestBody @Valid UnloadingDTO unloaddto) {
		return orderserv.UpdateOrderByUnLoadingDateTime(orderid, unloaddto);
	}
	
	


}
