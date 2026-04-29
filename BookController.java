package com.booknet.controller;

import com.booknet.dto.BookDto;
import com.booknet.service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/books")
public class BookController {

    @Autowired private BookService bookService;

    /**
     * GET /api/books
     * Params: genre, q, page, size, sort
     */
    @GetMapping
    public ResponseEntity<Page<BookDto.Summary>> getBooks(
            @RequestParam(required = false) String genre,
            @RequestParam(required = false) String q,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "12") int size,
            @RequestParam(defaultValue = "default") String sort) {
        return ResponseEntity.ok(bookService.getBooks(genre, q, page, size, sort));
    }

    /**
     * GET /api/books/{id}
     */
    @GetMapping("/{id}")
    public ResponseEntity<BookDto.Response> getBook(@PathVariable Long id) {
        return ResponseEntity.ok(bookService.getById(id));
    }

    /**
     * GET /api/books/genres
     */
    @GetMapping("/genres")
    public ResponseEntity<List<String>> getGenres() {
        return ResponseEntity.ok(bookService.getGenres());
    }
}
