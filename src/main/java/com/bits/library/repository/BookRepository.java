package com.bits.library.repository;

import com.bits.library.dto.BookAuthorDTO;
import com.bits.library.entity.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface BookRepository extends JpaRepository<Book, Long> {

    Optional<Book> findByIsbn(String isbn);

    boolean existsByIsbn(String isbn);

    List<Book> findByGenre(String genre);

    List<Book> findByAuthorId(Long authorId);

    /**
     * Custom JPQL query — INNER JOIN between books and authors.
     * Returns a DTO projection with combined book and author data.
     */
    @Query("""
        SELECT new com.bits.library.dto.BookAuthorDTO(
            b.id, b.title, b.genre, b.publishedYear, b.isbn,
            a.id, a.name, a.nationality
        )
        FROM Book b INNER JOIN b.author a
        ORDER BY b.title ASC
        """)
    List<BookAuthorDTO> findAllBooksWithAuthorDetails();

    /** Books ordered by published year descending. */
    List<Book> findAllByOrderByPublishedYearDesc();
}
