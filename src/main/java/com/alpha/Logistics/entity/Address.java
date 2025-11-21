package com.alpha.Logistics.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

@Entity
public class Address {
	@Id
	private int addid;
	@NotEmpty
	private String street;
	@NotEmpty
	private String city;
	@Positive
	@NotNull
	private int pincode;
	@NotEmpty
	private String state;

	public int getAddid() {
		return addid;
	}

	public void setAddid(int addid) {
		this.addid = addid;
	}

	public String getStreet() {
		return street;
	}

	public void setStreet(String street) {
		this.street = street;
	}

	public String getCity() {
		return city;
	}

	public void setCity(String city) {
		this.city = city;
	}

	public int getPincode() {
		return pincode;
	}

	public void setPincode(int pincode) {
		this.pincode = pincode;
	}

	public String getState() {
		return state;
	}

	public void setState(String state) {
		this.state = state;
	}

	public Address() {
		super();
	}

	public Address(int addid, String street, String city, int pincode, String state) {
		super();
		this.addid = addid;
		this.street = street;
		this.city = city;
		this.pincode = pincode;
		this.state = state;
	}

}
