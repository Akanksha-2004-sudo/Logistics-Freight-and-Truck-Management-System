package com.alpha.Logistics.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.alpha.Logistics.DTO.ResponseStructure;
import com.alpha.Logistics.entity.Carrier;
import com.alpha.Logistics.exception.CarrierAlreadyPresent;
import com.alpha.Logistics.exception.CarrierNotFound;
import com.alpha.Logistics.repository.CarrierRepo;

@Service
public class Carrierservice  {
	
	@Autowired
	private CarrierRepo carrepo;
	
	
	public ResponseEntity<ResponseStructure<Carrier>> SaveCarrier(Carrier carrier){
		ResponseStructure<Carrier> respstr = new ResponseStructure<Carrier>();
		Optional<Carrier> optcar = carrepo.findById(carrier.getCarrierid());
		if(optcar.isPresent())
		{
			throw new CarrierAlreadyPresent("Carrier with id " +carrier.getCarrierid() + "is Already Present" );
		}
		else {
			respstr.setStatuscode(HttpStatus.OK.value());
			respstr.setMessage("Carrier with id" + carrier.getCarrierid() + "is Saved");
			respstr.setData(carrepo.save(carrier));
		}
		return new ResponseEntity<ResponseStructure<Carrier>>(respstr,HttpStatus.OK);
			
	}
	
	public ResponseEntity<ResponseStructure<Carrier>> findbyid(int carrierid) {
		Carrier carrier = carrepo.findById(carrierid).orElseThrow(()->new CarrierNotFound("Carrier with id" + carrierid + "Not Found"));
		ResponseStructure<Carrier> respstr = new ResponseStructure<Carrier>();
		respstr.setStatuscode(HttpStatus.OK.value());
		respstr.setMessage("Carrier with id" + carrierid+ "Fetched");
		respstr.setData(carrier);
		
		return new ResponseEntity<ResponseStructure<Carrier>>(respstr,HttpStatus.OK);
		
	}
	
	public ResponseEntity<ResponseStructure<Carrier>> deletebyid(int carrierid) {
		Carrier carrier = carrepo.findById(carrierid).orElseThrow(()->new CarrierNotFound("Carrier with id" + carrierid + "Not Found"));
		ResponseStructure<Carrier> respstr = new ResponseStructure<Carrier>();
		carrepo.deleteById(carrierid);
		respstr.setStatuscode(HttpStatus.OK.value());
		respstr.setMessage("Carrier with id" + carrierid+ "Deleted");
		respstr.setData(carrier);
		
		return new ResponseEntity<ResponseStructure<Carrier>>(respstr,HttpStatus.OK);
	}
	
	
	

}
