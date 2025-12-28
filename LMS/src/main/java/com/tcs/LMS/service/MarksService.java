package com.tcs.LMS.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.tcs.LMS.bean.Marks;
import com.tcs.LMS.bean.Student;
import com.tcs.LMS.exception.MarksNotFoundException;
import com.tcs.LMS.repository.MarksRepository;
import com.tcs.LMS.repository.StudentRepository;

@Service
public class MarksService {
	
	private MarksRepository repo;
	
	private StudentRepository studentRepo;
	
	public MarksService(MarksRepository repo, StudentRepository studentRepo) {
		this.repo = repo;
		this.studentRepo = studentRepo;
	}

	public List<Marks> findAllMarks() {
		return repo.findAll();
	}

	public Marks findMarksById(String stdno) {
		return repo.findById(stdno).orElseThrow(() -> new MarksNotFoundException("Marks doesn't exist"));
	}

	public Marks createMarks(String stdno, Marks marks) {
		Student existing = studentRepo.findById(stdno).orElseThrow(() -> new MarksNotFoundException("Marks doesn't exist"));
		
		marks.setStudent(existing);
		marks.setStdno(stdno);
		
		return repo.save(marks);
	}

	public Marks updateMarks(String stdno, Marks marks) {
		Marks existing = repo.findById(stdno)
		        .orElseThrow(() -> new MarksNotFoundException("Marks doesn't exist"));

		existing.setExamTitle(marks.getExamTitle());
		existing.setMathMarks(marks.getMathMarks());
		existing.setScienceMarks(marks.getScienceMarks());
		existing.setSocialMarks(marks.getSocialMarks());

		return repo.save(existing);
		
	}

	public String deleteMarks(String stdno) {
		Marks Marks = repo.findById(stdno).orElseThrow(() -> new MarksNotFoundException("Marks doesn't exists"));
		repo.delete(Marks);
		
		return "Marks record has been deleted successfully.";
	}


}
