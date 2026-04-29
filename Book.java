package com.booknet.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "books")
public class Book {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    private String title;

    @NotBlank
    private String author;

    @NotNull
    @DecimalMin("0.0")
    private BigDecimal price;

    @NotBlank
    private String genre;

    private Double rating;

    @Column(columnDefinition = "TEXT")
    private String description;

    private String badge;
    private String coverColor;
    private String isbn;
    private String publisher;
    private Integer pages;

    @Column(nullable = false)
    private Integer stockQuantity = 0;

    private Boolean active = true;

    @CreationTimestamp
    private LocalDateTime createdAt;

    @UpdateTimestamp
    private LocalDateTime updatedAt;

    // ── Constructors ─────────────────────────────────────────
    public Book() {}

    // ── Builder ──────────────────────────────────────────────
    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private Long id;
        private String title, author, genre, description, badge, coverColor, isbn, publisher;
        private BigDecimal price;
        private Double rating;
        private Integer pages, stockQuantity = 0;
        private Boolean active = true;

        public Builder id(Long id) { this.id = id; return this; }
        public Builder title(String v) { this.title = v; return this; }
        public Builder author(String v) { this.author = v; return this; }
        public Builder price(BigDecimal v) { this.price = v; return this; }
        public Builder genre(String v) { this.genre = v; return this; }
        public Builder rating(Double v) { this.rating = v; return this; }
        public Builder description(String v) { this.description = v; return this; }
        public Builder badge(String v) { this.badge = v; return this; }
        public Builder coverColor(String v) { this.coverColor = v; return this; }
        public Builder isbn(String v) { this.isbn = v; return this; }
        public Builder publisher(String v) { this.publisher = v; return this; }
        public Builder pages(Integer v) { this.pages = v; return this; }
        public Builder stockQuantity(Integer v) { this.stockQuantity = v; return this; }
        public Builder active(Boolean v) { this.active = v; return this; }

        public Book build() {
            Book b = new Book();
            b.id = id; b.title = title; b.author = author; b.price = price;
            b.genre = genre; b.rating = rating; b.description = description;
            b.badge = badge; b.coverColor = coverColor; b.isbn = isbn;
            b.publisher = publisher; b.pages = pages;
            b.stockQuantity = stockQuantity; b.active = active;
            return b;
        }
    }

    // ── Getters & Setters ────────────────────────────────────
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getAuthor() { return author; }
    public void setAuthor(String author) { this.author = author; }
    public BigDecimal getPrice() { return price; }
    public void setPrice(BigDecimal price) { this.price = price; }
    public String getGenre() { return genre; }
    public void setGenre(String genre) { this.genre = genre; }
    public Double getRating() { return rating; }
    public void setRating(Double rating) { this.rating = rating; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public String getBadge() { return badge; }
    public void setBadge(String badge) { this.badge = badge; }
    public String getCoverColor() { return coverColor; }
    public void setCoverColor(String coverColor) { this.coverColor = coverColor; }
    public String getIsbn() { return isbn; }
    public void setIsbn(String isbn) { this.isbn = isbn; }
    public String getPublisher() { return publisher; }
    public void setPublisher(String publisher) { this.publisher = publisher; }
    public Integer getPages() { return pages; }
    public void setPages(Integer pages) { this.pages = pages; }
    public Integer getStockQuantity() { return stockQuantity; }
    public void setStockQuantity(Integer stockQuantity) { this.stockQuantity = stockQuantity; }
    public Boolean getActive() { return active; }
    public void setActive(Boolean active) { this.active = active; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }
}
