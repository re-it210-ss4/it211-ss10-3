package com.it211_ss10_03.aspect;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import java.util.Arrays;

@Aspect
@Component
public class LoggingAspect {

    private static final Logger log = LoggerFactory.getLogger(LoggingAspect.class);

    @Around("execution(* com.it211_ss10_03.service.InventoryService.*(..))")
    public Object logAroundService(ProceedingJoinPoint joinPoint) throws Throwable {
        String methodName = joinPoint.getSignature().getName();
        long startTime = System.currentTimeMillis();

        try {
            Object result = joinPoint.proceed();
            long executionTime = System.currentTimeMillis() - startTime;

            log.info("Hàm [{}] chạy mất {} ms", methodName, executionTime);

            if (executionTime > 500) {
                log.warn("[Performance Alert] Hàm {} quá chậm ({} ms)", methodName, executionTime);
            }

            return result;
        } catch (IllegalArgumentException e) {
            log.warn("Lỗi nghiệp vụ tại hàm {}: {}", methodName, e.getMessage());
            throw e;
        }
    }

    @Around("execution(* com.it211_ss10_03.responsitory.ProductRepository.*(..))")
    public Object logAroundRepository(ProceedingJoinPoint joinPoint) throws Throwable {
        String queryMethodName = joinPoint.getSignature().getName();
        Object[] args = joinPoint.getArgs();

        log.info("[SQL Query Execution] Bắt đầu thực thi truy vấn: {} với tham số: {}",
                queryMethodName, Arrays.toString(args));

        long startTime = System.currentTimeMillis();
        try {
            Object result = joinPoint.proceed();
            long duration = System.currentTimeMillis() - startTime;

            log.info("[SQL Query Success] Truy vấn {} hoàn thành sau {} ms", queryMethodName, duration);
            return result;
        } catch (Exception e) {
            log.error("[SQL Query Error] Truy vấn {} thất bại. Chi tiết: {}", queryMethodName, e.getMessage());
            throw e;
        }
    }
}
