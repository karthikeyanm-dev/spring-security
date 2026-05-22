package com.karthi.jobaop9.aop;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.Arrays;

@Aspect
@Component
public class AroundAspect {

    @Pointcut("execution(* com.karthi.jobaop9.service.AllService.*(..))")
    public void allService(){}

    private static final Logger log = LoggerFactory.getLogger(LoggingAspect.class);


    @Around("allService()")
    public Object performanceAnalysis(ProceedingJoinPoint proceedingJoinPoint) throws Throwable {
        long start = System.currentTimeMillis();
        Object obj = proceedingJoinPoint.proceed();
        String className = proceedingJoinPoint.getTarget().getClass().getName();
        String methodName = proceedingJoinPoint.getSignature().getName();
        long elapsed = System.currentTimeMillis() - start;
        log.info("~~> {}ms taken by  this method {}() ", elapsed,methodName);
        return obj;
    }


    @Around("execution(* com.karthi.jobaop9.service.AllService.getJobById(..))")
    public Object checkParams(ProceedingJoinPoint proceedingJoinPoint) throws Throwable {
        Object[] objects = proceedingJoinPoint.getArgs();
        int num = (int) objects[0];
        if(num < 0){
            objects[0] = -num;
            log.info("~~> Received Negative Args Changing to  Positive");
            log.info("==> In {}.{}()",proceedingJoinPoint.getSignature().getDeclaringTypeName(),proceedingJoinPoint.getSignature().getName());
            log.info("~~> Changing {} to {}",num,objects[0]);
        }
        return proceedingJoinPoint.proceed(objects);
    }


    @Around("execution(* com.karthi.jobaop9.service.AllService.getAllJobs(..))")
    public Object retryMechanism(ProceedingJoinPoint proceedingJoinPoint) throws Throwable {
        int maxRetries = 3;
        int attempt = 0;

        while (attempt < maxRetries) {
           try{
               return proceedingJoinPoint.proceed();
           }catch (Exception ex){
               attempt++;
               if(attempt >= maxRetries){
                   throw ex;
               }
               log.warn(ex.getMessage(),ex);
               log.error("==> Something happen in {}  ",proceedingJoinPoint.getSignature().getName());
               log.warn("Attempt : {} ",attempt);
               Thread.sleep(2000L * attempt);
           }
        }
           throw new RuntimeException("Not Reach");
    }
}
