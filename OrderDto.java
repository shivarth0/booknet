package com.booknet.dto;

import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

public class OrderDto {

    public static class CartItem {
        @NotNull private Long bookId;
        @Min(1) private Integer quantity;

        public Long getBookId() { return bookId; }
        public void setBookId(Long v) { this.bookId = v; }
        public Integer getQuantity() { return quantity; }
        public void setQuantity(Integer v) { this.quantity = v; }
    }

    public static class PlaceOrderRequest {
        private List<CartItem> items;
        private String shippingAddress;
        private String shippingCity;
        private String shippingPin;

        public List<CartItem> getItems() { return items; }
        public void setItems(List<CartItem> v) { this.items = v; }
        public String getShippingAddress() { return shippingAddress; }
        public void setShippingAddress(String v) { this.shippingAddress = v; }
        public String getShippingCity() { return shippingCity; }
        public void setShippingCity(String v) { this.shippingCity = v; }
        public String getShippingPin() { return shippingPin; }
        public void setShippingPin(String v) { this.shippingPin = v; }
    }

    public static class ItemResponse {
        private Long bookId;
        private String bookTitle;
        private String bookAuthor;
        private Integer quantity;
        private BigDecimal unitPrice;
        private BigDecimal lineTotal;

        public Long getBookId() { return bookId; }
        public void setBookId(Long v) { this.bookId = v; }
        public String getBookTitle() { return bookTitle; }
        public void setBookTitle(String v) { this.bookTitle = v; }
        public String getBookAuthor() { return bookAuthor; }
        public void setBookAuthor(String v) { this.bookAuthor = v; }
        public Integer getQuantity() { return quantity; }
        public void setQuantity(Integer v) { this.quantity = v; }
        public BigDecimal getUnitPrice() { return unitPrice; }
        public void setUnitPrice(BigDecimal v) { this.unitPrice = v; }
        public BigDecimal getLineTotal() { return lineTotal; }
        public void setLineTotal(BigDecimal v) { this.lineTotal = v; }
    }

    public static class Response {
        private Long id;
        private String orderNumber;
        private List<ItemResponse> items;
        private BigDecimal subtotal;
        private BigDecimal tax;
        private BigDecimal total;
        private String status;
        private String shippingAddress;
        private LocalDateTime createdAt;

        public Long getId() { return id; }
        public void setId(Long v) { this.id = v; }
        public String getOrderNumber() { return orderNumber; }
        public void setOrderNumber(String v) { this.orderNumber = v; }
        public List<ItemResponse> getItems() { return items; }
        public void setItems(List<ItemResponse> v) { this.items = v; }
        public BigDecimal getSubtotal() { return subtotal; }
        public void setSubtotal(BigDecimal v) { this.subtotal = v; }
        public BigDecimal getTax() { return tax; }
        public void setTax(BigDecimal v) { this.tax = v; }
        public BigDecimal getTotal() { return total; }
        public void setTotal(BigDecimal v) { this.total = v; }
        public String getStatus() { return status; }
        public void setStatus(String v) { this.status = v; }
        public String getShippingAddress() { return shippingAddress; }
        public void setShippingAddress(String v) { this.shippingAddress = v; }
        public LocalDateTime getCreatedAt() { return createdAt; }
        public void setCreatedAt(LocalDateTime v) { this.createdAt = v; }
    }
}
