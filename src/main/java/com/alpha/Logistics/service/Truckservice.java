package com.alpha.Logistics.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.alpha.Logistics.DTO.ResponseStructure;
import com.alpha.Logistics.entity.Carrier;
import com.alpha.Logistics.entity.Truck;
import com.alpha.Logistics.exception.CarrierAlreadyPresent;
import com.alpha.Logistics.exception.CarrierNotFound;
import com.alpha.Logistics.exception.TruckAlreadyPresent;
import com.alpha.Logistics.exception.TruckNotFound;
import com.alpha.Logistics.repository.CarrierRepo;
import com.alpha.Logistics.repository.TruckRepo;

@Service
public class Truckservice {
	
	@Autowired
	private TruckRepo trurepo;
	
	@Autowired
	private CarrierRepo carrepo;
	
	public ResponseEntity<ResponseStructure<Truck>> SaveTruck(Truck truck){
		ResponseStructure<Truck> respstr = new ResponseStructure<Truck>();
		Optional<Truck> optcar = trurepo.findById(truck.getTruckid());
		if(optcar.isPresent())
		{
			throw new TruckAlreadyPresent("Truck with id " +truck.getTruckid() + "is Already Present" );
		}
		else {
			respstr.setStatuscode(HttpStatus.OK.value());
			respstr.setMessage("Truck with id" + truck.getTruckid() + "is Saved");
			respstr.setData(trurepo.save(truck));
		}
		return new ResponseEntity<ResponseStructure<Truck>>(respstr,HttpStatus.OK);
			
	}
	
	public ResponseEntity<ResponseStructure<Truck>> findbyid(int truckid) {
		Truck truck = trurepo.findById(truckid).orElseThrow(()->new TruckNotFound("Truck with id" + truckid + "Not Found"));
		ResponseStructure<Truck> respstr = new ResponseStructure<Truck>();
		respstr.setStatuscode(HttpStatus.OK.value());
		respstr.setMessage("Truck with id" + truckid+ "Fetched");
		respstr.setData(truck);
		
		return new ResponseEntity<ResponseStructure<Truck>>(respstr,HttpStatus.OK);
		
	}
	
	public ResponseEntity<ResponseStructure<Truck>> deletebyid(int truckid) {
		Truck truck = trurepo.findById(truckid).orElseThrow(()->new TruckNotFound("Truck with id" + truckid + "Not Found"));
		ResponseStructure<Truck> respstr = new ResponseStructure<Truck>();
		trurepo.deleteById(truckid);
		respstr.setStatuscode(HttpStatus.OK.value());
		respstr.setMessage("Truck with id" + truckid+ "Deleted");
		respstr.setData(truck);
		
		return new ResponseEntity<ResponseStructure<Truck>>(respstr,HttpStatus.OK);
	}
	
	public ResponseEntity<ResponseStructure<Truck>> updatetruckbycarrier(int truckid , int carrierid) {
		Truck truck = trurepo.findById(truckid).orElseThrow(()->new TruckNotFound("Truck with id" + truckid + "Not Found"));
		Carrier carrier = carrepo.findById(carrierid).orElseThrow(()->new CarrierNotFound("Carrier with id" + carrierid + "Not Found"));
		ResponseStructure<Truck> respstr = new ResponseStructure<Truck>();
		truck.setCarrier(carrier);
		trurepo.save(truck);
		
		respstr.setStatuscode(HttpStatus.OK.value());
		respstr.setMessage("Truck with id" + truck.getTruckid() + "is Saved");
		respstr.setData(trurepo.save(truck));
		
		return new ResponseEntity<ResponseStructure<Truck>>(respstr,HttpStatus.OK);
	}
		
	}

