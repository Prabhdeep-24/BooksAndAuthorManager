package com.bits.library.service;

import com.bits.library.entity.Author;
import com.bits.library.exception.ResourceNotFoundException;
import com.bits.library.repository.AuthorRepository;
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
class AuthorServiceTest {

    @Mock
    private AuthorRepository authorRepository;

    @InjectMocks
    private AuthorServiceImpl authorService;

    private Author author;

    @BeforeEach
    void setUp() {
        author = new Author("George Orwell", "orwell@test.com", 1903, "British");
        author.setId(1L);
    }

    // ---- findAll ----

    @Test
    void findAll_returnsListFromRepository() {
        when(authorRepository.findAllByOrderByNameAsc()).thenReturn(List.of(author));

        List<Author> result = authorService.findAll();

        assertThat(result).hasSize(1).contains(author);
        verify(authorRepository).findAllByOrderByNameAsc();
    }

    // ---- findById ----

    @Test
    void findById_existingId_returnsAuthor() {
        when(authorRepository.findById(1L)).thenReturn(Optional.of(author));

        Author result = authorService.findById(1L);

        assertThat(result).isEqualTo(author);
    }

    @Test
    void findById_missingId_throwsResourceNotFoundException() {
        when(authorRepository.findById(99L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> authorService.findById(99L))
                .isInstanceOf(ResourceNotFoundException.class)
                .hasMessageContaining("99");
    }

    // ---- save ----

    @Test
    void save_newEmail_persistsAuthor() {
        when(authorRepository.existsByEmail("orwell@test.com")).thenReturn(false);
        when(authorRepository.save(author)).thenReturn(author);

        Author result = authorService.save(author);

        assertThat(result).isEqualTo(author);
        verify(authorRepository).save(author);
    }

    @Test
    void save_duplicateEmail_throwsDataIntegrityViolation() {
        when(authorRepository.existsByEmail("orwell@test.com")).thenReturn(true);

        assertThatThrownBy(() -> authorService.save(author))
                .isInstanceOf(DataIntegrityViolationException.class)
                .hasMessageContaining("orwell@test.com");

        verify(authorRepository, never()).save(any());
    }

    // ---- update ----

    @Test
    void update_sameEmail_updatesOtherFields() {
        Author updated = new Author("Eric Blair", "orwell@test.com", 1903, "British");

        when(authorRepository.findById(1L)).thenReturn(Optional.of(author));
        when(authorRepository.save(any(Author.class))).thenAnswer(inv -> inv.getArgument(0));

        Author result = authorService.update(1L, updated);

        assertThat(result.getName()).isEqualTo("Eric Blair");
        verify(authorRepository).save(author);
    }

    @Test
    void update_emailTakenByOther_throwsDataIntegrityViolation() {
        Author updated = new Author("Eric Blair", "taken@test.com", 1903, "British");

        when(authorRepository.findById(1L)).thenReturn(Optional.of(author));
        when(authorRepository.existsByEmail("taken@test.com")).thenReturn(true);

        assertThatThrownBy(() -> authorService.update(1L, updated))
                .isInstanceOf(DataIntegrityViolationException.class)
                .hasMessageContaining("taken@test.com");
    }

    @Test
    void update_missingId_throwsResourceNotFoundException() {
        when(authorRepository.findById(99L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> authorService.update(99L, author))
                .isInstanceOf(ResourceNotFoundException.class);
    }

    // ---- findAuthorsWithBooks ----

    @Test
    void findAuthorsWithBooks_delegatesToRepository() {
        when(authorRepository.findAuthorsWithBooks()).thenReturn(List.of(author));

        List<Author> result = authorService.findAuthorsWithBooks();

        assertThat(result).containsExactly(author);
        verify(authorRepository).findAuthorsWithBooks();
    }

    // ---- emailExists ----

    @Test
    void emailExists_knownEmail_returnsTrue() {
        when(authorRepository.existsByEmail("orwell@test.com")).thenReturn(true);
        assertThat(authorService.emailExists("orwell@test.com")).isTrue();
    }
}
