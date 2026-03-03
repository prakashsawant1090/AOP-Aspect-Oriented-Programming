package com.example.AOP.Aspect.Oriented.Programming.Aspects;


import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;

@Aspect
@Slf4j
@Component
public class LoggingAspect {

    @Before("ServicePointCut()")
    public void beforeServiceLogging(JoinPoint joinPoint){
        log.info("Logging By before: JoinPoint type [ {} ] called on mehod [ {} ] ",joinPoint.getKind(),joinPoint.getSignature().getName());
    }


    @After("ServicePointCut()")
    public void AfterServiceogging(JoinPoint joinPoint){
        log.info("Logging by after : JoinPoint type [ {} ] called on mehod [ {} ] ",joinPoint.getKind(),joinPoint.getSignature().getName());
    }

    @AfterReturning(
            pointcut = "ServicePointCut())",
            returning = "result")
    public void afterReturning(Object result) {
        System.out.println("Returned: " + result);
    }

    // 4️⃣ After Throwing
    @AfterThrowing(
            pointcut = "ServicePointCut()",
            throwing = "ex")
    public void afterThrowing(Exception ex) {
        System.out.println("Exception occurred: " + ex.getMessage());
    }



    @Pointcut("execution(* com.example.AOP.Aspect.Oriented.Programming.Service.*.*(..))")
    public void ServicePointCut(){

    }

//    @Pointcut("execution(com.example.AOP.Aspect.Oriented.Programming.Service.*.*(..))")
//    public void controllerPointCut(){
//
//    }

}
