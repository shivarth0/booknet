package com.booknet.repository;

import com.booknet.model.Book;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BookRepository extends JpaRepository<Book, Long> {

    Page<Book> findByActiveTrue(Pageable pageable);

    Page<Book> findByGenreAndActiveTrue(String genre, Pageable pageable);

    @Query("SELECT b FROM Book b WHERE b.active = true AND " +
           "(LOWER(b.title) LIKE LOWER(CONCAT('%', :q, '%')) OR " +
           "LOWER(b.author) LIKE LOWER(CONCAT('%', :q, '%')) OR " +
           "LOWER(b.isbn) LIKE LOWER(CONCAT('%', :q, '%')))")
    Page<Book> search(@Param("q") String query, Pageable pageable);

    @Query("SELECT b FROM Book b WHERE b.active = true AND " +
           "(LOWER(b.title) LIKE LOWER(CONCAT('%', :q, '%')) OR " +
           "LOWER(b.author) LIKE LOWER(CONCAT('%', :q, '%'))) AND " +
           "b.genre = :genre")
    Page<Book> searchByGenre(@Param("q") String query, @Param("genre") String genre, Pageable pageable);

    List<String> findDistinctGenreByActiveTrue();

    @Query("SELECT DISTINCT b.genre FROM Book b WHERE b.active = true")
    List<String> findAllGenres();

    long countByActiveTrue();
}
