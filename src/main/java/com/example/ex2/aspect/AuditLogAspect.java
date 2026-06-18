package com.example.ex2.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Aspect
@Component
public class AuditLogAspect {

    @After("execution(* com.example.ex2.controller.EmployeeController.getAllEmployees(..))")
    public void logEmployeeAccess(JoinPoint joinPoint) {
        String methodName = joinPoint.getSignature().getName();

        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

        String username = "anonymous";
        if (authentication != null && authentication.isAuthenticated()) {
            username = authentication.getName();
        }

        LocalDateTime currentTime = LocalDateTime.now();

        System.out.println("[AUDIT LOG] Tài khoản '" + username
                + "' đã gọi hàm '" + methodName
                + "' vào lúc " + currentTime + ".");
    }
}