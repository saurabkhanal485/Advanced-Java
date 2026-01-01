package com.demo.beans;

import java.util.Set;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.OneToMany;
import javax.persistence.Table;

@Entity
@Table(name="Dept1223")
public class Department {
	@Id
	private int deptid;
	private String dname;
	private String loc;
	
	@OneToMany(mappedBy = "dept")
	Set<Employee> eset;
	
	public Department() {
		super();
	}

	public Department(int deptid, String dname, String loc, Set<Employee> eset) {
		super();
		this.deptid = deptid;
		this.dname = dname;
		this.loc = loc;
		this.eset = eset;
	}

	public Department(int deptid, String dname, String loc) {
		super();
		this.deptid = deptid;
		this.dname = dname;
		this.loc = loc;
	}

	public int getDeptid() {
		return deptid;
	}

	public void setDeptid(int deptid) {
		this.deptid = deptid;
	}

	public String getDname() {
		return dname;
	}

	public void setDname(String dname) {
		this.dname = dname;
	}

	public String getLoc() {
		return loc;
	}

	public void setLoc(String loc) {
		this.loc = loc;
	}

	public Set<Employee> getEset() {
		return eset;
	}

	public void setEset(Set<Employee> eset) {
		this.eset = eset;
	}

	@Override
	public String toString() {
		return "Department [deptid=" + deptid + ", dname=" + dname + ", loc=" + loc + ", eset=" + eset + "]";
	}
	
	
	
	
	
}
