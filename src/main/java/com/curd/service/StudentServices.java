package com.curd.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.curd.model.Student;
import com.curd.repository.StudentRepository;

@Service
public class StudentServices {

	@Autowired
	StudentRepository  studentrepo;
	
	public Student getStudentbyno(int rno){
		return studentrepo.findById(rno).orElse(new Student());

	}
	
	public List<Student> getAllStudent(){
		
		return studentrepo.findAll();
		
	}
	


	public void addStudent(Student student) {
		studentrepo.save(student);
		
	}

	public void updateStudent(Student student) {
		studentrepo.save(student);
		
	}

	public void  deleteStudent(Student student) {
		studentrepo.delete(student);
		
	}

}
