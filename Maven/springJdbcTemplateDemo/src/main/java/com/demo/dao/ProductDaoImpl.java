package com.demo.dao;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.demo.beans.Product;


@Repository
public class ProductDaoImpl implements ProductDao {

	@Autowired
	private JdbcTemplate jdbcTemplate;
	public boolean save(Product p) {
		int n = jdbcTemplate.update("insert into products123 values (?,?,?,?,?,?)",
				new Object[] {p.getPid(), p.getPname(), p.getQty(), p.getPrice(), p.getMfgdate(), p.getCid()});
		return n>0;
	}
	
	@Override
	
	public List<Product> findAllProduct() {
		List<Product> plist=jdbcTemplate.query("select * from products123",(rs,n)->{
			Product p=new Product();
			p.setPid(rs.getInt(1));
			p.setPname(rs.getString(2));
			p.setPrice(rs.getDouble(3));
			p.setQty(rs.getInt(4));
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
	
	public List<Product> findByCatId(int cid) {
		List<Product> plist = jdbcTemplate.query("Select * from products123 where cid=?", 
				new Object[] {cid}, (rs, numrows) -> {
					Product p =new Product();
					p.setPid(rs.getInt(1));
					p.setPname(rs.getString(2));
					p.setPrice(rs.getDouble(3));
					p.setQty(rs.getInt(4));
					if (rs.getDate(5)== null) {
						p.setMfgdate(null);
					}
					else {
						p.setMfgdate(rs.getDate(5).toLocalDate());
					}
					p.setCid(rs.getInt(6));
					return p;
				});
			return plist;
	}
	
	@Override

	public Product findByPid(int pid) {
		try {
			Product p=jdbcTemplate.queryForObject("select * from Products123 where pid=?",
					new Object[] {pid},BeanPropertyRowMapper.newInstance(Product.class));
			return p;
		}catch(EmptyResultDataAccessException e){
			System.out.println(e.getMessage());
			return null;
		}
		
	}

	@Override
	public boolean removeById(int pid) {
		int n=jdbcTemplate.update("delete from Products123 where pid=?",new Object[]{
			
		pid});
		return n>0;
	}

	@Override
	public boolean updateById(int pid, int qty, double price) {
		int n=jdbcTemplate.update("update Products123 set qty=?, price=? where pid=?",
				new Object[] {	
		qty,price,pid});
		
		return n>0;
	}

	@Override
	public List<Product> SortByPrice() {
		List<Product> plist=jdbcTemplate.query("select * from products123 order by price", (rs,numrows)->{
			  Product p=new Product();
			  p.setPid(rs.getInt(1));
			  p.setPname(rs.getString(2));
			  p.setPrice(rs.getDouble(3));
			  p.setQty(rs.getInt(4));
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

}
