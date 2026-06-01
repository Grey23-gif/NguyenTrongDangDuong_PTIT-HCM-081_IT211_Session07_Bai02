package com.re.bai2.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class SecurityAspect {

    private String currentUserRole = "VIP"; // Giả lập user chỉ là VIP

    @Before("execution(* com.example.aopdemo.service.ProductService.add*(..))")
    public void verifyUser(JoinPoint joinPoint) {

        if (!"ADMIN".equals(currentUserRole)) {
            System.out.println("!! TRUY CẬP BỊ TỪ CHỐI !! User không có quyền.");

            throw new RuntimeException(
                    "Access denied: Chỉ ADMIN mới được phép gọi phương thức "
                            + joinPoint.getSignature().getName()
            );
        }

        System.out.println("User có quyền ADMIN, cho phép thực thi.");
    }
}