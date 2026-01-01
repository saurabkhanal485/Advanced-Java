package com.demo.service;

import java.util.List;

import com.demo.beans.Employee;

public interface EmployeeService {

	boolean addNewEmployee();

	List<Employee> getAllEmployee();

	boolean deleteById(int eid);

	boolean updateSalById(int eid, double sal);

	void closeMySessionFactory();

	


}
