package com.demo.beans;

import java.time.LocalDate;

import javax.persistence.DiscriminatorValue;
import javax.persistence.Entity;

@Entity
@DiscriminatorValue("pershiable")

public class PershiableProduct extends Product{
	private LocalDate expdate;
	
	
	public PershiableProduct() {
		super();
	}

	public PershiableProduct(int pid, String pname, int qty, double price, LocalDate mfgdate,LocalDate expdate) {
	super(pid,pname,qty,price,mfgdate);
	this.expdate = expdate;
}

	public PershiableProduct(LocalDate expdate) {
		super();
		this.expdate = expdate;
	}


	public LocalDate getExpdate() {
		return expdate;
	}


	public void setExpdate(LocalDate expdate) {
		this.expdate = expdate;
	}


	@Override
	public String toString() {
		return "PershiableProduct [expdate=" + expdate + "]";
	}
	
	
	

}
