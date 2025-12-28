package com.tcs.LMS.bean;

import com.fasterxml.jackson.annotation.JsonIdentityInfo;
import com.fasterxml.jackson.annotation.ObjectIdGenerators;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.validation.constraints.Size;

@JsonIdentityInfo(generator = ObjectIdGenerators.PropertyGenerator.class,property = "bookId")
@Entity
public class Book {
	@Id
	@GeneratedValue(strategy = GenerationType.UUID)
	private String bookId;
	
	@Size(min=4, max=10, message="Book name should be min 4 and max 10 letters")
	private String bookName;

	@Column(insertable=false, updatable=false)
	private String stdno;
	
	@ManyToOne(fetch = FetchType.EAGER)
	@JoinColumn(
	        name = "stdno",           // FK column in book table
	        referencedColumnName = "stdno", // PK column in student table
	        nullable = false          // optional: FK cannot be null
	)
	private Student student;
	
	public Book() {
		
	}
	
	public Book(String bookId,
			@Size(min = 4, max = 10, message = "Book name should be min 4 and max 10 letters") String bookName,
			@Size(min = 4, max = 10, message = "Stdno ") String stdno, Student student) {
		this.bookId = bookId;
		this.bookName = bookName;
		this.stdno = stdno;
		this.student = student;
	}


	

	public String getBookId() {
		return bookId;
	}

	public void setBookId(String bookId) {
		this.bookId = bookId;
	}

	public String getBookName() {
		return bookName;
	}

	public void setBookName(String bookName) {
		this.bookName = bookName;
	}

	public String getStdno() {
		return stdno;
	}

	public void setStdno(String stdno) {
		this.stdno = stdno;
	}

	public Student getStudent() {
		return student;
	}

	public void setStudent(Student student) {
		this.student = student;
	}
	

}
