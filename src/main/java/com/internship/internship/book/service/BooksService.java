package com.internship.internship.book.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.internship.internship.book.dto.BooksDto;

@Service
public interface BooksService {
	List<BooksDto>  getAllBooks();

	String saveBookData(BooksDto booksDto);

	BooksDto getBookById(Integer id);

	String updateBookById(Integer id, String bookName);

	BooksDto getBookByAuthor(String authorName);

}
