package com.example.AOP.Aspect.Oriented.Programming.Aspects;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.stereotype.Component;

import java.util.Objects;

@Slf4j
@Aspect
@Component
public class ExecutionTimeAspect {


    @Around("logExecutionTimeAnnotaionPointCut()")
    public Object measureTime(ProceedingJoinPoint proceedingJoinPoint) throws Throwable {
        log.info("log statement before intime ..");
        long inTime = System.currentTimeMillis();

        Object result = proceedingJoinPoint.proceed();

        long outTime = System.currentTimeMillis();
        log.info("log statement after outtimetime ..");

        log.info("Time taken by [ {} ] --> [ {} ]",proceedingJoinPoint.getSignature().getName(),outTime-inTime);

        return result;
    }


    @Pointcut("@annotation(com.example.AOP.Aspect.Oriented.Programming.CustomAnnotation.LogExecutionTime)")
    public void logExecutionTimeAnnotaionPointCut(){
    }
}
