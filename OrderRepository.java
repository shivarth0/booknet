package com.booknet.repository;

import com.booknet.model.Order;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {

    Page<Order> findByUserIdOrderByCreatedAtDesc(Long userId, Pageable pageable);

    Optional<Order> findByOrderNumber(String orderNumber);

    @Query("SELECT SUM(o.total) FROM Order o WHERE o.status != 'CANCELLED'")
    BigDecimal getTotalRevenue();

    @Query("SELECT SUM(o.total) FROM Order o WHERE o.createdAt >= :from AND o.status != 'CANCELLED'")
    BigDecimal getRevenueFrom(LocalDateTime from);

    @Query("SELECT COUNT(o) FROM Order o WHERE o.createdAt >= :from")
    long countOrdersFrom(LocalDateTime from);

    @Query("SELECT o.status, COUNT(o) FROM Order o GROUP BY o.status")
    List<Object[]> countByStatus();

    @Query("SELECT DATE(o.createdAt), SUM(o.total) FROM Order o " +
           "WHERE o.createdAt >= :from AND o.status != 'CANCELLED' " +
           "GROUP BY DATE(o.createdAt) ORDER BY DATE(o.createdAt)")
    List<Object[]> getDailyRevenue(LocalDateTime from);

    @Query("SELECT b.genre, SUM(oi.quantity) FROM OrderItem oi " +
           "JOIN oi.book b GROUP BY b.genre ORDER BY SUM(oi.quantity) DESC")
    List<Object[]> getSalesByGenre();

    @Query("SELECT b.title, b.author, SUM(oi.quantity) as sold FROM OrderItem oi " +
           "JOIN oi.book b GROUP BY b.id, b.title, b.author ORDER BY sold DESC")
    List<Object[]> getTopSellingBooks(Pageable pageable);
}
