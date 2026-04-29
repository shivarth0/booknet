package com.booknet.service;

import com.booknet.dto.OrderDto;
import com.booknet.exception.ResourceNotFoundException;
import com.booknet.model.*;
import com.booknet.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class OrderService {

    @Autowired private OrderRepository orderRepository;
    @Autowired private BookRepository bookRepository;
    @Autowired private UserRepository userRepository;

    @Transactional
    public OrderDto.Response placeOrder(String email, OrderDto.PlaceOrderRequest req) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        Order order = new Order();
        order.setUser(user);
        order.setOrderNumber(generateOrderNumber());
        order.setShippingAddress(req.getShippingAddress());
        order.setShippingCity(req.getShippingCity());
        order.setShippingPin(req.getShippingPin());

        List<OrderItem> items = new ArrayList<>();
        BigDecimal subtotal = BigDecimal.ZERO;

        for (OrderDto.CartItem ci : req.getItems()) {
            Book book = bookRepository.findById(ci.getBookId())
                    .orElseThrow(() -> new ResourceNotFoundException("Book not found: " + ci.getBookId()));

            if (book.getStockQuantity() < ci.getQuantity()) {
                throw new RuntimeException("Insufficient stock for: " + book.getTitle());
            }

            BigDecimal lineTotal = book.getPrice().multiply(BigDecimal.valueOf(ci.getQuantity()));
            subtotal = subtotal.add(lineTotal);

            OrderItem item = OrderItem.builder()
                    .order(order).book(book)
                    .quantity(ci.getQuantity())
                    .unitPrice(book.getPrice())
                    .lineTotal(lineTotal)
                    .build();
            items.add(item);

            // Reduce stock
            book.setStockQuantity(book.getStockQuantity() - ci.getQuantity());
            bookRepository.save(book);
        }

        BigDecimal tax = subtotal.multiply(new BigDecimal("0.18")).setScale(2, RoundingMode.HALF_UP);
        BigDecimal total = subtotal.add(tax);

        order.setItems(items);
        order.setSubtotal(subtotal);
        order.setTax(tax);
        order.setTotal(total);

        Order saved = orderRepository.save(order);
        return toResponse(saved);
    }

    public Page<OrderDto.Response> getUserOrders(String email, int page, int size) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
        return orderRepository.findByUserIdOrderByCreatedAtDesc(user.getId(),
                PageRequest.of(page, size)).map(this::toResponse);
    }

    public OrderDto.Response getOrderByNumber(String orderNumber) {
        return toResponse(orderRepository.findByOrderNumber(orderNumber)
                .orElseThrow(() -> new ResourceNotFoundException("Order not found: " + orderNumber)));
    }

    public Page<OrderDto.Response> getAllOrders(int page, int size) {
        return orderRepository.findAll(PageRequest.of(page, size,
                Sort.by("createdAt").descending())).map(this::toResponse);
    }

    public OrderDto.Response updateStatus(Long id, String status) {
        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Order not found"));
        order.setStatus(Order.OrderStatus.valueOf(status.toUpperCase()));
        return toResponse(orderRepository.save(order));
    }

    private String generateOrderNumber() {
        return "BN-" + LocalDateTime.now().getYear() + "-"
                + String.format("%04d", (int)(Math.random() * 9000) + 1000);
    }

    private OrderDto.Response toResponse(Order o) {
        OrderDto.Response r = new OrderDto.Response();
        r.setId(o.getId());
        r.setOrderNumber(o.getOrderNumber());
        r.setSubtotal(o.getSubtotal());
        r.setTax(o.getTax());
        r.setTotal(o.getTotal());
        r.setStatus(o.getStatus().name());
        r.setShippingAddress(o.getShippingAddress());
        r.setCreatedAt(o.getCreatedAt());

        if (o.getItems() != null) {
            r.setItems(o.getItems().stream().map(i -> {
                OrderDto.ItemResponse ir = new OrderDto.ItemResponse();
                ir.setBookId(i.getBook().getId());
                ir.setBookTitle(i.getBook().getTitle());
                ir.setBookAuthor(i.getBook().getAuthor());
                ir.setQuantity(i.getQuantity());
                ir.setUnitPrice(i.getUnitPrice());
                ir.setLineTotal(i.getLineTotal());
                return ir;
            }).collect(Collectors.toList()));
        }
        return r;
    }
}
