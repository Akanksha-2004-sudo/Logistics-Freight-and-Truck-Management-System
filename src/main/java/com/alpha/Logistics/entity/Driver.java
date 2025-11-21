package com.alpha.Logistics.entity;

import org.hibernate.validator.constraints.Length;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Pattern;


	@Entity
	public class Driver {
		
		@Id
		private int driverid;
		@Length(min=3, max= 20)
		private String drivername;
		@Pattern(regexp = "^[0-9]{10}$", message = "Contact number must be 10 digits")
		private String drivercontact;
		@OneToOne
		private Truck truck;
		@OneToOne
		private Carrier carrier;
		public int getDriverid() {
			return driverid;
		}
		public void setDriverid(int driverid) {
			this.driverid = driverid;
		}
		public String getDrivername() {
			return drivername;
		}
		public void setDrivername(String drivername) {
			this.drivername = drivername;
		}
		public String getDrivercontact() {
			return drivercontact;
		}
		public void setDrivercontact(String drivercontact) {
			this.drivercontact = drivercontact;
		}
		public Truck getTruck() {
			return truck;
		}
		public void setTruck(Truck truck) {
			this.truck = truck;
		}
		public Carrier getCarrier() {
			return carrier;
		}
		public void setCarrier(Carrier carrier) {
			this.carrier = carrier;
		}
		public Driver(int driverid, String drivername, String drivercontact, Truck truck, Carrier carrier) {
			super();
			this.driverid = driverid;
			this.drivername = drivername;
			this.drivercontact = drivercontact;
			this.truck = truck;
			this.carrier = carrier;
		}
		public Driver() {
			super();
		}
		@Override
		public String toString() {
			return "Driver [driverid=" + driverid + ", drivername=" + drivername + ", drivercontact=" + drivercontact
					+ ", truck=" + truck + ", carrier=" + carrier + "]";
		}
		
		

	}
