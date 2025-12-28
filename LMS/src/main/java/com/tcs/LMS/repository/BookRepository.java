package com.tcs.LMS.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.tcs.LMS.bean.Book;

@Repository
public interface BookRepository extends JpaRepository<Book, String>{

}
