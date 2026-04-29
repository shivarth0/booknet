package com.booknet.dto;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

public class DashboardDto {

    private BigDecimal totalRevenue;
    private BigDecimal revenueThisMonth;
    private long totalOrders;
    private long ordersThisMonth;
    private long totalBooks;
    private long totalUsers;
    private Map<String, Long> ordersByStatus;
    private List<DailyRevenue> revenueChart;
    private List<GenreSales> salesByGenre;
    private List<TopBook> topBooks;

    public BigDecimal getTotalRevenue() { return totalRevenue; }
    public void setTotalRevenue(BigDecimal v) { this.totalRevenue = v; }

    public BigDecimal getRevenueThisMonth() { return revenueThisMonth; }
    public void setRevenueThisMonth(BigDecimal v) { this.revenueThisMonth = v; }

    public long getTotalOrders() { return totalOrders; }
    public void setTotalOrders(long v) { this.totalOrders = v; }

    public long getOrdersThisMonth() { return ordersThisMonth; }
    public void setOrdersThisMonth(long v) { this.ordersThisMonth = v; }

    public long getTotalBooks() { return totalBooks; }
    public void setTotalBooks(long v) { this.totalBooks = v; }

    public long getTotalUsers() { return totalUsers; }
    public void setTotalUsers(long v) { this.totalUsers = v; }

    public Map<String, Long> getOrdersByStatus() { return ordersByStatus; }
    public void setOrdersByStatus(Map<String, Long> v) { this.ordersByStatus = v; }

    public List<DailyRevenue> getRevenueChart() { return revenueChart; }
    public void setRevenueChart(List<DailyRevenue> v) { this.revenueChart = v; }

    public List<GenreSales> getSalesByGenre() { return salesByGenre; }
    public void setSalesByGenre(List<GenreSales> v) { this.salesByGenre = v; }

    public List<TopBook> getTopBooks() { return topBooks; }
    public void setTopBooks(List<TopBook> v) { this.topBooks = v; }

    public static class DailyRevenue {
        private String date;
        private BigDecimal revenue;
        public DailyRevenue() {}
        public DailyRevenue(String date, BigDecimal revenue) { this.date = date; this.revenue = revenue; }
        public String getDate() { return date; }
        public void setDate(String v) { this.date = v; }
        public BigDecimal getRevenue() { return revenue; }
        public void setRevenue(BigDecimal v) { this.revenue = v; }
    }

    public static class GenreSales {
        private String genre;
        private long unitsSold;
        public GenreSales() {}
        public GenreSales(String genre, long unitsSold) { this.genre = genre; this.unitsSold = unitsSold; }
        public String getGenre() { return genre; }
        public void setGenre(String v) { this.genre = v; }
        public long getUnitsSold() { return unitsSold; }
        public void setUnitsSold(long v) { this.unitsSold = v; }
    }

    public static class TopBook {
        private String title;
        private String author;
        private long unitsSold;
        public TopBook() {}
        public TopBook(String title, String author, long unitsSold) {
            this.title = title; this.author = author; this.unitsSold = unitsSold;
        }
        public String getTitle() { return title; }
        public void setTitle(String v) { this.title = v; }
        public String getAuthor() { return author; }
        public void setAuthor(String v) { this.author = v; }
        public long getUnitsSold() { return unitsSold; }
        public void setUnitsSold(long v) { this.unitsSold = v; }
    }
}
