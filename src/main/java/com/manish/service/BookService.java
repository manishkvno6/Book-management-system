package com.manish.service;

import java.util.List;

import com.manish.entity.BookEntity;

public interface BookService {
	
	public List<BookEntity> getAllBook();
	
	public boolean saveBook(BookEntity book);
	
	public void hardDeleteBook(Integer bookId);
	
	public void softDeleteBook(Integer bookId);
	
	public BookEntity getBookById(Integer bookId);
}
