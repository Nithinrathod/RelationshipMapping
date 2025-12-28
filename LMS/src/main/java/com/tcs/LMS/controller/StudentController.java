package com.tcs.LMS.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.tcs.LMS.bean.Student;
import com.tcs.LMS.service.StudentService;

@RestController
@RequestMapping("/students")
public class StudentController {
		
	private StudentService service;
	
	
	public StudentController(StudentService service) {
		this.service = service;
	}


	@GetMapping
	public ResponseEntity<List<Student>> getAllStudents(){
		return new ResponseEntity<>(service.findAllStudents(), HttpStatus.OK); 
	}
	
	@GetMapping("/{stdno}")
	public ResponseEntity<Student> getStudentById(@PathVariable String stdno){
		return new ResponseEntity<>(service.findStudentById(stdno), HttpStatus.OK);
	}
	
	@PostMapping
	public ResponseEntity<Student> createStudent(@RequestBody Student student){
		return new ResponseEntity<>(service.createStudent(student), HttpStatus.CREATED);
	}
	
	@PutMapping("/{stdno}")
	public ResponseEntity<Student> updateStudent(@PathVariable String stdno, @RequestBody Student student){
		return new ResponseEntity<>(service.updateStudent(stdno, student), HttpStatus.OK);
	}
	
	@DeleteMapping("/{stdno}")
	public ResponseEntity<String> deleteStudent(@PathVariable String stdno){
		service.deleteStudent(stdno);
		return new ResponseEntity<>("Student Record has been deleted", HttpStatus.OK);
	}
	
}
