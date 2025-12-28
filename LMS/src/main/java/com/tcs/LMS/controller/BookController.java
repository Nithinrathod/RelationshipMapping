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

import com.tcs.LMS.bean.Book;
import com.tcs.LMS.service.BookService;



@RestController
@RequestMapping("/students/{stdno}/books")
public class BookController {
		
	private BookService service;
	
	
	public BookController(BookService service) {
		this.service = service;
	}


	@GetMapping
	public ResponseEntity<List<Book>> getAllBooks(){
		return new ResponseEntity<>(service.findAllBooks(), HttpStatus.OK); 
	}
	
	@GetMapping("/{bookId}")
	public ResponseEntity<Book> getBookById(@PathVariable String bookId){
		return new ResponseEntity<>(service.findBookById(bookId), HttpStatus.OK);
	}
	
	@PostMapping
	public ResponseEntity<Book> createBook(@PathVariable String stdno, @RequestBody Book book){
		return new ResponseEntity<>(service.createBook(stdno, book), HttpStatus.CREATED);
	}
	
	@PutMapping("/{bookId}")
	public ResponseEntity<Book> updateBook(@PathVariable String bookId, @RequestBody Book book){
		return new ResponseEntity<>(service.updateBook(bookId, book), HttpStatus.OK);
	}
	
	@DeleteMapping("/{bookId}")
	public ResponseEntity<String> deleteBook(@PathVariable String bookId){
		service.deleteBook(bookId);
		return new ResponseEntity<>("Book Record has been deleted", HttpStatus.OK);
	}
	
}