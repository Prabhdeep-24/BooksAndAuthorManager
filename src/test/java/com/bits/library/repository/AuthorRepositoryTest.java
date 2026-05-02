package com.bits.library.repository;

import com.bits.library.entity.Author;
import com.bits.library.entity.Book;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class AuthorRepositoryTest {

    @Autowired
    private AuthorRepository authorRepository;

    @Autowired
    private BookRepository bookRepository;

    private Author savedAuthor;

    @BeforeEach
    void setUp() {
        bookRepository.deleteAll();
        authorRepository.deleteAll();
        savedAuthor = authorRepository.save(
                new Author("Test Author", "test@example.com", 1970, "British"));
    }

    @Test
    void findByEmail_existingEmail_returnsAuthor() {
        Optional<Author> result = authorRepository.findByEmail("test@example.com");
        assertThat(result).isPresent();
        assertThat(result.get().getName()).isEqualTo("Test Author");
    }

    @Test
    void findByEmail_unknownEmail_returnsEmpty() {
        assertThat(authorRepository.findByEmail("nobody@example.com")).isEmpty();
    }

    @Test
    void existsByEmail_knownEmail_returnsTrue() {
        assertThat(authorRepository.existsByEmail("test@example.com")).isTrue();
    }

    @Test
    void existsByEmail_unknownEmail_returnsFalse() {
        assertThat(authorRepository.existsByEmail("other@example.com")).isFalse();
    }

    @Test
    void findByNationality_matchingNationality_returnsList() {
        authorRepository.save(new Author("Another British", "brit2@example.com", 1965, "British"));
        List<Author> result = authorRepository.findByNationality("British");
        assertThat(result).hasSize(2);
    }

    @Test
    void findAllByOrderByNameAsc_returnsAlphabeticallySorted() {
        authorRepository.save(new Author("Alice", "alice@example.com", 1980, "American"));
        authorRepository.save(new Author("Zara",  "zara@example.com",  1985, "Australian"));

        List<Author> result = authorRepository.findAllByOrderByNameAsc();
        assertThat(result).isNotEmpty();
        for (int i = 0; i < result.size() - 1; i++) {
            assertThat(result.get(i).getName().compareTo(result.get(i + 1).getName()))
                    .isLessThanOrEqualTo(0);
        }
    }

    @Test
    void findAuthorsWithBooks_onlyReturnsAuthorsWhoHaveBooks() {
        // savedAuthor has no books — create a second author with a book
        Author withBook = authorRepository.save(
                new Author("Booked Author", "booked@example.com", 1960, "French"));
        bookRepository.save(new Book("Some Book", "Fiction", 2000, "ISBN-UNIQUE-001", withBook));

        List<Author> result = authorRepository.findAuthorsWithBooks();
        assertThat(result).extracting(Author::getEmail).containsExactly("booked@example.com");
    }

    @Test
    void save_persistsAuthorWithAllFields() {
        Author a = authorRepository.save(new Author("New Author", "new@example.com", 1990, "Canadian"));
        assertThat(a.getId()).isNotNull();
        assertThat(a.getName()).isEqualTo("New Author");
        assertThat(a.getNationality()).isEqualTo("Canadian");
    }
}
