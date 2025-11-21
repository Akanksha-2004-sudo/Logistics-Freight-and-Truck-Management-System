package com.alpha.Logistics.entity;

import org.hibernate.validator.constraints.Length;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Pattern;

@Entity
public class Carrier {
		
		@Id
		private int carrierid;
		@Length(min=3, max=20)
		private String carriername;
		@Email
		private String carrieremail;
		@Pattern(regexp = "^[0-9]{10}$")
		private String carriercontact;
		
		
		public int getCarrierid() {
			return carrierid;
		}
		public void setCarrierid(int carrierid) {
			this.carrierid = carrierid;
		}
		public String getCarriername() {
			return carriername;
		}
		public void setCarriername(String carriername) {
			this.carriername = carriername;
		}
		public String getCarrieremail() {
			return carrieremail;
		}
		public void setCarrieremail(String carrieremail) {
			this.carrieremail = carrieremail;
		}
		public String getCarriercontact() {
			return carriercontact;
		}
		public void setCarriercontact(String carriercontact) {
			this.carriercontact = carriercontact;
		}
		public Carrier(int carrierid, String carriername, String carrieremail, String carriercontact) {
			super();
			this.carrierid = carrierid;
			this.carriername = carriername;
			this.carrieremail = carrieremail;
			this.carriercontact = carriercontact;
		}
		public Carrier() {
			super();
		}
		@Override
		public String toString() {
			return "Carrier [carrierid=" + carrierid + ", carriername=" + carriername + ", carrieremail=" + carrieremail
					+ ", carriercontact=" + carriercontact + "]";
		}
		
		
		
		
		

	}
