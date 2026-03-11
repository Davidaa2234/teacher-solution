package com.example.shop.config;

import com.example.shop.entity.Category;
import com.example.shop.entity.Product;
import com.example.shop.entity.Role;
import com.example.shop.entity.User;
import com.example.shop.repository.CategoryRepository;
import com.example.shop.repository.ProductRepository;
import com.example.shop.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.List;

@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {
    private final UserRepository userRepository;
    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) {
        if (!userRepository.existsByEmail("admin@shop.com")) {
            userRepository.save(User.builder().username("admin").email("admin@shop.com")
                    .password(passwordEncoder.encode("admin1234")).role(Role.ROLE_ADMIN).build());
        }
        if (productRepository.count() > 0) return;
        Category books = categoryRepository.findByName("書籍").orElseGet(() -> categoryRepository.save(Category.builder().name("書籍").build()));
        Category peripherals = categoryRepository.findByName("週邊設備").orElseGet(() -> categoryRepository.save(Category.builder().name("週邊設備").build()));
        Category monitors = categoryRepository.findByName("螢幕").orElseGet(() -> categoryRepository.save(Category.builder().name("螢幕").build()));
        productRepository.saveAll(List.of(
            Product.builder().name("Java 程式設計實戰").description("適合初學者的 Java 入門書籍").price(new java.math.BigDecimal("590.00")).stock(50).imageUrl("https://picsum.photos/seed/java-book/400/300").category(books).active(true).build(),
            Product.builder().name("機械式鍵盤").description("辦公與寫程式都很好用").price(new java.math.BigDecimal("2490.00")).stock(20).imageUrl("https://picsum.photos/seed/keyboard/400/300").category(peripherals).active(true).build(),
            Product.builder().name("27 吋螢幕").description("Full HD 顯示器，適合開發與影音").price(new java.math.BigDecimal("4990.00")).stock(12).imageUrl("https://picsum.photos/seed/monitor/400/300").category(monitors).active(true).build()
        ));
    }
}
