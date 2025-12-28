package com.tcs.LMS.controller;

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

import com.tcs.LMS.bean.Marks;
import com.tcs.LMS.service.MarksService;

@RestController
@RequestMapping("/students/{stdno}/marks")
public class MarksController {
		
	private MarksService service;
	
	
	public MarksController(MarksService service) {
		this.service = service;
	}
	
	@GetMapping
	public ResponseEntity<Marks> getMarksById(@PathVariable String stdno){
		return new ResponseEntity<>(service.findMarksById(stdno), HttpStatus.OK);
	}
	
	@PostMapping
	public ResponseEntity<Marks> createMarks(@PathVariable String stdno, @RequestBody Marks marks){
		return new ResponseEntity<>(service.createMarks(stdno, marks), HttpStatus.CREATED);
	}
	
	@PutMapping
	public ResponseEntity<Marks> updateMarks(@PathVariable String stdno, @RequestBody Marks marks){
		return new ResponseEntity<>(service.updateMarks(stdno, marks), HttpStatus.OK);
	}
	
	@DeleteMapping
	public ResponseEntity<String> deleteMarks(@PathVariable String stdno){
		service.deleteMarks(stdno);
		return new ResponseEntity<>("Marks Record has been deleted", HttpStatus.OK);
	}
	
}
