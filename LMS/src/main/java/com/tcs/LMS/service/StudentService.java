package com.tcs.LMS.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.tcs.LMS.bean.Student;
import com.tcs.LMS.exception.StudentNotFoundException;
import com.tcs.LMS.repository.StudentRepository;

@Service
public class StudentService {
	
	private StudentRepository repo;
	
	public StudentService(StudentRepository repo) {
		this.repo = repo;
	}

	public List<Student> findAllStudents() {
		return repo.findAll();
	}

	public Student findStudentById(String stdno) {
		return repo.findById(stdno).orElseThrow(() -> new StudentNotFoundException("Student doesn't exist"));
	}

	public Student createStudent(Student student) {
		return repo.save(student);
	}

	public Student updateStudent(String stdno, Student student) {
		Student existing = repo.findById(stdno).orElseThrow(() -> new StudentNotFoundException("Student doesn't exist"));
		
		existing.setName(student.getName());
		existing.setPhoneNum(student.getPhoneNum());
		existing.setAddress(student.getAddress());
		
		return repo.save(existing);
		
	}

	public String deleteStudent(String stdno) {
		Student student = repo.findById(stdno).orElseThrow(() -> new StudentNotFoundException("Student doesn't exists"));
		repo.delete(student);
		
		return "Student record has been deleted successfully.";
	}




}
