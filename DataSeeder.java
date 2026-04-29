package com.booknet.config;

import com.booknet.model.Book;
import com.booknet.model.User;
import com.booknet.repository.BookRepository;
import com.booknet.repository.UserRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.List;

@Component
public class DataSeeder implements CommandLineRunner {

    private static final Logger log = LoggerFactory.getLogger(DataSeeder.class);

    @Autowired private BookRepository bookRepository;
    @Autowired private UserRepository userRepository;
    @Autowired private PasswordEncoder passwordEncoder;

    @Value("${app.admin.email}") private String adminEmail;
    @Value("${app.admin.password}") private String adminPassword;

    @Override
    public void run(String... args) {
        seedAdmin();
        seedBooks();
    }

    private void seedAdmin() {
        if (userRepository.existsByEmail(adminEmail)) return;
        User admin = User.builder()
                .firstName("Admin")
                .lastName("BookNet")
                .email(adminEmail)
                .password(passwordEncoder.encode(adminPassword))
                .role(User.Role.ADMIN)
                .build();
        userRepository.save(admin);
        log.info("Admin user created: {}", adminEmail);
    }

    private void seedBooks() {
        if (bookRepository.count() > 0) return;
        log.info("Seeding books...");

        List<Book> books = List.of(
            book("The Midnight Library",     "Matt Haig",           399,  "Fiction",    4.7, "Bestseller", "#2c3e50",
                 "Between life and death there is a library, and within that library, the shelves go on forever.",
                 "978-0-525-55947-4", "Canongate Books", 304, 50),
            book("Atomic Habits",            "James Clear",         449,  "Self-Help",  4.9, "Top Pick",   "#8b4513",
                 "No matter your goals, Atomic Habits offers a proven framework for improving every day.",
                 "978-0-7352-1129-2", "Avery", 320, 75),
            book("Project Hail Mary",        "Andy Weir",           379,  "Sci-Fi",     4.8, "Award",      "#2d4a3e",
                 "A lone astronaut must save the earth from disaster in this incredible science-based thriller.",
                 "978-0-593-13520-4", "Ballantine Books", 476, 40),
            book("Dune",                     "Frank Herbert",       349,  "Sci-Fi",     4.9, "Classic",    "#c8673a",
                 "Set on the desert planet Arrakis, Dune is the story of the boy Paul Atreides.",
                 "978-0-441-17271-9", "Ace Books", 688, 60),
            book("The Psychology of Money",  "Morgan Housel",       429,  "Finance",    4.8, "Popular",    "#374151",
                 "Timeless lessons on wealth, greed, and happiness with real stories.",
                 "978-0-857-19763-2", "Harriman House", 256, 55),
            book("Sapiens",                  "Yuval Noah Harari",   399,  "History",    4.7, null,         "#4a2040",
                 "A brief history of humankind, exploring how Homo sapiens came to dominate the world.",
                 "978-0-062-31609-7", "Harper", 443, 45),
            book("The Alchemist",            "Paulo Coelho",        299,  "Fiction",    4.6, "Classic",    "#1a3a5c",
                 "A novel about an Andalusian shepherd boy named Santiago who yearns to travel the world.",
                 "978-0-061-77053-0", "HarperOne", 208, 80),
            book("Ikigai",                   "Héctor García",       329,  "Self-Help",  4.5, null,         "#3d2b1f",
                 "The Japanese secret to a long and happy life — finding your reason for being.",
                 "978-0-143-13021-3", "Penguin Books", 208, 35),
            book("Educated",                 "Tara Westover",       369,  "Memoir",     4.8, "Memoir",     "#1c3d2a",
                 "A memoir about a young girl who grows up without schooling but earns a Cambridge PhD.",
                 "978-0-399-59050-4", "Random House", 352, 42),
            book("1984",                     "George Orwell",       249,  "Fiction",    4.9, "Classic",    "#2a1a0e",
                 "A dystopian novel set in Airstrip One, Oceania, in a world of perpetual war.",
                 "978-0-451-52493-5", "Signet Classic", 328, 100),
            book("The Lean Startup",         "Eric Ries",           419,  "Business",   4.6, null,         "#0a3d62",
                 "How today's entrepreneurs use continuous innovation to create successful businesses.",
                 "978-0-307-88789-4", "Crown Business", 336, 30),
            book("Norwegian Wood",           "Haruki Murakami",     379,  "Fiction",    4.7, null,         "#4a3728",
                 "A nostalgic story of loss and sexuality told with pathos that made Murakami a bestseller.",
                 "978-0-375-70402-6", "Vintage", 296, 38),
            book("Man's Search for Meaning", "Viktor E. Frankl",    279,  "Philosophy", 4.9, "Essential",  "#1a1a2e",
                 "A psychiatrist describes life as a concentration camp inmate and his psychotherapeutic method.",
                 "978-0-807-01429-5", "Beacon Press", 200, 65),
            book("Thinking, Fast and Slow",  "Daniel Kahneman",     449,  "Psychology", 4.7, null,         "#2e4057",
                 "Kahneman reveals the two systems that drive the way we think and make choices.",
                 "978-0-374-53355-7", "Farrar, Straus and Giroux", 499, 28),
            book("The Great Gatsby",         "F. Scott Fitzgerald", 229,  "Fiction",    4.6, "Classic",    "#1e3a2f",
                 "The story of the mysteriously wealthy Jay Gatsby and his love for Daisy Buchanan.",
                 "978-0-743-27356-5", "Scribner", 180, 90),
            book("Zero to One",              "Peter Thiel",         399,  "Business",   4.6, null,         "#3d1c02",
                 "Notes on Startups, or How to Build the Future — every moment in business happens only once.",
                 "978-0-804-13929-8", "Crown Business", 224, 33)
        );

        bookRepository.saveAll(books);
        log.info("Seeded {} books.", books.size());
    }

    private Book book(String title, String author, int price, String genre,
                      double rating, String badge, String color,
                      String desc, String isbn, String publisher, int pages, int stock) {
        return Book.builder()
                .title(title).author(author)
                .price(BigDecimal.valueOf(price))
                .genre(genre).rating(rating).badge(badge)
                .coverColor(color).description(desc)
                .isbn(isbn).publisher(publisher).pages(pages)
                .stockQuantity(stock).active(true)
                .build();
    }
}
