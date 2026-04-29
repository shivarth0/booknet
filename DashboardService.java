package com.booknet.service;

import com.booknet.dto.DashboardDto;
import com.booknet.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class DashboardService {

    @Autowired private OrderRepository orderRepository;
    @Autowired private BookRepository bookRepository;
    @Autowired private UserRepository userRepository;

    public DashboardDto getDashboard() {
        DashboardDto dto = new DashboardDto();
        LocalDateTime monthStart = LocalDate.now().withDayOfMonth(1).atStartOfDay();

        // KPIs
        BigDecimal totalRev = orderRepository.getTotalRevenue();
        dto.setTotalRevenue(totalRev != null ? totalRev : BigDecimal.ZERO);

        BigDecimal monthRev = orderRepository.getRevenueFrom(monthStart);
        dto.setRevenueThisMonth(monthRev != null ? monthRev : BigDecimal.ZERO);

        dto.setTotalOrders(orderRepository.count());
        dto.setOrdersThisMonth(orderRepository.countOrdersFrom(monthStart));
        dto.setTotalBooks(bookRepository.countByActiveTrue());
        dto.setTotalUsers(userRepository.countByRole(com.booknet.model.User.Role.USER));

        // Orders by status
        Map<String, Long> statusMap = new LinkedHashMap<>();
        orderRepository.countByStatus().forEach(row ->
                statusMap.put(row[0].toString(), (Long) row[1]));
        dto.setOrdersByStatus(statusMap);

        // Daily revenue — last 30 days
        LocalDateTime thirtyDaysAgo = LocalDateTime.now().minusDays(30);
        List<DashboardDto.DailyRevenue> chart = orderRepository.getDailyRevenue(thirtyDaysAgo)
                .stream()
                .map(row -> new DashboardDto.DailyRevenue(row[0].toString(), (BigDecimal) row[1]))
                .collect(Collectors.toList());
        dto.setRevenueChart(chart);

        // Sales by genre
        List<DashboardDto.GenreSales> genre = orderRepository.getSalesByGenre()
                .stream()
                .map(row -> new DashboardDto.GenreSales(row[0].toString(), (Long) row[1]))
                .collect(Collectors.toList());
        dto.setSalesByGenre(genre);

        // Top 5 selling books
        List<DashboardDto.TopBook> top = orderRepository.getTopSellingBooks(PageRequest.of(0, 5))
                .stream()
                .map(row -> new DashboardDto.TopBook(row[0].toString(), row[1].toString(), (Long) row[2]))
                .collect(Collectors.toList());
        dto.setTopBooks(top);

        return dto;
    }
}
