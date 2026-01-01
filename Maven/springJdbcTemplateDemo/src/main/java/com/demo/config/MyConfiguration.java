package com.demo.config;

import javax.sql.DataSource;

import org.springframework.context.support.PropertySourcesPlaceholderConfigurer;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.datasource.DriverManagerDataSource;

public class MyConfiguration {
	
	public static PropertySourcesPlaceholderConfigurer getPlaceHolder() {
		System.out.println("In get placeholdder");
		PropertySourcesPlaceholderConfigurer placeholder = new PropertySourcesPlaceholderConfigurer();
		return placeholder;
		
	}
	
	
	public static DataSource getDataSource() {
		DriverManagerDataSource ds=new DriverManagerDataSource();
		ds.setDriverClassName(null);
		ds.setUrl(null);
		ds.setUsername(null);
		ds.setPassword(null);
		return ds;
	}
	
	public static JdbcTemplate getJdbcTemplate() {
		JdbcTemplate jdbcTemplate = new JdbcTemplate();
		jdbcTemplate.setDataSource(getDataSource());
		return jdbcTemplate;
	}
	
	
	
	
}
