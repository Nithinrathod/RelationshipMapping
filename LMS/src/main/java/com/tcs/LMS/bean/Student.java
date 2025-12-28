package com.tcs.LMS.bean;

import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIdentityInfo;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.ObjectIdGenerators;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

@JsonIdentityInfo(generator = ObjectIdGenerators.PropertyGenerator.class,property = "stdno")
@Entity
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String stdno;

    @Size(min = 4, max = 10, message = "student name should have min 4 and max 10 letters")
    private String name;

    @Size(min = 4, max = 10, message = "student address should have min 4 and max 10 letters")
    private String address;

    @Pattern(regexp = "^[0-9]{10}$", message = "phone number should have 10 numbers")
    private String phoneNum;

    public Student() {}

    // ---------- One To Many with Books ----------
    @OneToMany(
            mappedBy = "student",
            cascade = CascadeType.ALL,
            orphanRemoval = true,
            fetch = FetchType.LAZY
    )
    private List<Book> books = new ArrayList<>();


    // ---------- One To One with Marks ----------
    @OneToOne(
            mappedBy = "student",
            cascade = CascadeType.ALL,
            fetch = FetchType.LAZY
    )
    private Marks marks;

    public Student(String stdno, String name, String address, String phoneNum,
                   List<Book> books, Marks marks) {
        this.stdno = stdno;
        this.name = name;
        this.address = address;
        this.phoneNum = phoneNum;
        this.books = books;
        this.marks = marks;
    }


    // ----------- Getters & Setters -----------
    public String getStdno() {
        return stdno;
    }

    public void setStdno(String stdno) {
        this.stdno = stdno;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getPhoneNum() {
        return phoneNum;
    }

    public void setPhoneNum(String phoneNum) {
        this.phoneNum = phoneNum;
    }

    public List<Book> getBooks() {
        return books;
    }

    public void setBooks(List<Book> books) {
        this.books = books;
    }

    public Marks getMarks() {
        return marks;
    }

    public void setMarks(Marks marks) {
        this.marks = marks;
    }


    // ---------- Helper Methods ----------
    public void addBook(Book book) {
        books.add(book);
        book.setStudent(this);
    }

    public void removeBook(Book book) {
        books.remove(book);
        book.setStudent(null);
    }
}
