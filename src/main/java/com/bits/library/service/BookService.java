package com.bits.library.service;

import com.bits.library.dto.BookAuthorDTO;
import com.bits.library.entity.Book;

import java.util.List;

public interface BookService {

    List<Book> findAll();

    Book findById(Long id);

    Book save(Book book);

    Book update(Long id, Book updated);

    void deleteById(Long id);

    List<BookAuthorDTO> findAllBooksWithAuthorDetails();

    boolean isbnExists(String isbn);
}
