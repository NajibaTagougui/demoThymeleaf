package com.example.demo;

import com.example.demo.entities.Product;
import com.example.demo.repositories.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class DemoApplication implements CommandLineRunner {

    @Autowired
    ProductRepository productRepository;
	public static void main(String[] args) {
		SpringApplication.run(DemoApplication.class, args);
	}

    @Override
    public void run(String... args) throws Exception {
        productRepository.save(new Product(null,"produit1",123.25,5));
        productRepository.save(new Product(null, "iPhone 15", 999.99, 5));
        productRepository.save(new Product(null, "Samsung Galaxy", 2909.99, 15));
        productRepository.save(new Product(null, "Redmi 16 pro Max", 800.00, 8));
        productRepository.save(new Product(null, "Airpods", 99.99, 89));
        productRepository.save(new Product(null, "Lenovo LOQ", 2999.99, 55));
        productRepository.save(new Product(null, "Dell G5", 2799.00, 62));
        productRepository.save(new Product(null, "Asus TUF", 2899.00, 25));

    }
}
