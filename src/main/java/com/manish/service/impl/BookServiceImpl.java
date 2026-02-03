package com.manish.service.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.manish.entity.BookEntity;
import com.manish.repository.BookRepository;
import com.manish.service.BookService;

@Service
public class BookServiceImpl implements BookService {

	private BookRepository bookRepo;

	
	//Auto wiring
	public BookServiceImpl(BookRepository bookRepo) {
		this.bookRepo = bookRepo;
	}

	@Override
	public List<BookEntity> getAllBook() {
		return bookRepo.findByActiveSW("Y");
	}

	@Override
	public boolean saveBook(BookEntity book) {
		book.setActiveSW("Y");
		BookEntity savedBook = bookRepo.save(book);
		if (savedBook.getBookId() != null) {
			return true;
		}
		return false;
	}

	@Override
	public void hardDeleteBook(Integer bookId) {
		bookRepo.deleteById(bookId);
	}

	@Override
	public void softDeleteBook(Integer bookId) {

		// Step 1: Try to fetch the book from DB using its ID
		Optional<BookEntity> findById = bookRepo.findById(bookId);
		// Step 2: Check whether the book actually exists
		if (findById.isPresent()) {
			// Step 3: If present, get the BookEntity object
			BookEntity book = findById.get();
			// Step 4: Instead of deleting the record, mark it as inactive (soft delete)
			book.setActiveSW("N"); // N = Not Active / Deleted
			// Step 5: Save the updated entity back to database
			bookRepo.save(book);
		}
	}
	
	@Override
	public BookEntity getBookById(Integer bookId) {
		Optional<BookEntity> findById = bookRepo.findById(bookId);
		if(findById.isPresent()) {
			return findById.get();
		}
		return null;
	}

}
