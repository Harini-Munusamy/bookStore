package com.internship.internship.book.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.internship.internship.book.dto.BooksDto;
import com.internship.internship.book.service.BooksService;

@RestController
@RequestMapping(value = "/api/book")
public class BooksController {
	
	@Autowired
	private BooksService booksService;
	
	@GetMapping("/getBooks")
    public List<BooksDto> getAllBooks() {
        return booksService.getAllBooks();
    }
	
	@PostMapping("/saveBooks")
	public String saveBookData(@RequestBody BooksDto booksDto) {
		return booksService.saveBookData(booksDto);
	}
	
	@GetMapping("/getBookById/{id}")
    public BooksDto getBookById(@PathVariable Integer id) {
        return booksService.getBookById(id);
    }
	
	//assignment //write a api to delet the record by id
//	@GetMapping("/deleteBookById/{id}")
//    public BooksDto deleteBookById(@PathVariable Integer id) {
//        return booksService.deleteBookById(id);
//    }
	
	@GetMapping("/updateBookById/{id}")
    public String updateBookById(@PathVariable Integer id, @RequestParam String bookName) {
        return booksService.updateBookById(id,bookName);
    }
	
	@GetMapping("/getBookByAuthor")
    public BooksDto getBookByAuthor(@RequestParam String authorName) {
        return booksService.getBookByAuthor(authorName);
    }

	//assignment //find record by bookname
//	@GetMapping("/getBookByAuthor")
//    public BooksDto getBookByAuthor(@RequestParam String authorName) {
//        return booksService.getBookByAuthor(authorName);
//    }
}
