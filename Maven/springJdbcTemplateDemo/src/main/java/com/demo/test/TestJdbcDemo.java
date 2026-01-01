package com.demo.test;

import java.util.List;
import java.util.Scanner;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.demo.beans.Product;
import com.demo.service.ProductService;

public class TestJdbcDemo {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		ApplicationContext ctx = new ClassPathXmlApplicationContext("springconfig.xml");
		ProductService pService = (ProductService) ctx.getBean("productServiceImpl");
		
		int choice = 0;
		
		do {
			System.out.println("1. Add new product\n2. display all\n 3. display by category");
			System.out.println("4. display by pid\n");
			System.out.println("5. delete by id\n 6. modify by id\n 7. arrange in sorted order");
			System.out.println("8. exit\n choice :");
			choice = sc.nextInt();
			
			switch(choice) {
			case 1 : {
				boolean status = pService.addNewProduct();
				if(status) {
					System.out.println("SuccessFully Added!");
				}
				else { 
					System.out.println("Error while Adding");
				}
				break;
			}
			
			case 2 : {
				List<Product> plist=pService.getAllProduct();
				plist.forEach(System.out::println);
				break;
			}
			
			case 3: {
				System.out.println("Enter Category Id:");
				int cid=sc.nextInt();
				
				List<Product> plist = pService.getByCatId(cid);
				
				plist.forEach(System.out::println);
				break;
			}
			
			case 4:{
				System.out.println("Enter pid");
				int pid=sc.nextInt();
				Product p=pService.getBypid(pid);
				if(p!=null) {
					System.out.println(p);
					
				}else {
					System.out.println("not found");
				}
				break;
			}
			
			case 5:{
				System.out.println("Enter Product id");
				int pid=sc.nextInt();
				boolean status=pService.getDeleteById(pid);
				if(status) {
					System.out.println("deleted SuccessFully");
				}else {
					System.out.println("Not found");
				}
				break;
			}
			
			case 6:{
				System.out.println("enter product id");
				int pid=sc.nextInt();
				System.out.println("enter new qty");
				int qty=sc.nextInt();
				System.out.println("Enter new price");
				double price=sc.nextDouble();
				
				boolean status=pService.modifyId(pid,qty,price);
				if(status) {
					System.out.println("updated Successfully");
				}else {
					System.out.println("Not Updated");
				}
				break;
			}
			
			case 7:{
				List<Product> plist=pService.SortByPrice();
				plist.forEach(System.out::println);
			}
			break;
			}
			
		}while(choice !=8);
	}
}
