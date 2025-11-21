package com.alpha.Logistics.entity;

import java.sql.Date;
import java.sql.Time;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

@Entity
public class Unloading {
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private int unloadid;
	private Date unloadDate;
	private Time unloadTime;
	@ManyToOne
	private Address address;
	
	public Unloading(int unloadid, Date unloadDate, Time unloadTime, Address address) {
		super();
		this.unloadid = unloadid;
		this.unloadDate = unloadDate;
		this.unloadTime = unloadTime;
		this.address = address;
	}
	public int getUnloadid() {
		return unloadid;
	}
	public void setUnloadid(int unloadid) {
		this.unloadid = unloadid;
	}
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
	public Address getAddress() {
		return address;
	}
	public void setAddress(Address address) {
		this.address = address;
	}
	public Unloading() {
		super();
	}
	
	

}
