package com.alpha.Logistics.entity;

import org.hibernate.validator.constraints.Length;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotEmpty;

@Entity
public class Truck {
	@Id
	private int truckid;
	@Length(min=3, max= 10)
	private String truckname;
	@NotEmpty
	private String number;
	@Min(value = 200)
	@Max(value = 10000)
	private double capacity;
	@NotEmpty
	private String status;
	@OneToOne
	private  Carrier carrier;
	
	public int getTruckid() {
		return truckid;
	}
	public void setTruckid(int truckid) {
		this.truckid = truckid;
	}
	public String getTruckname() {
		return truckname;
	}
	public void setTruckname(String truckname) {
		this.truckname = truckname;
	}
	public String getNumber() {
		return number;
	}
	public void setNumber(String number) {
		this.number = number;
	}
	public double getCapacity() {
		return capacity;
	}
	public void setCapacity(double capacity) {
		this.capacity = capacity;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public Carrier getCarrier() {
		return carrier;
	}
	public void setCarrier(Carrier carrier) {
		this.carrier = carrier;
	}
	public Truck(int truckid, String truckname, String number, double capacity, String status, Carrier carrier) {
		super();
		this.truckid = truckid;
		this.truckname = truckname;
		this.number = number;
		this.capacity = capacity;
		this.status = status;
		this.carrier = carrier;
	}
	public Truck() {
		super();
	}
	@Override
	public String toString() {
		return "Truck [truckid=" + truckid + ", truckname=" + truckname + ", number=" + number + ", capacity="
				+ capacity + ", status=" + status + ", carrier=" + carrier + "]";
	}

}
