package com.bits.library.repository;

import com.bits.library.entity.Author;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface AuthorRepository extends JpaRepository<Author, Long> {

    Optional<Author> findByEmail(String email);

    List<Author> findByNationality(String nationality);

    boolean existsByEmail(String email);

    /** Returns authors who have at least one book (inner join). */
    @Query("SELECT DISTINCT a FROM Author a INNER JOIN a.books b")
    List<Author> findAuthorsWithBooks();

    /** Returns authors ordered by name ascending. */
    List<Author> findAllByOrderByNameAsc();
}
