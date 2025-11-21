package com.alpha.Logistics.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.alpha.Logistics.DTO.ResponseStructure;
import com.alpha.Logistics.entity.Address;
import com.alpha.Logistics.exception.AddressAlreadyPresent;
import com.alpha.Logistics.exception.AddressNotFound;
import com.alpha.Logistics.repository.AddressRepo;

@Service
public class AddressService {
	
	@Autowired
	private AddressRepo adrepo;
	
	public ResponseEntity<ResponseStructure<Address>> SaveAddress(Address address){
		ResponseStructure<Address> respstr = new ResponseStructure<Address>();
		Optional<Address> optadd = adrepo.findById(address.getAddid());
		if(optadd.isPresent())
		{
			throw new AddressAlreadyPresent("Address with id " +address.getAddid() + "is Already Present" );
		}
		else {
			adrepo.save(address);
			respstr.setStatuscode(HttpStatus.OK.value());
			respstr.setMessage("Address with id" + address.getAddid() + "is Saved");
			respstr.setData(address);
		}
		return new ResponseEntity<ResponseStructure<Address>>(respstr,HttpStatus.OK);
			
	}
	
	public ResponseEntity<ResponseStructure<Address>> findbyid(int Addid) {
		Address address = adrepo.findById(Addid).orElseThrow(()->new AddressNotFound("Address with id" + Addid + "Not Found"));
		ResponseStructure<Address> respstr = new ResponseStructure<Address>();
		respstr.setStatuscode(HttpStatus.OK.value());
		respstr.setMessage("Address with id" + Addid+ "Fetched");
		respstr.setData(address);
		
		return new ResponseEntity<ResponseStructure<Address>>(respstr,HttpStatus.OK);
		
	}
	
	public ResponseEntity<ResponseStructure<Address>> deletebyid(int Addid) {
		Address address = adrepo.findById(Addid).orElseThrow(()->new AddressNotFound("Address with id" + Addid + "Not Found"));
		ResponseStructure<Address> respstr = new ResponseStructure<Address>();
		adrepo.deleteById(Addid);
		respstr.setStatuscode(HttpStatus.OK.value());
		respstr.setMessage("Address with id" + Addid+ "Deleted");
		respstr.setData(address);
		
		return new ResponseEntity<ResponseStructure<Address>>(respstr,HttpStatus.OK);
		
	}
	

}
