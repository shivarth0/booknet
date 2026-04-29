package com.booknet.model;

import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "orders")
public class Order {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String orderNumber;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")
    private User user;

    @OneToMany(mappedBy = "order", cascade = CascadeType.ALL)
    private List<OrderItem> items;

    @Column(nullable = false)
    private BigDecimal subtotal;

    @Column(nullable = false)
    private BigDecimal tax;

    @Column(nullable = false)
    private BigDecimal total;

    @Enumerated(EnumType.STRING)
    private OrderStatus status = OrderStatus.PROCESSING;

    private String shippingAddress;
    private String shippingCity;
    private String shippingPin;

    @CreationTimestamp
    private LocalDateTime createdAt;

    public enum OrderStatus { PROCESSING, SHIPPED, DELIVERED, CANCELLED }

    // ── Constructors ─────────────────────────────────────────
    public Order() {}

    // ── Builder ──────────────────────────────────────────────
    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private Long id;
        private String orderNumber, shippingAddress, shippingCity, shippingPin;
        private User user;
        private List<OrderItem> items;
        private BigDecimal subtotal, tax, total;
        private OrderStatus status = OrderStatus.PROCESSING;

        public Builder id(Long v) { this.id = v; return this; }
        public Builder orderNumber(String v) { this.orderNumber = v; return this; }
        public Builder user(User v) { this.user = v; return this; }
        public Builder items(List<OrderItem> v) { this.items = v; return this; }
        public Builder subtotal(BigDecimal v) { this.subtotal = v; return this; }
        public Builder tax(BigDecimal v) { this.tax = v; return this; }
        public Builder total(BigDecimal v) { this.total = v; return this; }
        public Builder status(OrderStatus v) { this.status = v; return this; }
        public Builder shippingAddress(String v) { this.shippingAddress = v; return this; }
        public Builder shippingCity(String v) { this.shippingCity = v; return this; }
        public Builder shippingPin(String v) { this.shippingPin = v; return this; }

        public Order build() {
            Order o = new Order();
            o.id = id; o.orderNumber = orderNumber; o.user = user; o.items = items;
            o.subtotal = subtotal; o.tax = tax; o.total = total; o.status = status;
            o.shippingAddress = shippingAddress; o.shippingCity = shippingCity;
            o.shippingPin = shippingPin;
            return o;
        }
    }

    // ── Getters & Setters ────────────────────────────────────
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getOrderNumber() { return orderNumber; }
    public void setOrderNumber(String orderNumber) { this.orderNumber = orderNumber; }
    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }
    public List<OrderItem> getItems() { return items; }
    public void setItems(List<OrderItem> items) { this.items = items; }
    public BigDecimal getSubtotal() { return subtotal; }
    public void setSubtotal(BigDecimal subtotal) { this.subtotal = subtotal; }
    public BigDecimal getTax() { return tax; }
    public void setTax(BigDecimal tax) { this.tax = tax; }
    public BigDecimal getTotal() { return total; }
    public void setTotal(BigDecimal total) { this.total = total; }
    public OrderStatus getStatus() { return status; }
    public void setStatus(OrderStatus status) { this.status = status; }
    public String getShippingAddress() { return shippingAddress; }
    public void setShippingAddress(String shippingAddress) { this.shippingAddress = shippingAddress; }
    public String getShippingCity() { return shippingCity; }
    public void setShippingCity(String shippingCity) { this.shippingCity = shippingCity; }
    public String getShippingPin() { return shippingPin; }
    public void setShippingPin(String shippingPin) { this.shippingPin = shippingPin; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
}
