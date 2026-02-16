package com.prac.service;

import java.util.List;

import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;

import com.prac.entity.Student;
import com.prac.repository.StudentRepository;

@Service
public class StudentService {
	
   private final StudentRepository repository;
   
   public StudentService(StudentRepository repository) {
	   this.repository=repository;
   }
   
   public Student saveStudent(Student student) {
	  return repository.save(student);

   }
   
   public List<Student> getAllStudents(){
	   return repository.findAll();
	 
   }
   
  public void deleteStudent(Long id) {
	  repository.deleteById(id);
  }
  
 
public Student getStudentByID(Long id) {
	  return repository.findById(id).orElseThrow(()->new RuntimeException("Student not found"));
  }

public Student updateStudent(Long id,Student student) {
	  Student existingStudent = repository.findById(id).orElseThrow(()->new RuntimeException("Student not found"));
        existingStudent.setName(student.getName());
        existingStudent.setEmail(student.getEmail());
        
        return repository.save(existingStudent);
}
   
}
