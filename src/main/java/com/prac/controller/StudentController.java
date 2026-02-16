package com.prac.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.prac.entity.Student;
import com.prac.service.StudentService;

@RestController
@RequestMapping("/students")
public class StudentController {
  private final StudentService service;
  
  public StudentController(StudentService service) {
	  this.service=service;
  }
  
  @PostMapping
  public Student creatStudent(@RequestBody Student student) {
	  return service.saveStudent(student);
  }
  @GetMapping
  public List<Student> getStudents(){
	  return service.getAllStudents();
  }
  @GetMapping("/{id}")
  public Student getStudentById(@PathVariable Long id) {
	  return service.getStudentByID(id);
  }
  
  @DeleteMapping("/{id}")
  public String deleteStudent(@PathVariable Long id) {
	     service.deleteStudent(id);
	     return "Deleted sucessfully";
  }
  
  @PutMapping("/{id}")
  public Student updateStudent(@PathVariable Long id, @RequestBody Student student) {
	    return service.updateStudent(id, student);
  }
  
  
}
