package com.demo.Service;

import java.util.List;

import com.demo.beans.Student;

public interface StudentService {

	List<Student> getAllStudents();

	boolean addStudent(Student s);

	Student getById(int id);

	boolean updateStudent(Student s);

}
