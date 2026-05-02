package com.bits.library.service;

import com.bits.library.entity.Author;

import java.util.List;

public interface AuthorService {

    List<Author> findAll();

    Author findById(Long id);

    Author save(Author author);

    Author update(Long id, Author updated);

    void deleteById(Long id);

    List<Author> findAuthorsWithBooks();

    boolean emailExists(String email);
}
