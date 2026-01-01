package com.demo.beans;

public class Address {
	private String street;
	private String city;
	private String pincode;
	
	
	public Address() {
		super();
		System.out.println("In default Comstructor");
	}


	public Address(String street, String city, String pincode) {
		super();
		this.street = street;
		this.city = city;
		this.pincode = pincode;
		System.out.println("In Address parameterized Constructor");
	}


	public String getStreet() {
		return street;
	}


	public void setStreet(String street) {
		this.street = street;
		System.out.println("In Address set street");
	}


	public String getCity() {
		return city;
	}


	public void setCity(String city) {
		this.city = city;
		System.out.println("In Address set city");
	}


	public String getPincode() {
		return pincode;
	}


	public void setPincode(String pincode) {
		this.pincode = pincode;
		
		System.out.println("In Address set Pincode");
	}


	@Override
	public String toString() {
		return "Address [street=" + street + ", city=" + city + ", pincode=" + pincode + "]";
	}
	
	

}
