package com.demo.dao;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.demo.beans.Product;
import com.demo.dto.ProductDto;


@Repository

public class ProductDaoImpl implements ProductDao {
	@Autowired
	JdbcTemplate jdbcTemplate;

	public List<Product> findAllProducts() {
		List<Product> plist=jdbcTemplate.query("select * from Product", (rs,numrows)->{
			Product p=new Product();
			p.setPid(rs.getInt(1));
			p.setPname(rs.getString(2));
			p.setQty(rs.getInt(3));
			p.setPrice(rs.getDouble(4));
			if(rs.getDate(5)==null) {
				p.setMfgdate(null);
				
			}else {
				p.setMfgdate(rs.getDate(5).toLocalDate());
			}
			p.setCid(rs.getInt(6));
			return p;
		});
		return plist;
	}

	public Product findById(int pid) {
		try {
			Product p=jdbcTemplate.queryForObject("select * form Product where pid=?",
					new Object[] {pid},BeanPropertyRowMapper.newInstance(Product.class));
			return p;
		}catch(EmptyResultDataAccessException e) {
			System.out.println(e.getMessage());
			return null;
		}
		
	}


	public boolean save(Product prod) {
		int n=jdbcTemplate.update("insert into Product Values(?,?,?,?,?,?)",new Object[]{
			prod.getPid(),prod.getPname(),prod.getPrice(),prod.getQty(),prod.getMfgdate(),prod.getCid()
		});
		return n>0;
	}

	public boolean removeById(ProductDto pid) {
		int n=jdbcTemplate.update("delete from  product where pid=?",new Object[] {pid});
		return n>0;
		
	}

}
