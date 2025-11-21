package com.alpha.Logistics.entity;

import java.sql.Date;
import java.sql.Time;

import org.hibernate.annotations.ManyToAny;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

@Entity
public class Loading {
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private int Loadid;
	private Date LoadDate;
	private Time LoadTime;
	@ManyToOne
	private Address address;
	public int getLoadid() {
		return Loadid;
	}
	public void setLoadid(int loadid) {
		this.Loadid = loadid;
	}
	public Date getLoadDate() {
		return LoadDate;
	}
	public void setLoadDate(Date loadDate) {
		this.LoadDate = loadDate;
	}
	public Time getLoadTime() {
		return LoadTime;
	}
	public void setLoadTime(Time loadTime) {
		this.LoadTime = loadTime;
	}
	public Address getAddress() {
		return address;
	}
	public void setAddress(Address address) {
		this.address = address;
	}
	public Loading(int loadid, Date loadDate, Time loadTime, Address address) {
		super();
		this.Loadid = loadid;
		this.LoadDate = loadDate;
		this.LoadTime = loadTime;
		this.address = address;
	}
	public Loading() {
		super();
	}
	
	

}
