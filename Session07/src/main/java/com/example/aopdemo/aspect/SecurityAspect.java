package com.example.aopdemo.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Aspect

@Component

public class SecurityAspect {

    private String currentUserRole = "VIP";
    @Before("execution(* com.example.aopdemo.service.ProductService.add*(..))")
    public void verifyUser(JoinPoint joinPoint) {
        if (!"ADMIN".equals(currentUserRole)) {
            System.out.println("!! TRUY CẬP BỊ TỪ CHỐI !! User không có quyền.");
            throw new RuntimeException(("TỪ CHỐI YÊU CẦU TRUY CẬP"));
        }

    }

}
