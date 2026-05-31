package com.example.shopping.config;

import com.example.shopping.entity.Product;
import com.example.shopping.repository.ProductRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.List;

@Component
public class DatabaseInitializer implements CommandLineRunner {

    private static final Logger logger = LoggerFactory.getLogger(DatabaseInitializer.class);
    private final ProductRepository productRepository;

    public DatabaseInitializer(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @Override
    public void run(String... args) throws Exception {
        if (productRepository.count() == 0) {
            logger.info("Initializing H2 database with sample products...");

            List<Product> products = Arrays.asList(
                Product.builder()
                    .name("iPhone 15 Pro")
                    .description("Experience the iPhone 15 Pro with a strong and light aerospace-grade titanium design, an advanced 48MP main camera, and the industry-defining A17 Pro chip.")
                    .price(new BigDecimal("999.00"))
                    .stockQuantity(15)
                    .imageUrl("https://images.unsplash.com/photo-1695048133142-1a20484d2569?w=500&auto=format&fit=crop&q=60&ixlib=rb-4.0.3")
                    .build(),

                Product.builder()
                    .name("Samsung Galaxy S24 Ultra")
                    .description("The ultimate Galaxy Ultra smartphone, featuring a sleek titanium frame, built-in S Pen, a massive 200MP camera, and next-level Galaxy AI features.")
                    .price(new BigDecimal("1299.00"))
                    .stockQuantity(10)
                    .imageUrl("https://images.unsplash.com/photo-1610945265064-0e34e5519bbf?w=500&auto=format&fit=crop&q=60&ixlib=rb-4.0.3")
                    .build(),

                Product.builder()
                    .name("MacBook Pro 14\" M3")
                    .description("Supercharged by the Apple M3 chip, this laptop features a stunning Liquid Retina XDR display, up to 22 hours of battery life, and an advanced thermal system.")
                    .price(new BigDecimal("1599.00"))
                    .stockQuantity(8)
                    .imageUrl("https://images.unsplash.com/photo-1517336714731-489689fd1ca8?w=500&auto=format&fit=crop&q=60&ixlib=rb-4.0.3")
                    .build(),

                Product.builder()
                    .name("Sony WH-1000XM5")
                    .description("Industry-leading active noise canceling wireless headphones, with 30-hour battery life, quick charging, and exceptional call quality with precise voice pickup.")
                    .price(new BigDecimal("398.00"))
                    .stockQuantity(25)
                    .imageUrl("https://images.unsplash.com/photo-1618384887929-16ec33fab9ef?w=500&auto=format&fit=crop&q=60&ixlib=rb-4.0.3")
                    .build(),

                Product.builder()
                    .name("iPad Pro 11\" M2")
                    .description("Astonishing performance with Apple M2 chip, brilliant Liquid Retina display, ultra-wide front camera with Center Stage, and superfast Wi-Fi 6E connectivity.")
                    .price(new BigDecimal("799.00"))
                    .stockQuantity(12)
                    .imageUrl("https://images.unsplash.com/photo-1544244015-0df4b3ffc6b0?w=500&auto=format&fit=crop&q=60&ixlib=rb-4.0.3")
                    .build(),

                Product.builder()
                    .name("Nintendo Switch OLED")
                    .description("Features a vibrant 7-inch OLED screen, a wide adjustable stand, a new dock with a wired LAN port, 64 GB of internal storage, and enhanced audio in tabletop and handheld mode.")
                    .price(new BigDecimal("349.99"))
                    .stockQuantity(20)
                    .imageUrl("https://images.unsplash.com/photo-1578301978693-85fa9c0320b9?w=500&auto=format&fit=crop&q=60&ixlib=rb-4.0.3")
                    .build(),

                Product.builder()
                    .name("Logitech MX Master 3S")
                    .description("An iconic ergonomic mouse remastered. Features Quiet Clicks, 8K DPI tracking on any surface, and the MagSpeed electromagnetic scroll wheel for high precision.")
                    .price(new BigDecimal("99.99"))
                    .stockQuantity(50)
                    .imageUrl("https://images.unsplash.com/photo-1615663245857-ac93bb7c39e7?w=500&auto=format&fit=crop&q=60&ixlib=rb-4.0.3")
                    .build(),

                Product.builder()
                    .name("Keychron K2 V2 Keyboard")
                    .description("A 75% layout compact mechanical keyboard featuring Gateron G Pro mechanical switches, RGB backlighting, wireless Bluetooth, and compatibility with Mac and Windows.")
                    .price(new BigDecimal("89.00"))
                    .stockQuantity(30)
                    .imageUrl("https://images.unsplash.com/photo-1587829741301-dc798b83add3?w=500&auto=format&fit=crop&q=60&ixlib=rb-4.0.3")
                    .build(),

                Product.builder()
                    .name("Kindle Paperwhite 16GB")
                    .description("Now with a 6.8\" display and thinner borders, adjustable warm light, up to 10 weeks of battery life, and 20% faster page turns. Waterproof design.")
                    .price(new BigDecimal("149.99"))
                    .stockQuantity(15)
                    .imageUrl("https://images.unsplash.com/photo-1594980596870-8aa52a78d8cd?w=500&auto=format&fit=crop&q=60&ixlib=rb-4.0.3")
                    .build(),

                Product.builder()
                    .name("Dell XPS 15 9530")
                    .description("Stunning 15.6\" OLED touchscreen display, Intel Core i7 processor, 32GB RAM, 1TB SSD, and NVIDIA GeForce RTX 4050 graphics, packaged in an aluminum and carbon fiber chassis.")
                    .price(new BigDecimal("1999.00"))
                    .stockQuantity(5)
                    .imageUrl("https://images.unsplash.com/photo-1593642632823-8f785ba67e45?w=500&auto=format&fit=crop&q=60&ixlib=rb-4.0.3")
                    .build()
            );

            productRepository.saveAll(products);
            logger.info("Sample products successfully saved. Total products: {}", productRepository.count());
        }
    }
}
