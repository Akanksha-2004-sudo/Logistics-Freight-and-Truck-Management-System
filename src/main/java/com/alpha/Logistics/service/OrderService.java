package com.alpha.Logistics.service;

import java.sql.Date;
import java.sql.Time;
import java.time.LocalDate;
import java.time.LocalTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.alpha.Logistics.DTO.LoadingDTO;
import com.alpha.Logistics.DTO.OrdersDTO;
import com.alpha.Logistics.DTO.ResponseStructure;
import com.alpha.Logistics.DTO.UnloadingDTO;
import com.alpha.Logistics.entity.Address;
import com.alpha.Logistics.entity.Cargo;
import com.alpha.Logistics.entity.Loading;
import com.alpha.Logistics.entity.Orders;
import com.alpha.Logistics.entity.Truck;
import com.alpha.Logistics.entity.Unloading;
import com.alpha.Logistics.exception.AddressNotFound;
import com.alpha.Logistics.exception.OrderNotFound;
import com.alpha.Logistics.exception.TruckNotFound;
import com.alpha.Logistics.exception.TruckOverLoaded;
import com.alpha.Logistics.repository.AddressRepo;
import com.alpha.Logistics.repository.CargoRepo;
import com.alpha.Logistics.repository.CarrierRepo;
import com.alpha.Logistics.repository.LoadingRepo;
import com.alpha.Logistics.repository.OrderRepo;
import com.alpha.Logistics.repository.TruckRepo;
import com.alpha.Logistics.repository.UnloadingRepo;

@Service
public class OrderService {
	
	@Autowired
	private OrderRepo ordersrepo;
	@Autowired
	private CargoRepo cargorepo;
	@Autowired
	  private AddressRepo addressrepo;
	  @Autowired
	  private LoadingRepo loadingrepo;
	  @Autowired
	  private UnloadingRepo unloadingrepo;
	  @Autowired
	  private CarrierRepo carrierrepo;
	  @Autowired
	  private TruckRepo truckrepo;
	  
	  public ResponseEntity<ResponseStructure<Orders>> PlaceOrders(OrdersDTO orderDto) {
	     
		   Orders orders=new Orders();
		
		   orders.setOrderdate(orderDto.getOrderdate());
		   orders.setOrderstatus(orderDto.getOrderstatus());
		   
		   double cost= 100*(orderDto.getWeight()*orderDto.getCargococunt());
		   
		   orders.setOrdercost(cost);
		   
		   Cargo cargo= new Cargo();
		   cargo.setCargoname(orderDto.getCargoname());
		   cargo.setDescription(orderDto.getCargodescrption());
		   cargo.setCount(orderDto.getCargococunt());
		   cargo.setWeight(orderDto.getWeight());
		   cargorepo.save(cargo);
		   orders.setCargo(cargo);
		   
		   Address loadaddress= addressrepo.findById(orderDto.getLoadingaddressid()).orElseThrow(()->new AddressNotFound("Address with id "+ orderDto.getLoadingaddressid()+" is not Found"));
		    
		   Loading loading=new Loading();
		   loading.setAddress(loadaddress);
		  
		   loadingrepo.save(loading);
		   orders.setLoading(loading);
		   
		   Address unloadaddress=addressrepo.findById(orderDto.getUnloadingaddressid()).orElseThrow(()-> new AddressNotFound("Address with id "+ orderDto.getLoadingaddressid()+" is not Found") );
		   
		   Unloading unloading=new Unloading();
		   unloading.setAddress(unloadaddress);
		   
		   unloadingrepo.save(unloading);
		   orders.setUnloading(unloading);
		   
		   
		   ordersrepo.save(orders);
		   
		   ResponseStructure<Orders> rs=new ResponseStructure<Orders>();
		   rs.setStatuscode(HttpStatus.OK.value());
		   rs.setMessage("Order with id "+orders.getOrderid()+" is saved");
		   rs.setData(orders);
		   
		   return new ResponseEntity<ResponseStructure<Orders>>(rs, HttpStatus.OK);

	   }
	
	// ASSIGNING A CARRIER TO THE ORDER   
	   public ResponseEntity<ResponseStructure<Orders>> UpdateOrderByAssigningCarrier(int orderid,int truckid) {
		   
		   Orders orders=ordersrepo.findById(orderid).orElseThrow(()->new OrderNotFound("Order with id "+orderid+" is Not Found"));
		   Truck truck=truckrepo.findById(truckid).orElseThrow(()-> new TruckNotFound("Truck with id "+truckid+" is Not Found"));
		   
		   
		   double truckcapacity=truck.getCapacity();
		   double orderweight=orders.getCargo().getWeight()*orders.getCargo().getCount();
		   
		   if(truckcapacity>=orderweight) {
			   
			   truck.setCapacity( truck.getCapacity()-orderweight);
			   orders.setCarrier(truck.getCarrier());
			   truck.setStatus("IN_TRANSIT");
               truckrepo.save(truck);
               ordersrepo.save(orders);
            
           ResponseStructure<Orders> rs=new ResponseStructure<Orders>();
 		   rs.setStatuscode(HttpStatus.OK.value());
 		   rs.setMessage("Order with id "+orderid+" is UPDATED By assigning Carrier with id "+truck.getCarrier()+"  ");
 		   rs.setData(orders);
 		   
 		   return new ResponseEntity<ResponseStructure<Orders>>(rs, HttpStatus.OK);
            
		   }
		   else {
			    
			   throw new TruckOverLoaded("Truck with id "+truck.getTruckid()+" is Overloaded");
			   
		        }
		   
	   }
	    //*	   UPDATE ORDER BY LOADING DETAILS(DATE AND TIMNE)
	   public ResponseEntity<ResponseStructure<Orders>> UpdateOrderByLoadingDateTime(int orderid, LoadingDTO loaddto) {
		     
		   Orders orders=ordersrepo.findById(orderid).orElseThrow(()-> new OrderNotFound("Order with id "+orderid+" is not Found"));
		   orders.getLoading().setLoadDate(loaddto.getLoaddate());
		   orders.getLoading().setLoadTime(loaddto.getLoadtime());
		   
		   orders.setOrderstatus("Pending");
		   ordersrepo.save(orders);

		   ResponseStructure<Orders> rs=new ResponseStructure<Orders>();
		   
		   rs.setStatuscode(HttpStatus.OK.value());
		   rs.setMessage("Order with id "+orderid+" is UPDATED By assigning Loading Date and Time ");
		   rs.setData(orders);
		   
		   return new ResponseEntity<ResponseStructure<Orders>>(rs, HttpStatus.OK);  
	   } 
	   
	   public ResponseEntity<ResponseStructure<Orders>> UpdateOrderByUnLoadingDateTime(int orderid, UnloadingDTO unloaddto) {
		     
		   Orders orders=ordersrepo.findById(orderid).orElseThrow(()-> new OrderNotFound("Order with id "+orderid+" is not Found"));
		   orders.getUnloading().setUnloadDate(unloaddto.getUnloadDate());
		   orders.getUnloading().setUnloadTime(unloaddto.getUnloadTime());
		   
		   ordersrepo.save(orders);

		   ResponseStructure<Orders> rs=new ResponseStructure<Orders>();
		   
		   rs.setStatuscode(HttpStatus.OK.value());
		   rs.setMessage("Order with id "+orderid+" is UPDATED By assigning Unloading Date and Time ");
		   rs.setData(orders);
		   
		   return new ResponseEntity<ResponseStructure<Orders>>(rs, HttpStatus.OK);   
	   }
	   
	   
	   
	   public ResponseEntity<ResponseStructure<Orders>> OrderCancellation(int orderid) {
		   Orders orders=ordersrepo.findById(orderid).orElseThrow(()-> new OrderNotFound("Order with id "+orderid+" is not Found"));
		   ResponseStructure<Orders> rs=new ResponseStructure<Orders>(); 
		   if(orders.getOrderstatus().equals("placed") ) {
			   orders.setOrderstatus("Cancelled");
			   ordersrepo.save(orders);
		   }
		   else {
			   rs.setStatuscode(HttpStatus.OK.value());
			   rs.setMessage("Order cannot be cancelled because Order is " + orders.getOrderstatus() + "");
			   rs.setData(orders);
		   }
		   
		   return new ResponseEntity<ResponseStructure<Orders>>(rs, HttpStatus.OK);
	   }
	

}
