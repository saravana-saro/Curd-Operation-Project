package com.curd.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.curd.model.Student;
import com.curd.service.StudentServices;

@RestController
public class StudentController {
    
    @Autowired
    private StudentServices studentser;
    
    @GetMapping("/student")
    public List<Student> getAllStudents() {
        return studentser.getAllStudent();
    }
    
    @GetMapping("/student/{rno}")
    public Student  getStudentbyno(@PathVariable("rno" ) int rno){
    	
    	return studentser.getStudentbyno(rno);
    	
    }
    
    
    @PostMapping("/student")
    public String addStudent(@RequestBody Student student) {
    	studentser.addStudent(student);
		return "sucessfull added";
    	
    }
    
    
    @PutMapping("/student")
    public String updateStudent(@RequestBody Student student) {
    	
    	studentser.updateStudent(student);
    	return "Update Sucessfully";
    	
    }
    
    @DeleteMapping("/student/{rno}")
    public String deleteStudent(@PathVariable("rno") Student student) {
    	
    	 studentser.deleteStudent(student);
    	 return "delete sucessfully";
    }
    

}
