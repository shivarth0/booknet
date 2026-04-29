package com.booknet.dto;

import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

public class BookDto {

    public static class Request {
        @NotBlank private String title;
        @NotBlank private String author;
        @NotNull @DecimalMin("0") private BigDecimal price;
        @NotBlank private String genre;
        private Double rating;
        private String description;
        private String badge;
        private String coverColor;
        private String isbn;
        private String publisher;
        private Integer pages;
        private Integer stockQuantity;

        public String getTitle() { return title; }
        public void setTitle(String v) { this.title = v; }
        public String getAuthor() { return author; }
        public void setAuthor(String v) { this.author = v; }
        public BigDecimal getPrice() { return price; }
        public void setPrice(BigDecimal v) { this.price = v; }
        public String getGenre() { return genre; }
        public void setGenre(String v) { this.genre = v; }
        public Double getRating() { return rating; }
        public void setRating(Double v) { this.rating = v; }
        public String getDescription() { return description; }
        public void setDescription(String v) { this.description = v; }
        public String getBadge() { return badge; }
        public void setBadge(String v) { this.badge = v; }
        public String getCoverColor() { return coverColor; }
        public void setCoverColor(String v) { this.coverColor = v; }
        public String getIsbn() { return isbn; }
        public void setIsbn(String v) { this.isbn = v; }
        public String getPublisher() { return publisher; }
        public void setPublisher(String v) { this.publisher = v; }
        public Integer getPages() { return pages; }
        public void setPages(Integer v) { this.pages = v; }
        public Integer getStockQuantity() { return stockQuantity; }
        public void setStockQuantity(Integer v) { this.stockQuantity = v; }
    }

    public static class Response {
        private Long id;
        private String title;
        private String author;
        private BigDecimal price;
        private String genre;
        private Double rating;
        private String description;
        private String badge;
        private String coverColor;
        private String isbn;
        private String publisher;
        private Integer pages;
        private Integer stockQuantity;
        private Boolean active;
        private LocalDateTime createdAt;

        public Long getId() { return id; }
        public void setId(Long v) { this.id = v; }
        public String getTitle() { return title; }
        public void setTitle(String v) { this.title = v; }
        public String getAuthor() { return author; }
        public void setAuthor(String v) { this.author = v; }
        public BigDecimal getPrice() { return price; }
        public void setPrice(BigDecimal v) { this.price = v; }
        public String getGenre() { return genre; }
        public void setGenre(String v) { this.genre = v; }
        public Double getRating() { return rating; }
        public void setRating(Double v) { this.rating = v; }
        public String getDescription() { return description; }
        public void setDescription(String v) { this.description = v; }
        public String getBadge() { return badge; }
        public void setBadge(String v) { this.badge = v; }
        public String getCoverColor() { return coverColor; }
        public void setCoverColor(String v) { this.coverColor = v; }
        public String getIsbn() { return isbn; }
        public void setIsbn(String v) { this.isbn = v; }
        public String getPublisher() { return publisher; }
        public void setPublisher(String v) { this.publisher = v; }
        public Integer getPages() { return pages; }
        public void setPages(Integer v) { this.pages = v; }
        public Integer getStockQuantity() { return stockQuantity; }
        public void setStockQuantity(Integer v) { this.stockQuantity = v; }
        public Boolean getActive() { return active; }
        public void setActive(Boolean v) { this.active = v; }
        public LocalDateTime getCreatedAt() { return createdAt; }
        public void setCreatedAt(LocalDateTime v) { this.createdAt = v; }
    }

    public static class Summary {
        private Long id;
        private String title;
        private String author;
        private BigDecimal price;
        private String genre;
        private Double rating;
        private String badge;
        private String coverColor;
        private Integer stockQuantity;

        public Long getId() { return id; }
        public void setId(Long v) { this.id = v; }
        public String getTitle() { return title; }
        public void setTitle(String v) { this.title = v; }
        public String getAuthor() { return author; }
        public void setAuthor(String v) { this.author = v; }
        public BigDecimal getPrice() { return price; }
        public void setPrice(BigDecimal v) { this.price = v; }
        public String getGenre() { return genre; }
        public void setGenre(String v) { this.genre = v; }
        public Double getRating() { return rating; }
        public void setRating(Double v) { this.rating = v; }
        public String getBadge() { return badge; }
        public void setBadge(String v) { this.badge = v; }
        public String getCoverColor() { return coverColor; }
        public void setCoverColor(String v) { this.coverColor = v; }
        public Integer getStockQuantity() { return stockQuantity; }
        public void setStockQuantity(Integer v) { this.stockQuantity = v; }
    }
}
