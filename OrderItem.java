package com.booknet.model;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "order_items")
public class OrderItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "order_id")
    private Order order;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "book_id")
    private Book book;

    private Integer quantity;
    private BigDecimal unitPrice;
    private BigDecimal lineTotal;

    // ── Constructors ─────────────────────────────────────────
    public OrderItem() {}

    // ── Builder ──────────────────────────────────────────────
    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private Long id;
        private Order order;
        private Book book;
        private Integer quantity;
        private BigDecimal unitPrice, lineTotal;

        public Builder id(Long v) { this.id = v; return this; }
        public Builder order(Order v) { this.order = v; return this; }
        public Builder book(Book v) { this.book = v; return this; }
        public Builder quantity(Integer v) { this.quantity = v; return this; }
        public Builder unitPrice(BigDecimal v) { this.unitPrice = v; return this; }
        public Builder lineTotal(BigDecimal v) { this.lineTotal = v; return this; }

        public OrderItem build() {
            OrderItem i = new OrderItem();
            i.id = id; i.order = order; i.book = book;
            i.quantity = quantity; i.unitPrice = unitPrice; i.lineTotal = lineTotal;
            return i;
        }
    }

    // ── Getters & Setters ────────────────────────────────────
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Order getOrder() { return order; }
    public void setOrder(Order order) { this.order = order; }
    public Book getBook() { return book; }
    public void setBook(Book book) { this.book = book; }
    public Integer getQuantity() { return quantity; }
    public void setQuantity(Integer quantity) { this.quantity = quantity; }
    public BigDecimal getUnitPrice() { return unitPrice; }
    public void setUnitPrice(BigDecimal unitPrice) { this.unitPrice = unitPrice; }
    public BigDecimal getLineTotal() { return lineTotal; }
    public void setLineTotal(BigDecimal lineTotal) { this.lineTotal = lineTotal; }
}
