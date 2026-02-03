package com.manish.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import com.manish.entity.BookEntity;
import com.manish.service.BookService;
import com.manish.service.impl.BookServiceImpl;

@Controller
public class BookController {

	private BookService bookService;

	public BookController(BookService bookService, BookServiceImpl bookServiceImpl) {
		this.bookService = bookService;
	}
	
	//Edit 
	@GetMapping("/edit")
	public ModelAndView editBookById(@RequestParam("bookId") Integer bookId) {
		BookEntity bookById = bookService.getBookById(bookId);
		ModelAndView mav =new ModelAndView();
		mav.addObject("book", bookById);
		mav.setViewName("index");
		return mav;
	}
	
	//Soft delete
	@GetMapping("/delete")
	public ModelAndView softDeleteById(@RequestParam("bookId") Integer bookId) {
		bookService.softDeleteBook(bookId);
		ModelAndView mav = new ModelAndView();
		List<BookEntity> allBook = bookService.getAllBook();
		mav.addObject("book", allBook);
		mav.setViewName("Books");
		return mav;
		
	}

	/*
	 * //Hard delete
	 * 
	@GetMapping("/delete") 
	public ModelAndView deleteBookById(@RequestParam("bookId") Integer bookId) {
		  bookService.hardDeleteBook(bookId); 
		  ModelAndView mav = new ModelAndView();
		  List<BookEntity> allBook = bookService.getAllBook(); 
		  mav.addObject("book", allBook); mav.setViewName("Books"); 
		  return mav; 
	}
	 */

	// Save Book
	@PostMapping("/addBook")
	public ModelAndView saveBook(BookEntity book) {
		ModelAndView mav = new ModelAndView();
		boolean savedStatus = bookService.saveBook(book);
		if (savedStatus) {
			mav.addObject("succMsg", "Record saved successfully!!!");
		} else {
			mav.addObject("errMsg", "Error while saving record...");
		}

		// VERY IMPORTANT → send fresh object again for form binding
		mav.addObject("book", new BookEntity());
		mav.setViewName("index");

		return mav;
	}

	/*
	 * 
	// Load form - Approach:1
	@GetMapping("/loadForm")
	public ModelAndView formBinding() {
		ModelAndView mav = new ModelAndView();
		mav.addObject("book", new BookEntity());
		mav.setViewName("index");
		return mav;
	}
	*
	*/
	
	//Load form -> Approach:2 "Using annotation @ModelAttribute"
	@GetMapping("/loadForm")
	public String formBinding(@ModelAttribute("book")  BookEntity book) {
		return "index";
	}

	// Display All books
	@GetMapping("/books")
	public ModelAndView getData() {
		ModelAndView mav = new ModelAndView();
		List<BookEntity> allBook = bookService.getAllBook();
		mav.addObject("book", allBook);
		mav.setViewName("Books");
		return mav;
	}

}
