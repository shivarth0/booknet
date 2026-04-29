package com.booknet.controller;

import com.booknet.dto.*;
import com.booknet.service.*;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/admin")
@PreAuthorize("hasRole('ADMIN')")
public class AdminController {

    @Autowired private BookService bookService;
    @Autowired private OrderService orderService;
    @Autowired private DashboardService dashboardService;

    // ── Dashboard ──────────────────────────────────────────

    /** GET /api/admin/dashboard */
    @GetMapping("/dashboard")
    public ResponseEntity<DashboardDto> getDashboard() {
        return ResponseEntity.ok(dashboardService.getDashboard());
    }

    // ── Books ──────────────────────────────────────────────

    /** GET /api/admin/books */
    @GetMapping("/books")
    public ResponseEntity<Page<BookDto.Response>> listBooks(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size) {
        return ResponseEntity.ok(bookService.getAllForAdmin(page, size));
    }

    /** POST /api/admin/books */
    @PostMapping("/books")
    public ResponseEntity<BookDto.Response> createBook(@Valid @RequestBody BookDto.Request req) {
        return ResponseEntity.ok(bookService.create(req));
    }

    /** PUT /api/admin/books/{id} */
    @PutMapping("/books/{id}")
    public ResponseEntity<BookDto.Response> updateBook(
            @PathVariable Long id,
            @Valid @RequestBody BookDto.Request req) {
        return ResponseEntity.ok(bookService.update(id, req));
    }

    /** DELETE /api/admin/books/{id} */
    @DeleteMapping("/books/{id}")
    public ResponseEntity<?> deleteBook(@PathVariable Long id) {
        bookService.delete(id);
        return ResponseEntity.ok(Map.of("message", "Book deactivated successfully"));
    }

    // ── Orders ─────────────────────────────────────────────

    /** GET /api/admin/orders */
    @GetMapping("/orders")
    public ResponseEntity<Page<OrderDto.Response>> listOrders(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size) {
        return ResponseEntity.ok(orderService.getAllOrders(page, size));
    }

    /** PATCH /api/admin/orders/{id}/status */
    @PatchMapping("/orders/{id}/status")
    public ResponseEntity<OrderDto.Response> updateOrderStatus(
            @PathVariable Long id,
            @RequestBody Map<String, String> body) {
        return ResponseEntity.ok(orderService.updateStatus(id, body.get("status")));
    }
}
