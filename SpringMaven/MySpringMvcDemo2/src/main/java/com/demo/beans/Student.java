package com.demo.beans;

public class Student {
	
	private int id;
	private String name;
	private int rank;
	private String email;
	
	public Student() {
		super();
	}

	
	public Student(int id, String name, int rank, String email) {
		super();
		this.id = id;
		this.name = name;
		this.rank = rank;
		this.email = email;
	}
	
	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getRank() {
		return rank;
	}

	public void setRank(int rank) {
		this.rank = rank;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}


	@Override
	public String toString() {
		return "Student [id=" + id + ", name=" + name + ", rank=" + rank + ", email=" + email + "]";
	}


}
