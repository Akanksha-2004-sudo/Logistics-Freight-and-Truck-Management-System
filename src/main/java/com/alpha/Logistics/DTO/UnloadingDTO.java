package com.alpha.Logistics.DTO;

import java.sql.Date;
import java.sql.Time;

import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotNull;

public class UnloadingDTO {
	
	@FutureOrPresent
	private Date unloadDate;
	@NotNull
	private Time unloadTime;
	
	
	public Date getUnloadDate() {
		return unloadDate;
	}
	public void setUnloadDate(Date unloadDate) {
		this.unloadDate = unloadDate;
	}
	public Time getUnloadTime() {
		return unloadTime;
	}
	public void setUnloadTime(Time unloadTime) {
		this.unloadTime = unloadTime;
	}
	
	

}
