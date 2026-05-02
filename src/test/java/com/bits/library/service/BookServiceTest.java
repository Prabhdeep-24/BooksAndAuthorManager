package com.bits.library.service;

import com.bits.library.dto.BookAuthorDTO;
import com.bits.library.entity.Author;
import com.bits.library.entity.Book;
import com.bits.library.exception.ResourceNotFoundException;
import com.bits.library.repository.BookRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.dao.DataIntegrityViolationException;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class BookServiceTest {

    @Mock
    private BookRepository bookRepository;

    @InjectMocks
    private BookServiceImpl bookService;

    private Author author;
    private Book book;

    @BeforeEach
    void setUp() {
        author = new Author("Jane Austen", "austen@test.com", 1775, "British");
        author.setId(1L);

        book = new Book("Pride and Prejudice", "Romance", 1813, "978-001", author);
        book.setId(1L);
    }

    // ---- findAll ----

    @Test
    void findAll_returnsBooksFromRepository() {
        when(bookRepository.findAllByOrderByPublishedYearDesc()).thenReturn(List.of(book));

        List<Book> result = bookService.findAll();

        assertThat(result).hasSize(1).contains(book);
        verify(bookRepository).findAllByOrderByPublishedYearDesc();
    }

    // ---- findById ----

    @Test
    void findById_existingId_returnsBook() {
        when(bookRepository.findById(1L)).thenReturn(Optional.of(book));

        Book result = bookService.findById(1L);

        assertThat(result).isEqualTo(book);
    }

    @Test
    void findById_missingId_throwsResourceNotFoundException() {
        when(bookRepository.findById(99L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> bookService.findById(99L))
                .isInstanceOf(ResourceNotFoundException.class)
                .hasMessageContaining("99");
    }

    // ---- save ----

    @Test
    void save_newIsbn_persistsBook() {
        when(bookRepository.existsByIsbn("978-001")).thenReturn(false);
        when(bookRepository.save(book)).thenReturn(book);

        Book result = bookService.save(book);

        assertThat(result).isEqualTo(book);
        verify(bookRepository).save(book);
    }

    @Test
    void save_duplicateIsbn_throwsDataIntegrityViolation() {
        when(bookRepository.existsByIsbn("978-001")).thenReturn(true);

        assertThatThrownBy(() -> bookService.save(book))
                .isInstanceOf(DataIntegrityViolationException.class)
                .hasMessageContaining("978-001");

        verify(bookRepository, never()).save(any());
    }

    // ---- update ----

    @Test
    void update_sameIsbn_updatesOtherFields() {
        Book updated = new Book("Sense and Sensibility", "Romance", 1811, "978-001", author);

        when(bookRepository.findById(1L)).thenReturn(Optional.of(book));
        when(bookRepository.save(any(Book.class))).thenAnswer(inv -> inv.getArgument(0));

        Book result = bookService.update(1L, updated);

        assertThat(result.getTitle()).isEqualTo("Sense and Sensibility");
        assertThat(result.getPublishedYear()).isEqualTo(1811);
    }

    @Test
    void update_isbnTakenByOther_throwsDataIntegrityViolation() {
        Book updated = new Book("New Title", "Fiction", 2000, "978-TAKEN", author);

        when(bookRepository.findById(1L)).thenReturn(Optional.of(book));
        when(bookRepository.existsByIsbn("978-TAKEN")).thenReturn(true);

        assertThatThrownBy(() -> bookService.update(1L, updated))
                .isInstanceOf(DataIntegrityViolationException.class)
                .hasMessageContaining("978-TAKEN");
    }

    @Test
    void update_missingId_throwsResourceNotFoundException() {
        when(bookRepository.findById(99L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> bookService.update(99L, book))
                .isInstanceOf(ResourceNotFoundException.class);
    }

    // ---- findAllBooksWithAuthorDetails ----

    @Test
    void findAllBooksWithAuthorDetails_returnsInnerJoinResult() {
        BookAuthorDTO dto = new BookAuthorDTO(
                1L, "Pride and Prejudice", "Romance", 1813, "978-001",
                1L, "Jane Austen", "British");
        when(bookRepository.findAllBooksWithAuthorDetails()).thenReturn(List.of(dto));

        List<BookAuthorDTO> result = bookService.findAllBooksWithAuthorDetails();

        assertThat(result).hasSize(1);
        assertThat(result.get(0).getBookTitle()).isEqualTo("Pride and Prejudice");
        assertThat(result.get(0).getAuthorName()).isEqualTo("Jane Austen");
    }

    // ---- isbnExists ----

    @Test
    void isbnExists_knownIsbn_returnsTrue() {
        when(bookRepository.existsByIsbn("978-001")).thenReturn(true);
        assertThat(bookService.isbnExists("978-001")).isTrue();
    }

    @Test
    void isbnExists_unknownIsbn_returnsFalse() {
        when(bookRepository.existsByIsbn("978-XYZ")).thenReturn(false);
        assertThat(bookService.isbnExists("978-XYZ")).isFalse();
    }
}
