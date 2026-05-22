package com.example.aopdemo;

import com.example.aopdemo.service.ProductService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.EnableAspectJAutoProxy;

@SpringBootApplication
@EnableAspectJAutoProxy
public class Session07Application {

    public static void main(String[] args) {
        SpringApplication.run(Session07Application.class, args);
    }
    @Bean
    public CommandLineRunner run(ProductService productService) {
        return args -> {
            System.out.println("--- BẮT ĐẦU CHẠY THỬ SERVICE ---");
            try {
                productService.add();
            } catch (Exception e) {
                System.out.println("LỖI: " + e.getMessage());
            }
            System.out.println("--- KẾT THÚC CHẠY THỬ ---");
        };
    }
}
