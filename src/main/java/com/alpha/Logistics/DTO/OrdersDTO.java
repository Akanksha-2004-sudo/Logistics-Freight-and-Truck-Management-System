package com.alpha.Logistics.DTO;

import java.time.LocalDate;

import org.hibernate.validator.constraints.Length;

import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public class OrdersDTO {
	    
	    @FutureOrPresent
	    private LocalDate orderdate;
	    @NotEmpty
		private String orderstatus;
	    @NotEmpty
	    @Length(min = 5, max = 20)
		private String cargoname;
	    @NotEmpty
	    @NotBlank
		private String cargodescrption;
		@Positive
		@NotNull
		private double weight;
		@Positive
		@NotNull
		private int cargococunt;
		@NotNull
		private int loadingaddressid;
		@NotNull
		private int unloadingaddressid;
		
		public LocalDate getOrderdate() {
			return orderdate;
		}
		public void setOrderdate(LocalDate orderdate) {
			this.orderdate = orderdate;
		}
		public String getOrderstatus() {
			return orderstatus;
		}
		public void setOrderstatus(String orderstatus) {    
			this.orderstatus = orderstatus;
		}
		public String getCargoname() {
			return cargoname;
		}
		public void setCargoname(String cargoname) {
			this.cargoname = cargoname;
		}
		public String getCargodescrption() {
			return cargodescrption;
		}
		public void setCargodescrption(String cargodescrption) {
			this.cargodescrption = cargodescrption;
		}
		public double getWeight() {
			return weight;
		}
		public void setWeight(double weight) {
			this.weight = weight;
		}
		public int getCargococunt() {
			return cargococunt;
		}
		public void setCargococunt(int cargococunt) {
			this.cargococunt = cargococunt;
		}
		public int getLoadingaddressid() {
			return loadingaddressid;
		}
		public void setLoadingaddressid(int loadingaddressid) {
			this.loadingaddressid = loadingaddressid;
		}
		public int getUnloadingaddressid() {
			return unloadingaddressid;
		}
		public void setUnloadingaddressid(int unloadingaddressid) {
			this.unloadingaddressid = unloadingaddressid;
		}
	
	
	

}
