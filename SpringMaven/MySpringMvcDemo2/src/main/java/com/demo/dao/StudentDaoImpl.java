package com.demo.dao;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.stereotype.Repository;

import com.demo.beans.Student;
@Repository
public class StudentDaoImpl implements StudentDao{
	
	@Autowired
	JdbcTemplate jdbcTemplate;

	public List<Student> findAllStudents() {
		List<Student> slist=jdbcTemplate.query("select * from student", new RowMapper<Student>() {
			public Student mapRow(ResultSet rs, int numrows) throws SQLException {
			
			Student s= new Student();
			s.setId(rs.getInt(1));
			s.setName(rs.getString(2));
			s.setRank(rs.getInt(3));
			s.setEmail(rs.getString(4));
			
			return s;
			
}
		});
		return slist;
	}

	public boolean save(Student s) {
		int n=jdbcTemplate.update("insert into student values(?,?,?,?)",new Object[] {
				s.getId(),s.getName(),s.getRank(),s.getEmail()
		});
		return n>0;
	}

	public Student findById(int id) {
		try {
			Student s=jdbcTemplate.queryForObject("select * from student where pid=?",
					new Object[] {id},BeanPropertyRowMapper.newInstance(Student.class));
			return s;
		}catch(EmptyResultDataAccessException e){
			System.out.println(e.getMessage());
			
			return null;
		}
		
	}

	public boolean modifyProduct(Student s) {
		int n=jdbcTemplate.update("update Student set id=?,name=?,rank=?,email=? where id=?",
				new Object[] {
						s.getId(),s.getName(),s.getRank(),s.getEmail()
				});
		return n>0;
	}

}
