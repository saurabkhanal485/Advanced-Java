package com.demo.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.demo.beans.Student;
import com.demo.dao.StudentDao;

@Service

public class StudentServiceImpl implements StudentService{
	
	@Autowired
	
	StudentDao sdao;
	
	
	

	public List<Student> getAllStudents() {
		// TODO Auto-generated method stub
		return sdao.findAllStudents();
	}




	public boolean addStudent(Student s) {
		// TODO Auto-generated method stub
		return sdao.save(s);
	}




	public Student getById(int id) {
		// TODO Auto-generated method stub
		return sdao.findById(id);
	}




	public boolean updateStudent(Student s) {
		// TODO Auto-generated method stub
		return sdao.modifyProduct(s);
	}

}
