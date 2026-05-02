package com.bits.library.repository;

import com.bits.library.dto.BookAuthorDTO;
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
class BookRepositoryTest {

    @Autowired
    private BookRepository bookRepository;

    @Autowired
    private AuthorRepository authorRepository;

    private Author author;
    private Book savedBook;

    @BeforeEach
    void setUp() {
        bookRepository.deleteAll();
        authorRepository.deleteAll();

        author    = authorRepository.save(new Author("Jane Doe", "jane@example.com", 1975, "British"));
        savedBook = bookRepository.save(new Book("Test Book", "Fiction", 2000, "ISBN-001", author));
    }

    @Test
    void findByIsbn_existingIsbn_returnsBook() {
        Optional<Book> result = bookRepository.findByIsbn("ISBN-001");
        assertThat(result).isPresent();
        assertThat(result.get().getTitle()).isEqualTo("Test Book");
    }

    @Test
    void findByIsbn_unknownIsbn_returnsEmpty() {
        assertThat(bookRepository.findByIsbn("ISBN-999")).isEmpty();
    }

    @Test
    void existsByIsbn_knownIsbn_returnsTrue() {
        assertThat(bookRepository.existsByIsbn("ISBN-001")).isTrue();
    }

    @Test
    void existsByIsbn_unknownIsbn_returnsFalse() {
        assertThat(bookRepository.existsByIsbn("ISBN-999")).isFalse();
    }

    @Test
    void findByGenre_returnsMatchingBooks() {
        bookRepository.save(new Book("Another Fiction", "Fiction", 2010, "ISBN-002", author));
        bookRepository.save(new Book("Non-Fiction Book", "Non-Fiction", 2015, "ISBN-003", author));

        List<Book> fiction = bookRepository.findByGenre("Fiction");
        assertThat(fiction).hasSize(2);
        assertThat(fiction).extracting(Book::getGenre).containsOnly("Fiction");
    }

    @Test
    void findByAuthorId_returnsBooksBelongingToAuthor() {
        Author author2 = authorRepository.save(new Author("Other Author", "other@example.com", 1980, "American"));
        bookRepository.save(new Book("Other's Book", "Drama", 2005, "ISBN-004", author2));

        List<Book> result = bookRepository.findByAuthorId(author.getId());
        assertThat(result).hasSize(1);
        assertThat(result.get(0).getTitle()).isEqualTo("Test Book");
    }

    @Test
    void findAllBooksWithAuthorDetails_innerJoin_returnsDTO() {
        List<BookAuthorDTO> results = bookRepository.findAllBooksWithAuthorDetails();
        assertThat(results).hasSize(1);

        BookAuthorDTO dto = results.get(0);
        assertThat(dto.getBookTitle()).isEqualTo("Test Book");
        assertThat(dto.getAuthorName()).isEqualTo("Jane Doe");
        assertThat(dto.getAuthorNationality()).isEqualTo("British");
        assertThat(dto.getIsbn()).isEqualTo("ISBN-001");
    }

    @Test
    void findAllByOrderByPublishedYearDesc_returnsSortedDesc() {
        bookRepository.save(new Book("Old Book",  "History", 1800, "ISBN-005", author));
        bookRepository.save(new Book("New Book",  "Sci-Fi",  2023, "ISBN-006", author));

        List<Book> result = bookRepository.findAllByOrderByPublishedYearDesc();
        assertThat(result).isNotEmpty();
        for (int i = 0; i < result.size() - 1; i++) {
            assertThat(result.get(i).getPublishedYear())
                    .isGreaterThanOrEqualTo(result.get(i + 1).getPublishedYear());
        }
    }
}
