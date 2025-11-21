package com.alpha.Logistics.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.alpha.Logistics.DTO.ResponseStructure;
import com.alpha.Logistics.entity.Carrier;
import com.alpha.Logistics.entity.Driver;
import com.alpha.Logistics.entity.Truck;
import com.alpha.Logistics.exception.CarrierNotFound;
import com.alpha.Logistics.exception.DriverAlreadyPresent;
import com.alpha.Logistics.exception.DriverNotFound;
import com.alpha.Logistics.exception.TruckNotFound;
import com.alpha.Logistics.repository.CarrierRepo;
import com.alpha.Logistics.repository.DriverRepo;
import com.alpha.Logistics.repository.TruckRepo;

@Service
public class Driverservice {
	
	@Autowired
	private DriverRepo drirepo;
	
	@Autowired
	private TruckRepo trurepo;
	
	@Autowired
	private CarrierRepo carrepo;
	
	
	public ResponseEntity<ResponseStructure<Driver>> SaveDriver(Driver driver) {
		ResponseStructure<Driver> respstr = new ResponseStructure<Driver>();
		Optional<Driver> optdri = drirepo.findById(driver.getDriverid());
		if(optdri.isPresent())
		{
			throw new DriverAlreadyPresent("Driver with id " + driver.getDriverid() + "is Already Present");
		}
		else {
			respstr.setStatuscode(HttpStatus.OK.value());
			respstr.setMessage("Driver with id " + driver.getDriverid() + "is Saved");
			respstr.setData(drirepo.save(driver));
		}
		return  new ResponseEntity<ResponseStructure<Driver>>(respstr,HttpStatus.OK);
	}
	
	public ResponseEntity<ResponseStructure<Driver>> findbyid(int driverid) {
		Driver driver = drirepo.findById(driverid).orElseThrow(()->new DriverNotFound("Driver with id" + driverid + "Not Found"));
		ResponseStructure<Driver> respstr = new ResponseStructure<Driver>();
		respstr.setStatuscode(HttpStatus.OK.value());
		respstr.setMessage("Carrier with id" + driverid+ "Fetched");
		respstr.setData(driver);
		
		return new ResponseEntity<ResponseStructure<Driver>>(respstr,HttpStatus.OK);
		
	}
	
	public ResponseEntity<ResponseStructure<Driver>> deletebyid(int driverid) {
		Driver driver = drirepo.findById(driverid).orElseThrow(()->new DriverNotFound("Driver with id" + driverid + "Not Found"));
		ResponseStructure<Driver> respstr = new ResponseStructure<Driver>();
		drirepo.deleteById(driverid);
		respstr.setStatuscode(HttpStatus.OK.value());
		respstr.setMessage("driver with id" + driverid+ "Deleted");
		respstr.setData(driver);
		
		return new ResponseEntity<ResponseStructure<Driver>>(respstr,HttpStatus.OK);
	}
	
	public ResponseEntity<ResponseStructure<Driver>> updatedriverbytruckcarrier(int driverid, int truckid, int carrierid) {
		ResponseStructure<Driver> respstr = new ResponseStructure<Driver>();
		Driver driver = drirepo.findById(driverid).orElseThrow(()->new DriverNotFound("Driver with id" + driverid + "Not Found"));
		Truck truck = trurepo.findById(truckid).orElseThrow(()->new TruckNotFound("Truck with id" + truckid + "Not Found"));
		Carrier carrier = carrepo.findById(carrierid).orElseThrow(()->new CarrierNotFound("Carrier with id" + carrierid + "Not Found"));
		
		driver.setCarrier(carrier);
		driver.setTruck(truck);
		drirepo.save(driver);
		respstr.setStatuscode(HttpStatus.OK.value());
		respstr.setMessage("driver with id" + driverid+ "Saved");
		respstr.setData(driver);
		
		return new ResponseEntity<ResponseStructure<Driver>>(respstr,HttpStatus.OK);
		
	}

}
