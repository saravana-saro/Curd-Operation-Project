package com.curd.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.curd.model.Student;

@Repository
public interface StudentRepository extends JpaRepository<Student, Integer>{
         
	
	
}
