package com.nour.library.repository;
import com.nour.library.entity.Book;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
public interface BookRepository extends JpaRepository<Book, Long> {
	List<Book> findTop5ByOrderByIdDesc();
	List<Book> findByTitleContainingIgnoreCase(String keyword);
	List<Book> findByAuthorContainingIgnoreCase(String keyword);


}

