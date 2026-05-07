package com.internship.internship.book.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.internship.internship.book.model.Books;

@Repository
public interface BookRepository extends JpaRepository<Books, Integer> {
	
	Books getBookByAuthor(String authorName);

	
}
