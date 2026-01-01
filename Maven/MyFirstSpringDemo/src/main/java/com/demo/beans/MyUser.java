package com.demo.beans;

public class MyUser {
	
	private String uname;
	private String email;
	private Address addr;
	
	
	public MyUser() {
		super();
		System.out.println("In default Constructor");
	}


	public MyUser(String uname, String email, Address addr) {
		super();
		this.uname = uname;
		this.email = email;
		this.addr = addr;
		System.out.println("In MyUser Parameterized construcor");
	}


	public String getUname() {
		return uname;
	}


	public void setUname(String uname) {
		this.uname = uname;
		System.out.println("In Myuser setname");
	}


	public String getEmail() {
		return email;
	}


	public void setEmail(String email) {
		this.email = email;
		System.out.println("In MyUser set mail");
	}


	public Address getAddr() {
		return addr;
	}


	public void setAddr(Address addr) {
		this.addr = addr;
		System.out.println("In MyUser set Address");
	}


	@Override
	public String toString() {
		return "MyUser [uname=" + uname + ", email=" + email + ", addr=" + addr + "]";
	}
	
	

}
