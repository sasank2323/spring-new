package com.example.demo.Aspect;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Aspect
@Component
@Slf4j
public class studentserviceAspect {

    @Before("execution(* com.example.demo.Service.StudentService.*(..))")
    public void logBeforeMethod(org.aspectj.lang.JoinPoint joinPoint) {
        log.info("Executing method: " + joinPoint.getSignature().getName());
        log.info("Method execution started");
    }
}
