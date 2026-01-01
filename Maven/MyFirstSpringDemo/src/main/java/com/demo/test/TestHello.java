package com.demo.test;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.demo.beans.Employee;
import com.demo.beans.HelloWorld;

public class TestHello {

	public static void main(String[] args) {
		ApplicationContext ctx = new ClassPathXmlApplicationContext("springconfig.xml");
		HelloWorld hwbean = (HelloWorld) ctx.getBean("hw");
		
		
		String msg = hwbean.SayHello();
		System.out.println(msg);
		
		
		((ClassPathXmlApplicationContext)ctx).close();
	}

}
