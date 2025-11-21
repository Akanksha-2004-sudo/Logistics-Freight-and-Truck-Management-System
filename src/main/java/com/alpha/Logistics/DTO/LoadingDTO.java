package com.alpha.Logistics.DTO;

import java.sql.Date;
import java.sql.Time;

import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotNull;

public class LoadingDTO {
	
	@FutureOrPresent
	private Date loaddate;
	@NotNull
	private Time loadtime;
	
	public Date getLoaddate() {
		return loaddate;
	}
	public void setLoaddate(Date loaddate) {
		this.loaddate = loaddate;
	}
	public Time getLoadtime() {
		return loadtime;
	}
	public void setLoadtime(Time loadtime) {
		this.loadtime = loadtime;
	}
	
	
	

}
