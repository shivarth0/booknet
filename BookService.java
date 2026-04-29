package com.booknet.service;

import com.booknet.dto.BookDto;
import com.booknet.exception.ResourceNotFoundException;
import com.booknet.model.Book;
import com.booknet.repository.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class BookService {

    @Autowired private BookRepository bookRepository;

    public Page<BookDto.Summary> getBooks(String genre, String q, int page, int size, String sort) {
        Sort sortObj = switch (sort) {
            case "price-asc"   -> Sort.by("price").ascending();
            case "price-desc"  -> Sort.by("price").descending();
            case "rating-desc" -> Sort.by("rating").descending();
            case "title-asc"   -> Sort.by("title").ascending();
            default            -> Sort.by("id").ascending();
        };
        Pageable pageable = PageRequest.of(page, size, sortObj);

        Page<Book> books;
        if (q != null && !q.isBlank() && genre != null && !genre.isBlank()) {
            books = bookRepository.searchByGenre(q, genre, pageable);
        } else if (q != null && !q.isBlank()) {
            books = bookRepository.search(q, pageable);
        } else if (genre != null && !genre.isBlank()) {
            books = bookRepository.findByGenreAndActiveTrue(genre, pageable);
        } else {
            books = bookRepository.findByActiveTrue(pageable);
        }
        return books.map(this::toSummary);
    }

    public BookDto.Response getById(Long id) {
        Book book = bookRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Book not found: " + id));
        return toResponse(book);
    }

    public List<String> getGenres() {
        return bookRepository.findAllGenres();
    }

    // Admin operations
    public BookDto.Response create(BookDto.Request req) {
        Book book = fromRequest(req, new Book());
        return toResponse(bookRepository.save(book));
    }

    public BookDto.Response update(Long id, BookDto.Request req) {
        Book book = bookRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Book not found: " + id));
        fromRequest(req, book);
        return toResponse(bookRepository.save(book));
    }

    public void delete(Long id) {
        Book book = bookRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Book not found: " + id));
        book.setActive(false);
        bookRepository.save(book);
    }

    public Page<BookDto.Response> getAllForAdmin(int page, int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("id").descending());
        return bookRepository.findAll(pageable).map(this::toResponse);
    }

    // ── Mappers ─────────────────────────────────────────────
    private Book fromRequest(BookDto.Request req, Book book) {
        book.setTitle(req.getTitle());
        book.setAuthor(req.getAuthor());
        book.setPrice(req.getPrice());
        book.setGenre(req.getGenre());
        book.setRating(req.getRating());
        book.setDescription(req.getDescription());
        book.setBadge(req.getBadge());
        book.setCoverColor(req.getCoverColor());
        book.setIsbn(req.getIsbn());
        book.setPublisher(req.getPublisher());
        book.setPages(req.getPages());
        book.setStockQuantity(req.getStockQuantity() != null ? req.getStockQuantity() : 0);
        return book;
    }

    private BookDto.Summary toSummary(Book b) {
        BookDto.Summary s = new BookDto.Summary();
        s.setId(b.getId()); s.setTitle(b.getTitle()); s.setAuthor(b.getAuthor());
        s.setPrice(b.getPrice()); s.setGenre(b.getGenre()); s.setRating(b.getRating());
        s.setBadge(b.getBadge()); s.setCoverColor(b.getCoverColor());
        s.setStockQuantity(b.getStockQuantity());
        return s;
    }

    private BookDto.Response toResponse(Book b) {
        BookDto.Response r = new BookDto.Response();
        r.setId(b.getId()); r.setTitle(b.getTitle()); r.setAuthor(b.getAuthor());
        r.setPrice(b.getPrice()); r.setGenre(b.getGenre()); r.setRating(b.getRating());
        r.setDescription(b.getDescription()); r.setBadge(b.getBadge());
        r.setCoverColor(b.getCoverColor()); r.setIsbn(b.getIsbn());
        r.setPublisher(b.getPublisher()); r.setPages(b.getPages());
        r.setStockQuantity(b.getStockQuantity()); r.setActive(b.getActive());
        r.setCreatedAt(b.getCreatedAt());
        return r;
    }
}
