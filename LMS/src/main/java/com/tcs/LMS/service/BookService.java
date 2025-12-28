package com.tcs.LMS.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.tcs.LMS.bean.Book;
import com.tcs.LMS.bean.Student;
import com.tcs.LMS.exception.BookNotFoundException;
import com.tcs.LMS.exception.StudentNotFoundException;
import com.tcs.LMS.repository.BookRepository;
import com.tcs.LMS.repository.StudentRepository;

@Service
public class BookService {
	
	private StudentRepository StudentRepo;
	private BookRepository repo;

	public BookService(StudentRepository studentRepo, BookRepository repo) {
		super();
		StudentRepo = studentRepo;
		this.repo = repo;
	}

	public List<Book> findAllBooks() {
		return repo.findAll();
	}

	public Book findBookById(String bookId) {
		return repo.findById(bookId).orElseThrow(() -> new BookNotFoundException("Book doesn't exist"));
	}

	public Book createBook(String stdno, Book book) {
		Student existing = StudentRepo.findById(stdno).orElseThrow(() -> new StudentNotFoundException("Student doesn't exist"));
		
		book.setStdno(stdno);
		book.setStudent(existing);
		return repo.save(book);
	}

	public Book updateBook(String bookId, Book book) {
		Book existing = repo.findById(bookId).orElseThrow(() -> new BookNotFoundException("Book doesn't exist"));
		
		existing.setBookName(book.getBookName());
		existing.setStdno(book.getStdno());
		
		return repo.save(existing);
		
	}

	public String deleteBook(String bookId) {
		Book Book = repo.findById(bookId).orElseThrow(() -> new BookNotFoundException("Book doesn't exists"));
		repo.delete(Book);
		
		return "Book record has been deleted successfully.";
	}




}
