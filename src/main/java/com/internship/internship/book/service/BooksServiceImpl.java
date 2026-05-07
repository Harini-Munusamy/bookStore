package com.internship.internship.book.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.internship.internship.book.dto.BooksDto;
import com.internship.internship.book.model.Books;
import com.internship.internship.book.repository.BookRepository;

@Service
public class BooksServiceImpl implements BooksService{
	
	@Autowired
	private BookRepository bookRepository;

	@Override
	public List<BooksDto> getAllBooks() {
		System.out.println("Inside getAllBooks");
		List<BooksDto> dtoList = new ArrayList<>();
		List<Books> bookList = bookRepository.findAll();
		
		for (Books book : bookList) {
			BooksDto dto = new BooksDto();
			dto.setId(book.getId()  );
			dto.setAuthor(book.getAuthor()  );
			dto.setBookName(book.getBookName() );
			
			dtoList.add(dto);
			
		}
		
		return dtoList;
	}

	@Override
	public String saveBookData(BooksDto booksDto) {
		if(booksDto.getAuthor()==null ||  booksDto.getAuthor().equals("")) {
			return "author is required field..!";
		}
		
		if(booksDto.getBookName()==null ||  booksDto.getBookName().equals("")) {
			return "bookName is required field..!";
		}
		
		String author= booksDto.getAuthor();
		String bookName= booksDto.getBookName();
		//create entity object
		Books book= new Books();
		book.setAuthor(author);
		book.setBookName(bookName);
		
		bookRepository.save(book);
		
		
		return "Data Store Successfully.";
	}

	@Override
	public BooksDto getBookById(Integer id) {
		BooksDto booksDto=new BooksDto();
		try {
			Optional<Books> book = bookRepository.findById(id);
			
			if(book.isPresent()) {
				booksDto.setAuthor(book.get().getAuthor());
				booksDto.setBookName(book.get().getBookName());
				booksDto.setId(id);
			}else {
				booksDto.setBookName("No Record Found for provided Id");
			}
		}catch (Exception e) {
			System.out.println("Exception in getById method:"+ e);
			
		}
		return booksDto;
	}

	@Override
	public String updateBookById(Integer id, String bookName) {
		String response="";
		try {
			Optional<Books> book = bookRepository.findById(id);
			
			if(book.isPresent()) {
				Books b = book.get();
				b.setBookName(bookName);
				
				bookRepository.save(b);
				response= "Record updated successfully.";
			}else {
				return "No Record Found for provided Id";
			}
		}catch (Exception e) {
			System.out.println("Exception in getById method:"+ e);
			response= "Something went wrong.!";
			
		}
		return response;
	}

	@Override
	public BooksDto getBookByAuthor(String authorName) {
		BooksDto booksDto=new BooksDto();
		try {
			Books book = bookRepository.getBookByAuthor(authorName);
			
			if(book!=null) {
				booksDto.setAuthor(book.getAuthor());
				booksDto.setBookName(book.getBookName());
				booksDto.setId(book.getId());
			}else {
				booksDto.setBookName("No Record Found for provided Id");
			}
		}catch (Exception e) {
			System.out.println("Exception in getById method:"+ e);
			
		}
		return booksDto;
	}

}
