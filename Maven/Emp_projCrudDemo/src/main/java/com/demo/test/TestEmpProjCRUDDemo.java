package com.demo.test;
import java.util.List;

import java.util.Scanner;

import com.demo.beans.Employee;
import com.demo.service.EmployeeService;
import com.demo.service.EmployeeServiceImpl;
import com.demo.service.ProjectService;
import com.demo.service.ProjectServiceImpl;



public class TestEmpProjCRUDDemo {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		ProjectService pService = new ProjectServiceImpl();
		EmployeeService eService = new EmployeeServiceImpl();
		int choice=0;
		
		do {
			System.out.println("1.Add Employee");
			System.out.println("2.Add Project");
			System.out.println("3.Show All Employees");
			System.out.println("4.Delete Employee");
			System.out.println("5.Update Employee Salary");
			System.out.println("6.Exit \n Choice: ");
			choice = sc.nextInt();
			
			switch(choice) {
			case 1 :{
				boolean status = eService.addNewEmployee();
				if(status) {
					System.out.println("Employee Added Successfully");
				}
				else {
					System.out.println("Error While Adding Employee");
				}
				break;
			}
			case 2 : {
				pService.addNewProject();
				break;
				
			}
			case 3: {
				List<Employee> elist= eService.getAllEmployee();
				elist.stream().forEach(System.out::println);
				break;
			}
			
			case 4 : {
				
				System.out.println("Enter emp id to delete : ");
				int eid = sc.nextInt();
				
				boolean status = eService.deleteById(eid);
				if(status) {
					System.out.println("deleted Successfully");
				}
				else {
					System.out.println("Employee not found");
				}
				break;
			}
			
			case 5 : {
				System.out.println("Enter empid :");
				int eid = sc.nextInt();
				System.out.println("Enter the new Salary");
				double sal=sc.nextDouble();
				
				boolean status = eService.updateSalById(eid, sal);
				
				if (status) {
					System.out.println("Updated SuccessFully!");
				}
				else {
					System.out.println("Error While Updating");
				}
				break;
			}
			case 6 : {
				sc.close();
				eService.closeMySessionFactory();
				System.out.println("Thanks for visiting");
			}
			}
			
			
			
		}while(choice!=6);
		
		
		
	}
}
