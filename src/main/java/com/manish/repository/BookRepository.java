package com.manish.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.manish.entity.BookEntity;

public interface BookRepository extends JpaRepository<BookEntity, Integer>{
	
	public List<BookEntity> findByActiveSW(String activeSW);
}
