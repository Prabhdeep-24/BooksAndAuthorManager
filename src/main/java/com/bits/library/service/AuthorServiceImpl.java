package com.bits.library.service;

import com.bits.library.entity.Author;
import com.bits.library.exception.ResourceNotFoundException;
import com.bits.library.repository.AuthorRepository;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class AuthorServiceImpl implements AuthorService {

    private final AuthorRepository authorRepository;

    public AuthorServiceImpl(AuthorRepository authorRepository) {
        this.authorRepository = authorRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public List<Author> findAll() {
        return authorRepository.findAllByOrderByNameAsc();
    }

    @Override
    @Transactional(readOnly = true)
    public Author findById(Long id) {
        return authorRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Author not found with id: " + id));
    }

    @Override
    public Author save(Author author) {
        if (authorRepository.existsByEmail(author.getEmail())) {
            throw new DataIntegrityViolationException(
                    "An author with email '" + author.getEmail() + "' already exists.");
        }
        return authorRepository.save(author);
    }

    @Override
    public Author update(Long id, Author updated) {
        Author existing = findById(id);

        // Allow same email for the same author, but block duplicates across others
        if (!existing.getEmail().equalsIgnoreCase(updated.getEmail())
                && authorRepository.existsByEmail(updated.getEmail())) {
            throw new DataIntegrityViolationException(
                    "Email '" + updated.getEmail() + "' is already used by another author.");
        }

        existing.setName(updated.getName());
        existing.setEmail(updated.getEmail());
        existing.setBirthYear(updated.getBirthYear());
        existing.setNationality(updated.getNationality());
        return authorRepository.save(existing);
    }

    @Override
    public void deleteById(Long id) {
        Author author = findById(id);
        authorRepository.delete(author);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Author> findAuthorsWithBooks() {
        return authorRepository.findAuthorsWithBooks();
    }

    @Override
    @Transactional(readOnly = true)
    public boolean emailExists(String email) {
        return authorRepository.existsByEmail(email);
    }
}
